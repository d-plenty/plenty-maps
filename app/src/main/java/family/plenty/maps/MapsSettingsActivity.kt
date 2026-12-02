package family.plenty.maps

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import app.organicmaps.BuildConfig
import app.organicmaps.R
import app.organicmaps.help.HelpActivity
import app.organicmaps.sdk.settings.UnitLocale
import app.organicmaps.settings.SettingsActivity
import family.plenty.theme.PlentyRegion
import family.plenty.settings.PlentySettingsScreen
import family.plenty.settings.SettingsPage
import family.plenty.settings.SettingsRow
import family.plenty.settings.SettingsSection
import family.plenty.settings.SharedPages
import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.extensions.toast

/**
 * Plenty Maps' settings, the same shape as every Plenty app: its own sections first (Maps and navigation,
 * Home and Work, OpenStreetMap), then Look and feel, Sync and your data, Privacy and security, and Help. The map's
 * own detailed settings are CoMaps' pages, opened from here.
 */
class MapsSettingsActivity : BaseSimpleActivity() {
    override fun getAppIconIDs() = arrayListOf(R.mipmap.ic_launcher)
    override fun getAppLauncherName() = getString(R.string.app_name)
    override fun getRepositoryName() = null

    private lateinit var screen: PlentySettingsScreen

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        screen = PlentySettingsScreen(this, ::page) { row ->
            // Units in Language and region is the map's units too (distances, speeds, heights)
            if (row.title == s(org.fossify.commons.R.string.plenty_units)) unitsToMap()
            if (SharedPages.changesLook(row, this)) recreate()
        }
        screen.onCreate()
    }

    override fun onResume() {
        super.onResume()
        unitsFromMap()
        screen.onResume()
    }

    private fun unitsToMap() {
        try {
            UnitLocale.setUnits(if (PlentyRegion.metric(this)) UnitLocale.UNITS_METRIC else UnitLocale.UNITS_FOOT)
        } catch (_: Throwable) {
        }
    }

    /** If the units were changed in Navigation (CoMaps' page), show that here too. */
    private fun unitsFromMap() {
        try {
            val map = UnitLocale.getUnits()
            if (map != UnitLocale.UNITS_UNDEFINED && (map == UnitLocale.UNITS_METRIC) != PlentyRegion.metric(this)) {
                PlentyRegion.setUnitsChoice(this, if (map == UnitLocale.UNITS_METRIC) PlentyRegion.METRIC else PlentyRegion.IMPERIAL)
            }
        } catch (_: Throwable) {
        }
    }

    private fun s(id: Int) = getString(id)

    private fun page(id: String): SettingsPage? = when (id) {
        PlentySettingsScreen.MAIN -> main()
        ABOUT -> about()
        HOUSEHOLD -> household()
        family.plenty.settings.ConnectPage.ID -> family.plenty.settings.ConnectPage.page(
            activity = this,
            kinds = listOf(PlentyMapsSync.PLACES to s(R.string.pm_sync_places)),
            syncNow = {
                toast(org.fossify.commons.R.string.plenty_connect_syncing)
                PlentyMapsSync.maybeSync(this, force = true) { problem ->
                    runOnUiThread {
                        toast(problem ?: s(org.fossify.commons.R.string.plenty_connect_sync_done))
                        if (!isDestroyed) screen.draw()
                    }
                }
            },
            redraw = { screen.draw() },
        )
        else -> SharedPages.shared(this, id) { screen.draw() }
    }

    /** One of CoMaps' own settings pages, opened straight away. */
    private fun coMaps(title: Int, fragment: String, icon: Int, info: Int? = null) =
        SettingsRow.Action(s(title), info?.let { s(it) }, icon = icon) { a ->
            a.startActivity(
                Intent(a, SettingsActivity::class.java)
                    .putExtra(SettingsActivity.EXTRA_FRAGMENT, "app.organicmaps.settings.$fragment")
                    .putExtra(SettingsActivity.EXTRA_TITLE, s(title))
            )
        }

    private fun main(): SettingsPage {
        SharedPages.issuesUrl = "$REPO/issues"
        SharedPages.usesUnits = true
        return SharedPages.main(
            context = this,
            icon = org.fossify.commons.R.drawable.plenty_ic_globe,
            description = s(R.string.pm_settings_desc),
            appSections = listOf(
                SettingsSection(
                    s(R.string.pm_settings_maps), listOf(
                        coMaps(R.string.pm_settings_navigation, "NavigationSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_send,
                            R.string.pm_settings_navigation_info),
                        coMaps(R.string.pm_settings_map_look, "MapAppearanceSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_palette,
                            R.string.pm_settings_map_look_info),
                        coMaps(R.string.pm_settings_screen, "InterfaceSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_accessibility,
                            R.string.pm_settings_screen_info),
                        coMaps(R.string.pm_settings_offline, "DataManagementSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_backup,
                            R.string.pm_settings_offline_info),
                        coMaps(R.string.pm_settings_battery, "PowerSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_bell,
                            R.string.pm_settings_battery_info),
                    )
                ),
                SettingsSection(
                    s(R.string.pm_settings_places), listOf(
                        SettingsRow.Action(s(R.string.plenty_home), value = { placeValue(PlentyPlaces.HOME) }, icon = org.fossify.commons.R.drawable.plenty_ic_home) { a ->
                            PlentyPlaces.choose(a, PlentyPlaces.HOME) { screen.draw() }
                        },
                        SettingsRow.Action(s(R.string.plenty_work), value = { placeValue(PlentyPlaces.WORK) }, icon = R.drawable.plenty_ic_work) { a ->
                            PlentyPlaces.choose(a, PlentyPlaces.WORK) { screen.draw() }
                        },
                        SettingsRow.Action(s(R.string.pm_settings_osm), s(R.string.pm_settings_osm_info), icon = org.fossify.commons.R.drawable.plenty_ic_person) { a ->
                            a.startActivity(Intent(a, app.organicmaps.editor.ProfileActivity::class.java))
                        },
                    )
                ),
            ),
            syncRows = listOf(
                SettingsRow.Page(s(R.string.pm_household), org.fossify.commons.R.drawable.plenty_ic_home, HOUSEHOLD,
                    summary = { PlentyMapsSync.shared(this).size.takeIf { it > 0 }?.toString() }),
                SettingsRow.Action(s(R.string.plenty_restore_title), s(R.string.plenty_restore_how), icon = org.fossify.commons.R.drawable.plenty_ic_backup) { a ->
                    a.startActivity(Intent(a, PlentyRestoreActivity::class.java))
                },
            ),
            helpUrl = "$REPO#readme",
            aboutPage = ABOUT,
            extraHelp = listOf(
                coMaps(R.string.pm_settings_more, "PrivacySettingsFragment", org.fossify.commons.R.drawable.plenty_ic_lock,
                    R.string.pm_settings_more_info),
                coMaps(R.string.pm_settings_tinker, "AdvancedSettingsFragment", org.fossify.commons.R.drawable.plenty_ic_key,
                    R.string.pm_settings_tinker_info),
            ),
        )
    }

    /** Which of your lists the household sees (through Plenty Connect). */
    private fun household(): SettingsPage {
        val lists = app.organicmaps.sdk.bookmarks.data.BookmarkManager.INSTANCE.categories.map { it.name }.filterNot { PlentyMapsSync.isMirror(it) }
        val joined = family.plenty.connect.Connect.client(this).isJoined
        val rows: List<SettingsRow> = lists.map { name ->
            SettingsRow.Toggle(
                title = name,
                get = { name in PlentyMapsSync.shared(this) },
                set = { on ->
                    PlentyMapsSync.setShared(this, name, on)
                    PlentyMapsSync.maybeSync(this, force = true)
                },
            )
        }
        return SettingsPage(
            HOUSEHOLD, s(R.string.pm_household), org.fossify.commons.R.drawable.plenty_ic_home, s(R.string.pm_household_desc), listOf(
                SettingsSection(s(R.string.pm_household_label), rows.ifEmpty { listOf(SettingsRow.Note(s(R.string.pm_household_none))) }),
                SettingsSection(null, listOf(SettingsRow.Note(s(if (joined) R.string.pm_household_note else R.string.pm_household_join)))),
            )
        )
    }

    private fun placeValue(which: String) = s(if (PlentyPlaces.get(this, which) == null) R.string.pm_not_set else R.string.pm_set)

    private fun about() = SettingsPage(
        ABOUT, s(R.string.pm_about_title), org.fossify.commons.R.drawable.plenty_ic_about, s(R.string.pm_about_desc), listOf(
            SettingsSection(
                null, listOf(
                    SettingsRow.Action(s(R.string.pm_version), value = { BuildConfig.VERSION_NAME }) {},
                    SettingsRow.Action(s(R.string.pm_licence), value = { "GPL-3.0" }) { open(it, "$REPO/blob/main/LICENSE") },
                    SettingsRow.Action(s(R.string.pm_source), value = { REPO.removePrefix("https://") }) { open(it, REPO) },
                    SettingsRow.Action(s(R.string.pm_privacy_policy)) { open(it, PlentyMaps.PRIVACY_URL) },
                )
            ),
            SettingsSection(
                s(R.string.pm_credits), listOf(
                    SettingsRow.Note(s(R.string.pm_credits_body)),
                    SettingsRow.Action(s(R.string.pm_about_comaps), icon = org.fossify.commons.R.drawable.plenty_ic_info) { a ->
                        a.startActivity(Intent(a, HelpActivity::class.java))
                    },
                    SettingsRow.Action(s(R.string.pm_support_comaps), icon = org.fossify.commons.R.drawable.plenty_ic_feedback) {
                        open(it, "https://www.comaps.app/donate/")
                    },
                    SettingsRow.Action(s(R.string.pm_osm_copyright), icon = org.fossify.commons.R.drawable.plenty_ic_globe) {
                        open(it, "https://www.openstreetmap.org/copyright")
                    },
                )
            ),
        )
    )

    private fun open(activity: Activity, url: String) = SharedPages.openLink(activity, url)

    companion object {
        const val ABOUT = "about"
        const val HOUSEHOLD = "household"
        private const val REPO = "https://github.com/d-plenty/plenty-maps"
    }
}
