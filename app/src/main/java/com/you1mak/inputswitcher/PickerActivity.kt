package com.you1mak.inputswitcher

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.inputmethod.InputMethodManager

class PickerActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val imm = getSystemService(INPUT_METHOD_SERVICE) as? InputMethodManager
        imm?.showInputMethodPicker()

        // تأخير بسيط جداً عشان القائمة تلحق تظهر قبل ما تتقفل الـ Activity
        Handler(Looper.getMainLooper()).postDelayed({
            finish()
        }, 200)
    }
}
