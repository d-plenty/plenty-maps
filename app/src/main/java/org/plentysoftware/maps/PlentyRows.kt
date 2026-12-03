package org.plentysoftware.maps

import android.content.res.ColorStateList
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
 * the rows on one rounded card, each icon on a small filled tile like the settings pages.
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
                is ImageView -> {
                    v.background = PlentyUi.rounded(row.context, accent, 10)
                    v.imageTintList = ColorStateList.valueOf(PlentyTheme.onColor(accent))
                    v.setPadding(dp(6), dp(6), dp(6), dp(6))
                    (v.layoutParams as? LinearLayout.LayoutParams)?.let {
                        it.width = dp(36); it.height = dp(36); it.topMargin = 0; it.marginEnd = dp(14)
                        it.gravity = android.view.Gravity.CENTER_VERTICAL
                        v.layoutParams = it
                    }
                }
                is TextView -> {
                    v.setTextColor(text)
                    v.textSize = 16f
                }
            }
        }
    }
}
