package com.you1mak.inputswitcher

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class InputSwitcherTileService : TileService() {

    override fun onClick() {
        super.onClick()

        qsTile?.apply {
            label = "تم استقبال الضغط"
            state = Tile.STATE_ACTIVE
            updateTile()
        }

        Toast.makeText(
            this,
            "onClick يعمل!",
            Toast.LENGTH_LONG
        ).show()
    }
}
