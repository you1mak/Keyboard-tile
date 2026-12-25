package com.you1mak.inputswitcher

import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.view.inputmethod.InputMethodManager
import android.app.PendingIntent

class InputSwitcherTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()

        qsTile?.apply {
            state = Tile.STATE_INACTIVE
            updateTile()
        }
    }

    override fun onClick() {
        super.onClick()

        val imm = getSystemService(INPUT_METHOD_SERVICE)
            as? InputMethodManager

        if (imm != null) {
            imm.showInputMethodPicker()
        } else {
            val intent = Intent(
                Settings.ACTION_INPUT_METHOD_SETTINGS
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            if (Build.VERSION.SDK_INT >= 34) {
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
        }
    }
}
