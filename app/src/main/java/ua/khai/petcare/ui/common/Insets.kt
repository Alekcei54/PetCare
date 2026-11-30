package ua.khai.petcare.ui.common

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

/**
 * Додає до відступів view висоту системних панелей (статус-бару і навігації),
 * щоб вміст не заходив під них у режимі edge-to-edge.
 */
fun View.applySystemBarsPadding(top: Boolean = true, bottom: Boolean = true) {
    val start = paddingTop
    val end = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
        view.updatePadding(
            top = if (top) start + bars.top else start,
            bottom = if (bottom) end + bars.bottom else end
        )
        insets
    }
}
