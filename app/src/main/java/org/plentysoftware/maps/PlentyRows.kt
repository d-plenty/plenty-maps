package org.plentysoftware.maps

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.widget.NestedScrollView
import org.plentysoftware.theme.PlentyTheme
import org.plentysoftware.ui.PlentyUi
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperTextColor

/**
 * Gives CoMaps' plain lists of switches (Roads to avoid for walking, cycling and driving) the Plenty look:
 * the rows on one rounded card, like Plenty's own Roads to avoid page in Settings.
 */
object PlentyRows {
    @JvmStatic
    fun cards(root: View) {
        try {
            val c = root.context
            val list = ((root as? NestedScrollView)?.getChildAt(0) ?: root) as? LinearLayout ?: return
            val page = c.getProperBackgroundColor()
            val text = c.getProperTextColor()
            val accent = PlentyTheme.buttonColor(c)
            val dp = { v: Int -> PlentyUi.dp(c, v) }
            root.setBackgroundColor(page)
            list.setPadding(dp(16), dp(12), dp(16), dp(16))
            list.background = null
            // the rows onto one card
            val rows = (0 until list.childCount).map { list.getChildAt(it) }
            val card = LinearLayout(c).apply {
                orientation = LinearLayout.VERTICAL
                background = PlentyUi.rounded(c, PlentyUi.cardColor(c), 20)
                setPadding(0, dp(4), 0, dp(4))
                clipToOutline = true
            }
            list.removeAllViews()
            rows.forEach { row ->
                card.addView(row)
                (row as? ViewGroup)?.let { style(it, accent, text, dp) }
            }
            list.addView(card, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        } catch (_: Throwable) {
            // leave CoMaps' own look rather than break the screen
        }
    }

    private fun style(row: ViewGroup, accent: Int, text: Int, dp: (Int) -> Int) {
        row.setPadding(dp(12), dp(4), dp(4), dp(4))
        row.minimumHeight = dp(60)
        (row as? LinearLayout)?.gravity = android.view.Gravity.CENTER_VERTICAL
        for (i in 0 until row.childCount) {
            when (val v = row.getChildAt(i)) {
                // CoMaps' little pictures (a ferry, a toll sign) are old pixel art that can't be recoloured: the rows
                // read like Plenty's own Roads to avoid page without them
                is ImageView -> v.visibility = View.GONE
                is TextView -> {
                    v.setTextColor(text)
                    v.textSize = 16f
                }
            }
        }
    }
}
