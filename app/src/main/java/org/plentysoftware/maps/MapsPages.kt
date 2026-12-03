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
        else -> null
    }

    // ------------------------------------------------------------------ Navigation

    private fun navigation() = SettingsPage(
        NAVIGATION, s(R.string.pm_settings_navigation), CR.drawable.plenty_ic_send, s(R.string.pm_settings_navigation_info), listOf(
            SettingsSection(s(R.string.pm_nav_route), listOf(
                SettingsRow.Action(s(R.string.routing_options_title), s(R.string.pm_nav_options_info), value = {
                    s(if (try { RoutingOptions.hasAnyOptions(RoutingController.get().lastRouterType) } catch (_: Throwable) { false }) R.string.pm_nav_avoid_some else R.string.pm_nav_avoid_none)
                }) { screen("settings.RoutingOptionsFragment", s(R.string.routing_options_title)) },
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
                SettingsRow.Action(s(R.string.change_map_locale), s(R.string.pm_look_map_lang_info)) {
                    screen("editor.MapLanguagesFragment", s(R.string.change_map_locale))
                },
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
                SettingsRow.Action(s(R.string.maps_storage), s(R.string.pm_offline_storage_info)) {
                    screen("settings.StoragePathFragment", s(R.string.maps_storage))
                },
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
            )),
        )
    )

    private fun tinker() = SettingsPage(
        TINKER, s(R.string.pm_settings_tinker), CR.drawable.plenty_ic_key, s(R.string.pm_settings_tinker_info), listOf(
            SettingsSection(null, listOf(
                SettingsRow.Action(s(R.string.pm_tinker_engine), s(R.string.pm_tinker_engine_info)) {
                    screen("settings.AdvancedSettingsFragment", s(R.string.pm_settings_tinker))
                },
            )),
        )
    )

    companion object {
        const val NAVIGATION = "pm_navigation"
        const val VOICE = "pm_voice"
        const val MAP_LOOK = "pm_map_look"
        const val BUTTONS = "pm_buttons"
        const val OFFLINE = "pm_offline"
        const val BATTERY = "pm_battery"
        const val MORE = "pm_more"
        const val TINKER = "pm_tinker"
    }
}
