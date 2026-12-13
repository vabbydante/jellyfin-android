package org.jellyfin.mobile.player.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.rememberAsyncImagePainter
import org.jellyfin.mobile.R
import org.jellyfin.mobile.app.AppPreferences
import org.jellyfin.mobile.preferences.constant.LogoColor
import org.jellyfin.mobile.preferences.constant.LogoPosition
import org.jellyfin.mobile.preferences.constant.LogoSize
import org.koin.compose.koinInject

@Composable
fun PlayerLogoOverlay(
    itemName: String?,
    controlsVisible: Boolean,
    modifier: Modifier = Modifier,
    appPreferences: AppPreferences = koinInject()
) {
    if (!appPreferences.playbackLogoEnabled) return

    val showLogo = appPreferences.playbackLogoShowAlways || controlsVisible

    AnimatedVisibility(
        visible = showLogo,
        enter = fadeIn(),
        exit = fadeOut(),
        modifier = modifier
    ) {
        val position = appPreferences.playbackLogoPosition
        val alignment = when (position) {
            LogoPosition.TOP_LEFT -> Alignment.TopStart
            LogoPosition.TOP_RIGHT -> Alignment.TopEnd
            LogoPosition.BOTTOM_LEFT -> Alignment.BottomStart
            LogoPosition.BOTTOM_RIGHT -> Alignment.BottomEnd
        }

        val size = appPreferences.playbackLogoSize
        val logoHeight: Dp = when (size) {
            LogoSize.SMALL -> 20.dp
            LogoSize.MEDIUM -> 28.dp
            LogoSize.LARGE -> 36.dp
        }

        val fontSize = when (size) {
            LogoSize.SMALL -> 13.sp
            LogoSize.MEDIUM -> 16.sp
            LogoSize.LARGE -> 20.sp
        }

        val textShadow = Shadow(
            color = Color.Black.copy(alpha = 0.75f),
            offset = Offset(1f, 2f),
            blurRadius = 4f
        )

        val customUrl = appPreferences.playbackLogoCustomImageUrl
        val isCustomUrlPresent = customUrl.isNotBlank()

        val colorFilter: ColorFilter? = if (!isCustomUrlPresent) {
            when (appPreferences.playbackLogoColor) {
                LogoColor.ORIGINAL -> null
                LogoColor.WHITE -> ColorFilter.tint(Color.White)
                LogoColor.BLACK -> ColorFilter.tint(Color.Black)
            }
        } else {
            null
        }

        val painter = if (isCustomUrlPresent) {
            rememberAsyncImagePainter(model = customUrl)
        } else {
            painterResource(id = R.drawable.app_logo)
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 24.dp, end = 24.dp, top = 16.dp, bottom = 16.dp)
        ) {
            Row(
                modifier = Modifier.align(alignment),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Display text on the left (e.g. "NOW | Her")
                if (!itemName.isNullOrBlank()) {
                    val cleanName = itemName.replace(Regex("""\s*\(\d{4}\)"""), "").trim()
                    val annotatedText = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        ) {
                            append("NOW")
                        }
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.Normal,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        ) {
                            append(" | ")
                        }
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        ) {
                            append(cleanName)
                        }
                    }

                    Text(
                        text = annotatedText,
                        style = TextStyle(
                            fontSize = fontSize,
                            shadow = textShadow
                        )
                    )

                    Spacer(modifier = Modifier.width(12.dp))
                }

                // Logo on the right
                Image(
                    painter = painter,
                    contentDescription = "Jellyfin Logo",
                    modifier = Modifier.height(logoHeight),
                    colorFilter = colorFilter,
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}
