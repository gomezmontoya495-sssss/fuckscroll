package com.tuapp.fuckscroll

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.graphics.Color
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent

class AntiScrollService : AccessibilityService() {

    private var windowManager: WindowManager? = null
    private var overlayView: View? = null
    private var isOverlayShown = false

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        overlayView = View(this).apply {
            setBackgroundColor(Color.parseColor("#CC555555"))
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val currentPkg = event.packageName?.toString() ?: return

        val prefs = getSharedPreferences("fuckscroll_prefs", Context.MODE_PRIVATE)
        val enabled = prefs.getBoolean("enabled", true)
        if (!enabled) {
            ocultarFiltro()
            return
        }

        val rawApps = prefs.getString(
            "blocked_apps",
            "com.instagram.android,com.zhiliaoapp.musically,com.google.android.youtube"
        ) ?: ""
        val blockedList = rawApps.split(",").map { it.trim() }.filter { it.isNotEmpty() }

        if (blockedList.contains(currentPkg)) {
            mostrarFiltro()
        } else {
            ocultarFiltro()
        }
    }

    private fun mostrarFiltro() {
        if (isOverlayShown || overlayView == null) return
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
        }
        windowManager?.addView(overlayView, params)
        isOverlayShown = true
    }

    private fun ocultarFiltro() {
        if (!isOverlayShown || overlayView == null) return
        windowManager?.removeView(overlayView)
        isOverlayShown = false
    }

    override fun onInterrupt() {
        ocultarFiltro()
    }
}
