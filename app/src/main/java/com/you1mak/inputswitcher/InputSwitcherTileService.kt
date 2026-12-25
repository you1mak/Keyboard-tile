package com.you1mak.inputswitcher

import android.service.quicksettings.TileService
import android.view.inputmethod.InputMethodManager
import android.util.Log

class InputSwitcherTileService : TileService() {

    override fun onClick() {
        super.onClick()

        try {
            Log.d("InputSwitcher", "Tile clicked")

            val imm = getSystemService(INPUT_METHOD_SERVICE)
                as? InputMethodManager

            Log.d("InputSwitcher", "IMM available: ${imm != null}")

            if (imm != null) {
                imm.showInputMethodPicker()
                Log.d("InputSwitcher", "Picker requested")
            }
        } catch (e: Exception) {
            Log.e("InputSwitcher", "Picker failed", e)
        }
    }
}
