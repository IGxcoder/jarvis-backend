package com.jarvis.assistant.ui

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.WindowManager
import android.widget.RelativeLayout
import android.widget.TextView

class JarvisActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(
            WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
            WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
            WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        )
        val root = RelativeLayout(this).apply {
            setBackgroundColor(Color.parseColor("#050505"))
            layoutParams = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.MATCH_PARENT
            )
        }
        val label = TextView(this).apply {
            text = "JARVIS"
            textSize = 40f
            setTextColor(Color.parseColor("#00ffff"))
            layoutParams = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                addRule(RelativeLayout.CENTER_IN_PARENT, RelativeLayout.TRUE)
            }
        }
        val status = TextView(this).apply {
            text = "Always Active - Listening"
            textSize = 16f
            setTextColor(Color.parseColor("#00ffff"))
            layoutParams = RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                addRule(RelativeLayout.BELOW, label.id)
                addRule(RelativeLayout.CENTER_HORIZONTAL, RelativeLayout.TRUE)
            }
        }
        root.addView(label)
        root.addView(status)
        setContentView(root)
    }
}
