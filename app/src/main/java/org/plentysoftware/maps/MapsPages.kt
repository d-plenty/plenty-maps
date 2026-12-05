package org.plentysoftware.maps

import android.app.Activity
import android.content.Intent
import android.os.Build
import android.widget.Toast
import androidx.preference.PreferenceManager
import app.organicmaps.R
import app.organicmaps.sdk.Framework
import app.organicmaps.sdk.routing.RoutingController
import app.organicmaps.sdk.routing.RoutingOptions
import app.organicmaps.sdk.settings.SpeedCameraMode
import app.organicmaps.sdk.settings.UnitLocale
import app.organicmaps.sdk.sound.TtsPlayer
import app.organicmaps.sdk.util.Config
import app.organicmaps.sdk.util.NetworkPolicy
import app.organicmaps.sdk.util.PowerManagment
import app.organicmaps.settings.SettingsActivity
import app.organicmaps.util.ThemeSwitcher
import app.organicmaps.util.Utils
import app.organicmaps.sdk.editor.data.Language
import app.organicmaps.sdk.Router
import app.organicmaps.sdk.settings.MapLanguageCode
import app.organicmaps.sdk.settings.RoadType
import app.organicmaps.sdk.settings.StoragePathManager
import app.organicmaps.sdk.util.StorageUtils
import app.organicmaps.sdk.util.concurrency.ThreadPool
import app.organicmaps.sdk.util.concurrency.UiThread
import app.organicmaps.sdk.util.log.LogsManager
import org.plentysoftware.settings.SettingsPage
import org.plentysoftware.settings.SettingsRow
import org.plentysoftware.settings.SettingsSection
import org.fossify.commons.R as CR

/**
 * Plenty Maps' own settings pages, drawn the same way as every Plenty app's (a header with the title, an icon and
 * a line about the page, then cards of rows). Every setting is the map engine's own, read and changed here.
 * The few things that need a screen of their own (route options, map language, where maps are stored) open one.
 */
class MapsPages(private val a: Activity, private val redraw: () -> Unit) {
    private fun s(id: Int) = a.getString(id)
    private val prefs get() = PreferenceManager.getDefaultSharedPreferences(a)
    private fun safe(block: () -> Unit) = try {
        block()
    } catch (_: Throwable) {
    }

    /** One of the map engine's own screens, for things that need more than a row. */
    private fun screen(fragment: String, title: String) = a.startActivity(
        Intent(a, SettingsActivity::class.java)
            .putExtra(SettingsActivity.EXTRA_FRAGMENT, "app.organicmaps.$fragment")
            .putExtra(SettingsActivity.EXTRA_TITLE, title)
    )

    fun page(id: String): SettingsPage? = when (id) {
        NAVIGATION -> navigation()
        VOICE -> voice()
        MAP_LOOK -> mapLook()
        BUTTONS -> buttons()
        OFFLINE -> offline()
        BATTERY -> battery()
        MORE -> more()
        TINKER -> tinker()
        AVOID -> avoid()
        STORAGE -> storage()
        else -> null
    }

    // ------------------------------------------------------------------ Navigation

    private fun navigation() = SettingsPage(
        NAVIGATION, s(R.string.pm_settings_navigation), CR.drawable.plenty_ic_send, s(R.string.pm_settings_navigation_info), listOf(
            SettingsSection(s(R.string.pm_nav_route), listOf(
                SettingsRow.Page(s(R.string.routing_options_title), R.drawable.plenty_ic_directions, AVOID, summary = {
                    s(if (avoidsAnything()) R.string.pm_nav_avoid_some else R.string.pm_nav_avoid_none)
                }),
                SettingsRow.Toggle(s(R.string.pref_enable_auto_reroute_title), s(R.string.pref_enable_auto_reroute_description),
                    get = { prefs.getBoolean(a.getString(app.organicmaps.sdk.R.string.pref_enable_auto_reroute), true) },
                    set = { on ->
                        prefs.edit().putBoolean(a.getString(app.organicmaps.sdk.R.string.pref_enable_auto_reroute), on).apply()
                        safe { Framework.nativeSetAutoReroute(on) }
                    }),
            )),
            SettingsSection(s(R.string.pm_nav_driving), listOf(
                SettingsRow.Page(s(R.string.pref_tts_enable_title), R.drawable.plenty_ic_voice, VOICE,
                    summary = { s(if (Config.TTS.isEnabled()) R.string.on else R.string.off) }),
                SettingsRow.Toggle(s(R.string.pref_map_3d_title), s(R.string.pm_nav_3d_info),
                    get = { val m = Framework.Params3dMode(); safe { Framework.nativeGet3dMode(m) }; m.enabled },
                    set = { on -> safe { val m = Framework.Params3dMode(); Framework.nativeGet3dMode(m); Framework.nativeSet3dMode(on, m.buildings) } }),
                SettingsRow.Toggle(s(R.string.pref_map_auto_zoom), s(R.string.pm_nav_zoom_info),
                    get = { try { Framework.nativeGetAutoZoomEnabled() } catch (_: Throwable) { true } },
                    set = { on -> safe { Framework.nativeSetAutoZoomEnabled(on) } }),
                SettingsRow.Toggle(s(R.string.pref_speedlimit_title), s(R.string.pm_nav_speed_info),
                    get = { prefs.getBoolean(s(R.string.pref_speedlimit), true) },
                    set = { on -> prefs.edit().putBoolean(s(R.string.pref_speedlimit), on).apply() }),
                SettingsRow.Toggle(s(R.string.enable_keep_screen_on), s(R.string.pm_nav_screen_info),
                    get = { Config.isKeepScreenOnEnabled() },
                    set = { on -> Config.setKeepScreenOnEnabled(on) }),
                SettingsRow.Toggle(s(R.string.enable_show_on_lock_screen), s(R.string.pm_nav_lock_info),
                    get = { Config.isShowOnLockScreenEnabled() },
                    set = { on -> Config.setShowOnLockScreenEnabled(on) }),
                SettingsRow.Action(s(R.string.pref_aa_support_title), s(R.string.pm_nav_aa_info), value = {
                    s(if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && Utils.isAndroidAutoSupported(a)) R.string.on else R.string.off)
                }, visible = { Build.VERSION.SDK_INT >= Build.VERSION_CODES.O }) {
                    if (!Utils.isAndroidAutoSupported(a)) Utils.openUrl(a, "https://www.comaps.app/support/how-to-use-android-auto/")
                },
            )),
        )
    )

    // ------------------------------------------------------------------ Voice directions

    private fun languages() = try {
        TtsPlayer.INSTANCE.refreshLanguages()
    } catch (_: Throwable) {
        emptyList()
    }

    private fun voice(): SettingsPage {
        val langs = languages()
        val on = { TtsPlayer.isEnabled() && langs.isNotEmpty() }
        val rows = ArrayList<SettingsRow>()
        if (langs.isEmpty()) rows.add(SettingsRow.Note(s(R.string.pref_tts_unavailable)))
        rows.add(SettingsRow.Toggle(s(R.string.pref_tts_enable_title), s(R.string.pm_voice_info), get = { on() }, set = { v ->
            safe {
                if (v) TtsPlayer.getSelectedLanguage(langs)?.let { TtsPlayer.setEnabled(true); TtsPlayer.INSTANCE.setLanguage(it) } ?: TtsPlayer.setEnabled(true)
                else TtsPlayer.setEnabled(false)
            }
            redraw()
        }, visible = { langs.isNotEmpty() }))
        rows.add(SettingsRow.Choice(s(R.string.pref_tts_language_title),
            options = { langs.map { it.internalCode to (it.name + if (it.downloaded) "" else " · " + s(R.string.pm_voice_get)) } },
            get = { TtsPlayer.getSelectedLanguage(langs)?.internalCode ?: "" },
            set = { code ->
                val lang = langs.firstOrNull { it.internalCode == code }
                if (lang != null && !lang.downloaded) {
                    safe { a.startActivity(Intent(android.speech.tts.TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)) }
                } else if (lang != null) safe { TtsPlayer.setEnabled(true); TtsPlayer.INSTANCE.setLanguage(lang) }
                redraw()
            }, visible = { on() }))
        rows.add(SettingsRow.Toggle(s(R.string.pref_tts_street_names_title), s(R.string.pm_voice_streets_info),
            get = { prefs.getBoolean(s(R.string.pref_tts_street_names), false) },
            set = { v -> prefs.edit().putBoolean(s(R.string.pref_tts_street_names), v).apply(); safe { Config.TTS.setAnnounceStreets(v) } },
            visible = { on() }))
        rows.add(SettingsRow.Choice(s(R.string.volume),
            options = { listOf(25, 50, 75, 100).map { it to "$it%" } },
            get = { val v = (try { TtsPlayer.INSTANCE.volume } catch (_: Throwable) { 1f } * 100).toInt(); listOf(25, 50, 75, 100).minByOrNull { kotlin.math.abs(it - v) } ?: 100 },
            set = { v -> safe { TtsPlayer.INSTANCE.volume = v / 100f } },
            visible = { on() }))
        rows.add(SettingsRow.Action(s(R.string.pref_tts_test_voice_title), visible = { on() }) {
            safe {
                val tips = a.resources.getStringArray(R.array.app_tips)
                if (tips.isNotEmpty()) TtsPlayer.INSTANCE.speak(tips.random())
            }
        })
        rows.add(SettingsRow.Choice(s(R.string.speedcams_alert_title),
            options = {
                val names = a.resources.getStringArray(R.array.speed_cameras)
                a.resources.getStringArray(R.array.speed_cameras_values).mapIndexed { i, v -> v to (names.getOrNull(i) ?: v) }
            },
            get = { prefs.getString(s(R.string.pref_tts_speed_cameras), s(R.string.auto_enum_value)) ?: s(R.string.auto_enum_value) },
            set = { v ->
                prefs.edit().putString(s(R.string.pref_tts_speed_cameras), v).apply()
                safe { Framework.setSpeedCamerasMode(SpeedCameraMode.valueOf(v)) }
            }))
        rows.add(SettingsRow.Action(s(R.string.pref_tts_open_system_settings), s(R.string.pm_voice_system_info)) {
            try {
                a.startActivity(Intent().setAction("com.android.settings.TTS_SETTINGS"))
            } catch (_: Exception) {
                Toast.makeText(a, R.string.pref_tts_no_system_tts, Toast.LENGTH_LONG).show()
            }
        })
        return SettingsPage(VOICE, s(R.string.pref_tts_enable_title), R.drawable.plenty_ic_voice, s(R.string.pm_voice_desc), listOf(SettingsSection(null, rows)))
    }

    // ------------------------------------------------------------------ How the map looks

    private fun mapLook() = SettingsPage(
        MAP_LOOK, s(R.string.pm_settings_map_look), CR.drawable.plenty_ic_palette, s(R.string.pm_settings_map_look_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Choice(s(R.string.pm_look_dark_map), s(R.string.pm_look_dark_map_info),
                    options = {
                        listOf(Config.UiTheme.DEFAULT to s(R.string.off), Config.UiTheme.NIGHT to s(R.string.on),
                            Config.UiTheme.AUTO to s(R.string.pm_look_follow_phone), Config.UiTheme.NAV_AUTO to s(R.string.nav_auto))
                    },
                    get = { Config.UiTheme.getUiThemeSettings() },
                    set = { v -> if (Config.UiTheme.setUiThemeSettings(v)) safe { ThemeSwitcher.INSTANCE.restart(false) } }),
                SettingsRow.Toggle(s(R.string.pref_map_3d_buildings_title), s(R.string.pm_look_buildings_info),
                    get = { val m = Framework.Params3dMode(); safe { Framework.nativeGet3dMode(m) }; m.buildings },
                    set = { on -> safe { val m = Framework.Params3dMode(); Framework.nativeGet3dMode(m); Framework.nativeSet3dMode(m.enabled, on) } }),
                SettingsRow.Choice(s(R.string.pref_font_size), s(R.string.pm_look_text_info),
                    options = { listOf(4 to s(R.string.pm_look_text_normal), 5 to s(R.string.pm_look_text_large), 6 to s(R.string.pm_look_text_larger), 8 to s(R.string.pm_look_text_largest)) },
                    get = { val v = (Config.getFontScaleFactor() * 4.0).toInt(); listOf(4, 5, 6, 8).minByOrNull { kotlin.math.abs(it - v) } ?: 4 },
                    set = { v -> Config.setFontScaleFactor(v / 4.0) }),
                SettingsRow.Toggle(s(R.string.bookmarks_text_placement_title), s(R.string.pm_look_labels_info),
                    get = { try { Framework.nativeGetShowBookmarkLabels() } catch (_: Throwable) { true } },
                    set = { on -> safe { Framework.nativeSetShowBookmarkLabels(on) } }),
            )),
            SettingsSection(s(R.string.pm_look_language), listOf(
                SettingsRow.Choice(s(R.string.change_map_locale), s(R.string.pm_look_map_lang_info),
                    options = { mapLanguages() },
                    get = { try { MapLanguageCode.getMapLanguageCode() } catch (_: Throwable) { Language.AUTO_LANG_CODE } },
                    set = { code -> safe { MapLanguageCode.setMapLanguageCode(code) } }),
                SettingsRow.Choice(s(R.string.pref_alt_map_lang_handling),
                    options = {
                        val names = a.resources.getStringArray(R.array.pref_alt_map_lang_handling_options)
                        names.mapIndexed { i, n -> i to n }
                    },
                    get = { Config.getAlternativeMapLanguageHandling() },
                    set = { v -> Config.setAlternativeMapLanguageHandling(v) }),
                SettingsRow.Toggle(s(R.string.transliteration_title), s(R.string.pm_look_translit_info),
                    get = { Config.isTransliteration() },
                    set = { on -> Config.setTransliteration(on) }),
            )),
        )
    )

    // ------------------------------------------------------------------ Map buttons

    private fun buttons() = SettingsPage(
        BUTTONS, s(R.string.pm_settings_screen), CR.drawable.plenty_ic_accessibility, s(R.string.pm_settings_screen_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Toggle(s(R.string.pref_zoom_title), s(R.string.pm_buttons_zoom_info),
                    get = { Config.showZoomButtons() }, set = { on -> Config.setShowZoomButtons(on) }),
                SettingsRow.Toggle(s(R.string.enable_long_tap_fullscreen), s(R.string.pm_buttons_fullscreen_info),
                    get = { prefs.getBoolean(s(R.string.pref_long_tap_fullscreen), false) },
                    set = { on -> prefs.edit().putBoolean(s(R.string.pref_long_tap_fullscreen), on).apply() }),
            )),
        )
    )

    // ------------------------------------------------------------------ Offline maps and storage

    private fun offline() = SettingsPage(
        OFFLINE, s(R.string.pm_settings_offline), CR.drawable.plenty_ic_backup, s(R.string.pm_settings_offline_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Choice(s(R.string.pm_update_maps), s(R.string.pm_update_maps_info),
                    options = { listOf(PlentyMapUpdates.OFF to s(R.string.pm_update_off), PlentyMapUpdates.WIFI to s(R.string.pm_update_wifi),
                        PlentyMapUpdates.WIFI_CHARGING to s(R.string.pm_update_wifi_charging)) },
                    get = { PlentyMapUpdates.mode(a) }, set = { PlentyMapUpdates.setMode(a, it) }),
                SettingsRow.Toggle(s(R.string.autodownload), s(R.string.pm_offline_auto_info),
                    get = { Config.isAutodownloadEnabled() }, set = { on -> Config.setAutodownloadEnabled(on) }),
                SettingsRow.Choice(s(R.string.mobile_data), s(R.string.pm_offline_mobile_info),
                    options = {
                        val names = a.resources.getStringArray(R.array.mobile_data_options)
                        listOf(NetworkPolicy.Type.ASK, NetworkPolicy.Type.ALWAYS, NetworkPolicy.Type.NEVER).mapIndexed { i, t -> t.name to (names.getOrNull(i) ?: t.name) }
                    },
                    get = {
                        val t = Config.getUseMobileDataSettings()
                        if (t == NetworkPolicy.Type.NOT_TODAY || t == NetworkPolicy.Type.TODAY) NetworkPolicy.Type.ASK.name else t.name
                    },
                    set = { v -> Config.setUseMobileDataSettings(NetworkPolicy.Type.valueOf(v)) }),
                SettingsRow.Page(s(R.string.maps_storage), CR.drawable.plenty_ic_archive, STORAGE, summary = { storageNow() },
                    info = s(R.string.pm_offline_storage_info)),
            )),
        )
    )

    // ------------------------------------------------------------------ Battery

    private fun battery() = SettingsPage(
        BATTERY, s(R.string.pm_settings_battery), R.drawable.plenty_ic_battery, s(R.string.pm_settings_battery_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Choice(s(R.string.power_managment_title), s(R.string.pm_battery_info),
                    options = {
                        val names = a.resources.getStringArray(R.array.power_management_scheme)
                        a.resources.getStringArray(R.array.power_management_scheme_values).mapIndexed { i, v -> v.toInt() to (names.getOrNull(i) ?: v) }
                    },
                    get = { PowerManagment.getScheme() },
                    set = { v -> PowerManagment.setScheme(v) }),
            )),
        )
    )

    // ------------------------------------------------------------------ More privacy, and for tinkerers

    private fun more() = SettingsPage(
        MORE, s(R.string.pm_settings_more), CR.drawable.plenty_ic_lock, s(R.string.pm_settings_more_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Toggle(s(R.string.search_history_title), s(R.string.pm_more_history_info),
                    get = { Config.isSearchHistoryEnabled() },
                    set = { on ->
                        Config.setSearchHistoryEnabled(on)
                        if (!on) safe { app.organicmaps.sdk.search.SearchRecents.clear() }
                    }),
                SettingsRow.Toggle(s(R.string.pm_more_google), s(R.string.pm_more_google_info),
                    get = { Config.useGoogleServices() },
                    set = { on -> setGoogleLocation(on) },
                    visible = { googleLocationAvailable() }),
            )),
            SettingsSection(null, listOf(SettingsRow.Note(s(R.string.pm_more_location_note)))),
        )
    )

    private fun tinker() = SettingsPage(
        TINKER, s(R.string.pm_settings_tinker), CR.drawable.plenty_ic_key, s(R.string.pm_settings_tinker_info), listOf(
            SettingsSection(s(R.string.pm_tinker_maps), listOf(
                SettingsRow.Action(s(R.string.download_resources_custom_url_title), s(R.string.pm_tinker_server_info), value = {
                    customServer().ifEmpty { s(R.string.pm_tinker_server_default) }
                }) { act -> editServer(act) },
            )),
            SettingsSection(s(R.string.pm_tinker_problems), listOf(
                SettingsRow.Toggle(s(R.string.enable_logging), s(R.string.pm_tinker_logs_info),
                    get = { try { LogsManager.INSTANCE.isFileLoggingEnabled() } catch (_: Throwable) { false } },
                    set = { on ->
                        val ok = try { LogsManager.INSTANCE.setFileLoggingEnabled(on) } catch (_: Throwable) { false }
                        if (!ok) Toast.makeText(a, R.string.pm_tinker_logs_failed, Toast.LENGTH_LONG).show()
                        redraw()
                    }),
            )),
            SettingsSection(s(R.string.pm_tinker_links), listOf(
                SettingsRow.Action(s(R.string.pref_openexternallinks_title), s(R.string.pm_tinker_links_info),
                    visible = { Build.VERSION.SDK_INT >= Build.VERSION_CODES.S }) {
                    safe {
                        a.startActivity(Intent(android.provider.Settings.ACTION_APP_OPEN_BY_DEFAULT_SETTINGS)
                            .setData(android.net.Uri.fromParts("package", a.packageName, null)))
                    }
                },
            )),
        )
    )

    // ------------------------------------------------------------------ Roads to avoid

    private val avoidRows = listOf(
        Router.Vehicle to listOf(RoadType.Toll, RoadType.Motorway, RoadType.Ferry, RoadType.Dirty, RoadType.Paved),
        Router.Bicycle to listOf(RoadType.Ferry, RoadType.Dirty, RoadType.Steps, RoadType.Paved),
        Router.Pedestrian to listOf(RoadType.Ferry, RoadType.Dirty, RoadType.Steps, RoadType.Paved),
    )

    private fun avoidsAnything() = try {
        avoidRows.any { (router, _) -> RoutingOptions.hasAnyOptions(router) }
    } catch (_: Throwable) {
        false
    }

    private fun roadName(t: RoadType) = s(when (t) {
        RoadType.Toll -> R.string.avoid_tolls
        RoadType.Motorway -> R.string.avoid_motorways
        RoadType.Ferry -> R.string.avoid_ferry
        RoadType.Dirty -> R.string.avoid_unpaved
        RoadType.Steps -> R.string.avoid_steps
        else -> R.string.avoid_paved
    })

    private fun routerName(r: Router) = s(when (r) {
        Router.Vehicle -> R.string.pm_avoid_driving
        Router.Bicycle -> R.string.pm_avoid_cycling
        else -> R.string.pm_avoid_walking
    })

    private fun avoid() = SettingsPage(
        AVOID, s(R.string.routing_options_title), R.drawable.plenty_ic_directions, s(R.string.pm_avoid_desc),
        avoidRows.map { (router, roads) ->
            SettingsSection(routerName(router), roads.map { road ->
                SettingsRow.Toggle(roadName(road), info = if (road == RoadType.Dirty || road == RoadType.Paved) s(R.string.pm_avoid_surface_info) else null,
                    get = { try { RoutingOptions.hasOption(road, router) } catch (_: Throwable) { false } },
                    set = { on ->
                        safe {
                            if (on) {
                                // Avoiding unpaved and avoiding paved roads can't both be on
                                if (road == RoadType.Dirty) RoutingOptions.removeOption(RoadType.Paved, router)
                                if (road == RoadType.Paved) RoutingOptions.removeOption(RoadType.Dirty, router)
                                RoutingOptions.addOption(road, router)
                            } else RoutingOptions.removeOption(road, router)
                        }
                        redraw()
                    })
            })
        },
    )

    // ------------------------------------------------------------------ Map language

    /** Automatic, the local names, then the phone's languages, then every other language the map has, A to Z. */
    private fun mapLanguages(): List<Pair<String, String>> {
        val all = try {
            app.organicmaps.sdk.editor.Editor.nativeGetSupportedLanguages(false).toList()
        } catch (_: Throwable) {
            emptyList()
        }
        val phone = androidx.core.os.ConfigurationCompat.getLocales(a.resources.configuration).let { l ->
            (0 until l.size()).mapNotNull { l.get(it)?.language }
        }
        val first = phone.mapNotNull { code -> all.firstOrNull { it.code == code } }.distinctBy { it.code }
        val rest = all.filter { l -> first.none { it.code == l.code } }.sortedBy { it.name.lowercase() }
        return listOf(Language.AUTO_LANG_CODE to s(R.string.auto), Language.DEFAULT_LANG_CODE to s(R.string.pref_maplanguage_local)) +
            (first + rest).map { it.code to it.name }
    }

    // ------------------------------------------------------------------ Where maps are kept

    private val storages by lazy { StoragePathManager(a) }

    private fun storageNow(): String? = try {
        storages.scanAvailableStorages()
        storages.mStorages.getOrNull(storages.mCurrentStorageIndex)?.mLabel
    } catch (_: Throwable) {
        null
    }

    private fun mapsSize() = try {
        StorageUtils.getDirSizeRecursively(java.io.File(Framework.nativeGetWritableDir()), StoragePathManager.MOVABLE_FILES_FILTER)
    } catch (_: Throwable) {
        0L
    }

    private fun storage(): SettingsPage {
        safe { storages.scanAvailableStorages() }
        val size = mapsSize()
        val fmt = { n: Long -> android.text.format.Formatter.formatShortFileSize(a, n) }
        val rows = storages.mStorages.mapIndexed { i, item ->
            val current = i == storages.mCurrentStorageIndex
            val fits = item.mFreeSize >= size
            SettingsRow.Action(
                title = item.mLabel,
                info = item.mPath,
                value = {
                    when {
                        current -> s(R.string.pm_storage_in_use)
                        item.mIsReadonly -> s(R.string.pm_storage_read_only)
                        else -> a.getString(R.string.pm_storage_free, fmt(item.mFreeSize))
                    }
                },
                icon = if (current) R.drawable.plenty_ic_check else CR.drawable.plenty_ic_archive,
            ) { act ->
                when {
                    current -> {}
                    item.mIsReadonly -> Toast.makeText(act, R.string.pm_storage_read_only_info, Toast.LENGTH_LONG).show()
                    !fits -> Toast.makeText(act, act.getString(R.string.pm_storage_too_small, fmt(size)), Toast.LENGTH_LONG).show()
                    else -> moveMaps(act, storages.mStorages[storages.mCurrentStorageIndex].mPath, item.mPath, item.mLabel)
                }
            }
        }
        return SettingsPage(
            STORAGE, s(R.string.maps_storage), CR.drawable.plenty_ic_archive, a.getString(R.string.pm_storage_desc, fmt(size)),
            listOf(SettingsSection(null, rows.ifEmpty { listOf(SettingsRow.Note(s(R.string.pm_storage_none))) })),
        )
    }

    private fun moveMaps(act: Activity, from: String, to: String, label: String) {
        MapsDialogs.message(act, s(R.string.move_maps), act.getString(R.string.pm_storage_move_q, label), s(R.string.pm_storage_move), {
            val wait = MapsDialogs.progress(act, s(R.string.wait_several_minutes))
            ThreadPool.getStorage().execute {
                val ok = try { StoragePathManager.moveStorage(to, from) } catch (_: Throwable) { false }
                UiThread.run {
                    wait.dismiss()
                    if (ok) {
                        safe {
                            Framework.nativeChangeWritableDir(to)
                            Config.setStoragePath(to)
                        }
                    } else {
                        MapsDialogs.message(act, s(R.string.move_maps_error), s(R.string.pm_storage_move_failed), s(android.R.string.ok), {})
                    }
                    redraw()
                }
            }
        }, no = s(android.R.string.cancel))
    }

    // ------------------------------------------------------------------ Google Play location, your own map server

    private fun googleLocationAvailable() = try {
        (a.application as app.organicmaps.MwmApplication).locationProviderFactory.isGoogleLocationAvailable(a)
    } catch (_: Throwable) {
        false
    }

    @android.annotation.SuppressLint("MissingPermission")
    private fun setGoogleLocation(on: Boolean) {
        if (Config.useGoogleServices() == on) return
        Config.setUseGoogleService(on)
        safe {
            val helper = (a.application as app.organicmaps.MwmApplication).locationHelper
            if (helper.isActive) {
                helper.stop()
                helper.start()
            }
        }
    }

    private fun customServer() = Framework.normalizeServerUrl(prefs.getString(s(R.string.pref_custom_map_download_url), "") ?: "")

    private fun editServer(act: Activity) {
        MapsDialogs.text(act, s(R.string.download_resources_custom_url_title), s(R.string.download_resources_custom_url_message),
            customServer(), s(R.string.pm_tinker_server_hint)) { typed ->
            val url = typed.trim()
            if (url.isNotEmpty() && !url.startsWith("http://") && !url.startsWith("https://")) {
                s(R.string.download_resources_custom_url_error_scheme)
            } else {
                val normal = Framework.normalizeServerUrl(url)
                prefs.edit().putString(s(R.string.pref_custom_map_download_url), normal).apply()
                safe { Framework.applyCustomMapDownloadUrl(a, normal) }
                redraw()
                null
            }
        }
    }

    companion object {
        const val NAVIGATION = "pm_navigation"
        const val VOICE = "pm_voice"
        const val MAP_LOOK = "pm_map_look"
        const val BUTTONS = "pm_buttons"
        const val OFFLINE = "pm_offline"
        const val BATTERY = "pm_battery"
        const val MORE = "pm_more"
        const val TINKER = "pm_tinker"
        const val AVOID = "pm_avoid"
        const val STORAGE = "pm_storage"
    }
}
