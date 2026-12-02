package com.reloj.minecraft

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.util.Calendar

class ClockWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val views = build(context)
        for (id in ids) manager.updateAppWidget(id, views)
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == Intent.ACTION_TIME_CHANGED || intent.action == Intent.ACTION_TIMEZONE_CHANGED) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, ClockWidget::class.java))
            onUpdate(context, manager, ids)
        }
    }

    private fun build(context: Context): RemoteViews {
        val views = RemoteViews(context.packageName, R.layout.widget_clock)
        val h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val bg = when {
            h < 5 || h >= 20 -> R.drawable.bg_night
            h < 7 -> R.drawable.bg_dawn
            h < 17 -> R.drawable.bg_day
            else -> R.drawable.bg_dusk
        }
        val orb = if (h < 6 || h >= 19) R.drawable.moon else R.drawable.sun
        views.setInt(R.id.root, "setBackgroundResource", bg)
        views.setImageViewResource(R.id.orb, orb)
        return views
    }
}
