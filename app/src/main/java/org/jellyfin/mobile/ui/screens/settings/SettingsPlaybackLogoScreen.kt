package org.jellyfin.mobile.ui.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.RadioButton
import androidx.compose.material.Scaffold
import androidx.compose.material.Switch
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.jellyfin.mobile.R
import org.jellyfin.mobile.app.AppPreferences
import org.jellyfin.mobile.preferences.constant.LogoColor
import org.jellyfin.mobile.preferences.constant.LogoPosition
import org.jellyfin.mobile.preferences.constant.LogoSize
import org.koin.compose.koinInject

@Composable
fun SettingsPlaybackLogoScreen(onBack: () -> Unit = {}) {
    val appPreferences: AppPreferences = koinInject()

    var enabled by remember { mutableStateOf(appPreferences.playbackLogoEnabled) }
    var position by remember { mutableStateOf(appPreferences.playbackLogoPosition) }
    var size by remember { mutableStateOf(appPreferences.playbackLogoSize) }
    var color by remember { mutableStateOf(appPreferences.playbackLogoColor) }
    var showAlways by remember { mutableStateOf(appPreferences.playbackLogoShowAlways) }
    var customUrl by remember { mutableStateOf(appPreferences.playbackLogoCustomImageUrl) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.pref_playback_logo)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.logo_enabled), modifier = Modifier.weight(1f))
                Switch(
                    checked = enabled,
                    onCheckedChange = {
                        enabled = it
                        appPreferences.playbackLogoEnabled = it
                    }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.logo_show_always))
                    Text(
                        stringResource(R.string.logo_show_always_desc),
                        style = MaterialTheme.typography.caption
                    )
                }
                Switch(
                    checked = showAlways,
                    onCheckedChange = {
                        showAlways = it
                        appPreferences.playbackLogoShowAlways = it
                    }
                )
            }
            Spacer(modifier = Modifier.height(16.dp))

            ListSection(title = stringResource(R.string.logo_position)) {
                LogoPosition.entries.forEach { opt ->
                    ListButton(
                        text = stringResource(opt.nameRes),
                        selected = position == opt,
                        onClick = {
                            position = opt
                            appPreferences.playbackLogoPosition = opt
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            ListSection(title = stringResource(R.string.logo_size)) {
                LogoSize.entries.forEach { opt ->
                    ListButton(
                        text = stringResource(opt.nameRes),
                        selected = size == opt,
                        onClick = {
                            size = opt
                            appPreferences.playbackLogoSize = opt
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            ListSection(title = stringResource(R.string.logo_color)) {
                LogoColor.entries.forEach { opt ->
                    ListButton(
                        text = stringResource(opt.nameRes),
                        selected = color == opt,
                        onClick = {
                            color = opt
                            appPreferences.playbackLogoColor = opt
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = customUrl,
                onValueChange = {
                    customUrl = it
                    appPreferences.playbackLogoCustomImageUrl = it
                },
                label = { Text(stringResource(R.string.logo_custom_image_url)) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ListSection(title: String, content: @Composable () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.subtitle2, color = MaterialTheme.colors.primary)
        Spacer(modifier = Modifier.height(8.dp))
        content()
    }
}

@Composable
fun ListButton(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text(text)
    }
}
