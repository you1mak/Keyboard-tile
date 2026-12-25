package com.you1mak.inputswitcher

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.os.Handler
import android.os.Looper

class InputSwitcherTileService : TileService() {

    override fun onClick() {
        super.onClick()

        qsTile?.apply {
            state = if (state == Tile.STATE_ACTIVE) {
                Tile.STATE_INACTIVE
            } else {
                Tile.STATE_ACTIVE
            }
            updateTile()
        }
    }
}
