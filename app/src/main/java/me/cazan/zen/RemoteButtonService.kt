package me.cazan.zen

import android.accessibilityservice.AccessibilityService
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent

/**
 * Catches the Google TV Streamer remote's star button (KEYCODE_MACRO_1). Google TV routes that
 * key straight to its own launcher as a global key, so no app ever sees it; an accessibility
 * service with key filtering is the only place a third-party app can intercept it first.
 * Reads nothing on screen and handles no other key.
 */
class RemoteButtonService : AccessibilityService() {
    override fun onKeyEvent(event: KeyEvent): Boolean {
        if (event.keyCode != KeyEvent.KEYCODE_MACRO_1) return false
        val pkg = zen.prefs.config.value.starApp ?: return false // unmapped: leave the key to the system
        if (event.action == KeyEvent.ACTION_UP && !event.isCanceled) openButtonApp(this, pkg, "star")
        return true
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
}
