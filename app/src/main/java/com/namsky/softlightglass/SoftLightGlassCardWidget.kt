package com.namsky.softlightglass

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class SoftLightGlassCardWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_soft_light_glass_card)
            views.setOnClickPendingIntent(
                R.id.widget_root_card,
                SoftLightGlassMinimalWidget.createClockPendingIntent(context, appWidgetId + 10000)
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
