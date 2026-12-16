// JarvisActivity.kt - Lock screen active UI
package com.jarvis.assistant.ui

import android.app.Activity
import android.os.Bundle
import android.view.WindowManager
import android.widget.TextView

class JarvisActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Show on lock screen
        window.addFlags(
            WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
            WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        )
        setContentView(R.layout.activity_jarvis)
    }
}
