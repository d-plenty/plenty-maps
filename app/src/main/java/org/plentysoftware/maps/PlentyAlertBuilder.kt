package org.plentysoftware.maps

import android.app.Activity
import android.app.Dialog
import android.app.ProgressDialog
import android.content.Context
import android.content.ContextWrapper
import android.view.View
import androidx.appcompat.app.AlertDialog
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import org.plentysoftware.ui.PlentyDialogs

/**
 * CoMaps' own popups (about 70 of them: confirmations, errors, "please wait") in the Plenty look, the same as
 * Plenty's own dialogs: a rounded card in the page's colours, the main button filled with the accent colour.
 *
 * CoMaps' code makes them with `new MaterialAlertDialogBuilder(…)`; Plenty Maps makes them with this instead
 * (tools/plenty/upstream.sh keeps it that way when CoMaps' code is brought in again). Every dialog it makes is
 * styled as it appears, however it's shown (`show()`, `create()` then `show()`, or by a DialogFragment), and
 * even if the caller sets its own show listener.
 */
open class PlentyAlertBuilder : MaterialAlertDialogBuilder {
    constructor(context: Context) : super(context)
    constructor(context: Context, theme: Int) : super(context, theme)

    override fun create(): AlertDialog {
        val dialog = super.create()
        PlentyLook.whenShown(context, dialog)
        return dialog
    }
}

/** "Please wait" spinners CoMaps makes with ProgressDialog, in the Plenty look. */
@Suppress("DEPRECATION")
class PlentyProgressDialog(context: Context, theme: Int) : ProgressDialog(context, theme) {
    override fun onStart() {
        super.onStart()
        PlentyLook.style(context, this)
    }
}

object PlentyLook {
    /** The activity behind [context], if there is one (dialogs need it for the app's colours). */
    @JvmStatic
    fun activity(context: Context?): Activity? {
        var c = context
        while (c != null) {
            if (c is Activity) return c
            c = (c as? ContextWrapper)?.baseContext
        }
        return null
    }

    @JvmStatic
    fun style(context: Context?, dialog: Dialog) {
        val a = activity(context) ?: return
        if (a.isFinishing || a.isDestroyed) return
        try {
            PlentyDialogs.style(a, dialog)
        } catch (_: Throwable) {
        }
    }

    /** Styles [dialog] once its window is on screen (buttons exist by then). */
    @JvmStatic
    fun whenShown(context: Context?, dialog: Dialog) {
        val window = dialog.window ?: return
        window.decorView.addOnAttachStateChangeListener(object : View.OnAttachStateChangeListener {
            override fun onViewAttachedToWindow(v: View) {
                style(context, dialog)
                // A second time once the dialog has laid out its buttons and any list
                v.post { style(context, dialog) }
            }

            override fun onViewDetachedFromWindow(v: View) {}
        })
    }
}
