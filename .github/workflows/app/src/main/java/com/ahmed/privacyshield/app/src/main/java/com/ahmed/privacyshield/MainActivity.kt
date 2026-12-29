package com.ahmed.privacyshield

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val toggleButton = Button(this).apply {
            text = "تشغيل / إيقاف الفلتر"
            setOnClickListener {
                if (canDrawOverlays()) {
                    val intent = Intent(this@MainActivity, OverlayService::class.java)
                    if (!isRunning) {
                        startService(intent)
                        isRunning = true
                        text = "إيقاف الفلتر"
                    } else {
                        stopService(intent)
                        isRunning = false
                        text = "تشغيل الفلتر"
                    }
                } else {
                    requestOverlayPermission()
                }
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(toggleButton)
        }

        setContentView(layout)
    }

    private fun canDrawOverlays(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Settings.canDrawOverlays(this)
        } else {
            true
        }
    }

    private fun requestOverlayPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }
    }
}
