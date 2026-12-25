package com.you1mak.inputswitcher

import android.app.Activity
import android.os.Bundle
import android.view.inputmethod.InputMethodManager

class PickerActivity : Activity() {

    private var pickerOpened = false
    private var focusLostAfterPicker = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)

        if (hasFocus) {
            if (!pickerOpened) {
                pickerOpened = true
                window.decorView.post {
                    val imm = getSystemService(INPUT_METHOD_SERVICE) as? InputMethodManager
                    imm?.showInputMethodPicker()
                }
            } else if (focusLostAfterPicker) {
                finishAndRemoveTask()
            }
        } else if (pickerOpened) {
            focusLostAfterPicker = true
        }
    }

    override fun onStop() {
        super.onStop()
        if (pickerOpened && !isFinishing) {
            finish()
        }
    }
}
