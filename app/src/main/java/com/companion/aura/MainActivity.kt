package com.companion.aura

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.text.TextUtils
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("AURA Companion System Initialization", style = MaterialTheme.typography.headlineSmall)
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(onClick = { requestOverlayPermission() }) {
                        Text("1. Grant Overlay Window Permission")
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { requestAccessibilityPermission() }) {
                        Text("2. Enable Core Context Parser")
                    }
                    Spacer(modifier = Modifier.height(32.dp))
                    Button(onClick = { startCompanionApp() }) {
                        Text("Boot AURA System Engine")
                    }
                }
            }
        }
    }

    private fun requestOverlayPermission() {
        if (!Settings.canDrawOverlays(this)) {
            val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))
            startActivity(intent)
        } else {
            Toast.makeText(this, "Overlay permission already active.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun requestAccessibilityPermission() {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        startActivity(intent)
    }

    private fun startCompanionApp() {
        if (Settings.canDrawOverlays(this)) {
            val intent = Intent(this, AuraOverlayService::class.java)
            startForegroundService(intent)
            finish()
        } else {
            Toast.makeText(this, "Please fulfill system permissions before launching.", Toast.LENGTH_LONG).show()
        }
    }
}