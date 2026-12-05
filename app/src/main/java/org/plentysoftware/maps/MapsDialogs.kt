package org.plentysoftware.maps

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import org.plentysoftware.ui.PlentyUi
import org.plentysoftware.ui.showPlenty
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.commons.extensions.getProperTextColor

/**
 * Dialogs in the Plenty look wherever they open (the map or the Plenty settings pages): a rounded card in the
 * page's colours, the words in the page's text colour, the main button filled with the accent colour.
 */
object MapsDialogs {
    fun builder(activity: Activity): AlertDialog.Builder = AlertDialog.Builder(activity)

    /** A list to pick one from, with an optional Cancel. */
    fun list(activity: Activity, title: String, items: List<String>, pick: (Int) -> Unit): AlertDialog {
        val text = activity.getProperTextColor()
        val pad = PlentyUi.dp(activity, 24)
        val adapter = object : ArrayAdapter<String>(activity, android.R.layout.simple_list_item_1, items) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val v = super.getView(position, convertView, parent) as TextView
                v.setTextColor(text)
                v.textSize = 16f
                v.setPadding(pad, v.paddingTop, pad, v.paddingBottom)
                return v
            }
        }
        return builder(activity)
            .setTitle(title)
            .setAdapter(adapter) { _, i -> pick(i) }
            .setNegativeButton(android.R.string.cancel, null)
            .showPlenty(activity)
    }

    /** A message with a main button and an optional second one. */
    fun message(
        activity: Activity, title: String, message: String, yes: String, onYes: () -> Unit,
        no: String? = null, onNo: () -> Unit = {}, cancelable: Boolean = true,
    ): AlertDialog {
        val b = builder(activity).setTitle(title).setMessage(message).setCancelable(cancelable)
            .setPositiveButton(yes) { _, _ -> onYes() }
        if (no != null) b.setNegativeButton(no) { _, _ -> onNo() }
        if (cancelable) b.setOnCancelListener { onNo() }
        return b.showPlenty(activity)
    }

    /** A spinner and a line while something long runs. Can't be closed: dismiss it when the work is done. */
    fun progress(activity: Activity, message: String): AlertDialog {
        val dp = { v: Int -> PlentyUi.dp(activity, v) }
        val row = android.widget.LinearLayout(activity).apply {
            orientation = android.widget.LinearLayout.HORIZONTAL
            gravity = android.view.Gravity.CENTER_VERTICAL
            setPadding(dp(24), dp(20), dp(24), dp(8))
            addView(android.widget.ProgressBar(activity).apply {
                isIndeterminate = true
                indeterminateTintList = android.content.res.ColorStateList.valueOf(activity.getProperPrimaryColor())
            }, android.widget.LinearLayout.LayoutParams(dp(36), dp(36)))
            addView(TextView(activity).apply {
                text = message
                textSize = 16f
                setTextColor(activity.getProperTextColor())
                setPadding(dp(16), 0, 0, 0)
            })
        }
        return builder(activity).setView(row).setCancelable(false).showPlenty(activity)
    }

    /**
     * A line of text to type, which may be left empty. [check] returns a problem to show under the field (the dialog
     * stays open), or null when the text was taken.
     */
    fun text(activity: Activity, title: String, message: String?, initial: String, hint: String, check: (String) -> String?): AlertDialog {
        val dp = { v: Int -> PlentyUi.dp(activity, v) }
        val colour = activity.getProperTextColor()
        val field = android.widget.EditText(activity).apply {
            this.hint = hint
            contentDescription = hint
            setText(initial)
            setSelection(initial.length)
            setTextColor(colour)
            minHeight = dp(52)
            isSingleLine = true
            inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_URI
        }
        val problem = TextView(activity).apply {
            textSize = 13f
            setTextColor(0xFFC62828.toInt())
            visibility = View.GONE
        }
        val box = android.widget.LinearLayout(activity).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setPadding(dp(24), dp(4), dp(24), 0)
            if (!message.isNullOrEmpty()) addView(TextView(activity).apply {
                text = message
                textSize = 14f
                setTextColor(colour)
                setPadding(0, 0, 0, dp(8))
            })
            addView(field)
            addView(problem)
        }
        val dialog = builder(activity).setTitle(title).setView(box)
            .setPositiveButton(org.fossify.commons.R.string.ok, null)
            .setNegativeButton(android.R.string.cancel, null)
            .showPlenty(activity)
        dialog.getButton(android.content.DialogInterface.BUTTON_POSITIVE)?.setOnClickListener {
            val wrong = check(field.text.toString())
            if (wrong == null) dialog.dismiss() else {
                problem.text = wrong
                problem.visibility = View.VISIBLE
            }
        }
        return dialog
    }
}
