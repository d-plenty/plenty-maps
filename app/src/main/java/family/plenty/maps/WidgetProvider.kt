package family.plenty.maps

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

/** The home-screen bar: tap to search, or go straight to Home, Work, or recording a track. */
class WidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        fun open(code: Int, action: String) = PendingIntent.getActivity(context, 500 + code,
            Intent(context, MainActivity::class.java).setAction(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val views = RemoteViews(context.packageName, R.layout.widget_bar).apply {
            setOnClickPendingIntent(R.id.widget_search, open(1, MainActivity.ACTION_SEARCH))
            setOnClickPendingIntent(R.id.widget_home, open(2, MainActivity.ACTION_DIRECTIONS_HOME))
            setOnClickPendingIntent(R.id.widget_work, open(3, MainActivity.ACTION_DIRECTIONS_WORK))
            setOnClickPendingIntent(R.id.widget_record, open(4, MainActivity.ACTION_RECORD))
        }
        ids.forEach { manager.updateAppWidget(it, views) }
    }
}
