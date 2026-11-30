package me.cazan.zen

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

/**
 * Receives the remote's Assistant/voice button (ACTION_ASSIST and friends) and immediately
 * opens the app chosen in Settings → Remote buttons. No UI of its own; a plain Activity so
 * nothing from Compose is loaded on this path.
 */
class AssistActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        openButtonApp(this, zen.prefs.config.value.assistApp, "Assistant")
        finish()
    }
}

/** Opens [pkg] for a remote button named [button], or explains how to pick one. */
fun openButtonApp(context: Context, pkg: String?, button: String) {
    val pm = context.packageManager
    val intent = pkg?.let { pm.getLeanbackLaunchIntentForPackage(it) ?: pm.getLaunchIntentForPackage(it) }
    if (intent == null) {
        Toast.makeText(context, "Choose an app in DC Launcher settings → Remote buttons", Toast.LENGTH_LONG).show()
        return
    }
    try {
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "Can't open the $button-button app", Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, "Can't open the $button-button app", Toast.LENGTH_SHORT).show()
    }
}
