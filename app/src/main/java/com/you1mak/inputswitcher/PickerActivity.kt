package com.you1mak.inputswitcher

import android.app.Activity
import android.os.Bundle
import android.view.inputmethod.InputMethodManager

class PickerActivity : Activity() {

    private var pickerShown = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus && !pickerShown) {
            pickerShown = true
            window.decorView.post {
                val imm = getSystemService(INPUT_METHOD_SERVICE) as? InputMethodManager
                imm?.showInputMethodPicker()
            }
        } else if (!hasFocus && pickerShown) {
            // لما نافذة اختيار الكيبورد تفتح، الـ Activity بتفقد الـ focus
            // ما تقفلها فوراً عشان ما تطيّر النافذة
        }
    }

    override fun onResume() {
        super.onResume()
        // لو رجعنا للـ Activity بعد ما المستخدم قفل القائمة، اقفلها
        if (pickerShown) {
            finish()
        }
    }
}
