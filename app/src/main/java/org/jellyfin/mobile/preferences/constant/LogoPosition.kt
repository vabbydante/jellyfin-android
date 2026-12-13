package org.jellyfin.mobile.preferences.constant

import androidx.annotation.StringRes
import org.jellyfin.mobile.R

enum class LogoPosition(@StringRes val nameRes: Int) {
	TOP_LEFT(R.string.logo_position_top_left),
	TOP_RIGHT(R.string.logo_position_top_right),
	BOTTOM_LEFT(R.string.logo_position_bottom_left),
	BOTTOM_RIGHT(R.string.logo_position_bottom_right)
}
