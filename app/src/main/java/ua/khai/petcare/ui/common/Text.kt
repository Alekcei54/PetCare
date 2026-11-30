package ua.khai.petcare.ui.common

import androidx.annotation.ColorInt
import androidx.core.text.bold
import androidx.core.text.buildSpannedString
import androidx.core.text.color

/** Будує текст, у якому друга частина виділена кольором (і жирним), напр. "Already ... Sign In". */
fun accentText(
    base: CharSequence,
    accent: CharSequence,
    @ColorInt color: Int,
    bold: Boolean = true
): CharSequence = buildSpannedString {
    append(base)
    color(color) { if (bold) bold { append(accent) } else append(accent) }
}
