package com.you1mak.inputswitcher

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.view.inputmethod.InputMethodManager

class InputSwitcherTileService : TileService() {

    override fun onClick() {
        super.onClick()

        val imm = getSystemService(InputMethodManager::class.java)
        imm?.showInputMethodPicker()
    }
}
