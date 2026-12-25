package com.you1mak.inputswitcher

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.TileService
import android.util.Log

class InputSwitcherTileService : TileService() {

    override fun onClick() {
        super.onClick()

        try {
            Log.d("InputSwitcher", "Tile clicked")

            val intent = Intent(this, PickerActivity::class.java).apply {
                addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_NO_HISTORY or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP
                )
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                val pendingIntent = PendingIntent.getActivity(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE
                )
                startActivityAndCollapse(pendingIntent)
            } else {
                @Suppress("DEPRECATION")
                startActivityAndCollapse(intent)
            }

            Log.d("InputSwitcher", "Picker activity launched")
        } catch (e: Exception) {
            Log.e("InputSwitcher", "Picker failed", e)
        }
    }
}
