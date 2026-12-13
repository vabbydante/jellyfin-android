package org.jellyfin.mobile.preferences.constant

import androidx.annotation.StringRes
import org.jellyfin.mobile.R

enum class LogoSize(@StringRes val nameRes: Int) {
	SMALL(R.string.logo_size_small),
	MEDIUM(R.string.logo_size_medium),
	LARGE(R.string.logo_size_large)
}
