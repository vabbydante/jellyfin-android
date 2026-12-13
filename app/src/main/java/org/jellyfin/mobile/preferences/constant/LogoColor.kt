package org.jellyfin.mobile.preferences.constant

import androidx.annotation.StringRes
import org.jellyfin.mobile.R

enum class LogoColor(@StringRes val nameRes: Int) {
	ORIGINAL(R.string.logo_color_original),
	WHITE(R.string.logo_color_white),
	BLACK(R.string.logo_color_black)
}
