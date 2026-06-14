package com.companion.aura

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AuraScreenParserService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        val rootNode = rootInActiveWindow ?: return
        val stringBuilder = StringBuilder()
        flattenLayoutTree(rootNode, stringBuilder)

        val screenContext = stringBuilder.toString()
        if (screenContext.isNotEmpty()) {
            val intent = Intent("com.companion.aura.SCREEN_MUTATION").apply {
                putExtra("EXTRA_CONTEXT_PAYLOAD", screenContext)
            }
            sendBroadcast(intent)
        }
    }

    private fun flattenLayoutTree(node: AccessibilityNodeInfo, builder: StringBuilder) {
        node.text?.let {
            if (it.isNotBlank()) builder.append(" ").append(it)
        }
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            flattenLayoutTree(child, builder)
        }
    }

    override fun onInterrupt() {}
}