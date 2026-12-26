package de.tadris.fitness.ui.settings

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.documentfile.provider.DocumentFile
import de.tadris.fitness.Instance
import de.tadris.fitness.R
import de.tadris.fitness.ui.map.TrackStyles
import de.tadris.fitness.ui.theme.PassadaTheme
import de.tadris.fitness.ui.theme.PhIcons
import de.tadris.fitness.ui.components.StrideTopAppBar as TopAppBar

/** Valor de [UserPreferences.mapStyle] que usa os mapas baixados. */
private const val OFFLINE = "offline"
private const val ONLINE_DEFAULT = "osm.mapnik"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsScaffold(title: String, onBack: () -> Unit, content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title.uppercase()) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(PhIcons.ArrowBack, contentDescription = null) } },
            )
        },
    ) { padding -> LazyColumn(contentPadding = padding, content = content) }
}

/** Ajustes do mapa: estilo, tema e cor do percurso. Os mapas offline têm tela própria. */
@Composable
fun MapSettingsScreen(onBack: () -> Unit, onOfflineMaps: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember { Instance.getInstance(context).userPreferences }
    var mapStyle by remember { mutableStateOf(prefs.mapStyle) }
    var mapTheme by remember { mutableStateOf(prefs.mapTheme) }
    var trackStyleMode by remember { mutableStateOf(prefs.trackStyleMode) }
    var trackStyle by remember { mutableStateOf(prefs.trackStyle) }

    SettingsScaffold(stringResource(R.string.preferencesCategoryMap), onBack) {
        item {
            ListPreferenceItem(
                title = stringResource(R.string.mapStyle),
                entries = stringArrayResource(R.array.pref_map_layers),
                entryValues = stringArrayResource(R.array.pref_map_layers_values),
                selectedValue = mapStyle,
                onValueChange = { mapStyle = it; prefs.mapStyle = it },
            )
        }
        item {
            ListPreferenceItem(
                title = stringResource(R.string.mapTheme),
                entries = stringArrayResource(R.array.pref_map_theme),
                entryValues = stringArrayResource(R.array.pref_map_theme_values),
                selectedValue = mapTheme,
                onValueChange = { mapTheme = it; prefs.mapTheme = it },
            )
        }
        item {
            ListPreferenceItem(
                title = stringResource(R.string.prefTrackStyleUsageTitle),
                entries = stringArrayResource(R.array.pref_track_style_usage),
                entryValues = stringArrayResource(R.array.pref_track_style_usage_values),
                selectedValue = trackStyleMode,
                onValueChange = { trackStyleMode = it; prefs.trackStyleMode = it },
            )
        }
        item {
            val trackStyleValues = stringArrayResource(R.array.pref_track_style_values)
            ListPreferenceItem(
                title = stringResource(R.string.trackStyle),
                entries = stringArrayResource(R.array.pref_track_style),
                entryValues = trackStyleValues,
                selectedValue = trackStyle,
                onValueChange = { trackStyle = it; prefs.trackStyle = it },
                itemSupportingContent = { index ->
                    val strategy = remember(trackStyleValues[index]) { TrackStyles.gradientStrategy(trackStyleValues[index]) }
                    if (strategy != null) GradientSwatch(strategy)
                },
            )
        }
        item {
            ClickableSettingsItem(
                title = stringResource(R.string.offline_maps),
                supporting = stringResource(R.string.offline_maps_link_hint),
                onClick = onOfflineMaps,
            )
        }
    }
}

/**
 * Mapas offline: usar ou não, pasta onde ficam os arquivos e download. Tudo aqui, sem mandar o
 * usuário para outra tela (antes ficava escondido no fim de "Interface do usuário").
 */
@Composable
fun OfflineMapsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val prefs = remember { Instance.getInstance(context).userPreferences }
    val sharedPrefs = remember { prefs.preferences }
    var useOffline by remember { mutableStateOf(prefs.mapStyle == OFFLINE) }
    var folder by remember { mutableStateOf(prefs.offlineMapDirectoryName ?: "") }

    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri: Uri? ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(
                uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
            )
            sharedPrefs.edit().putString("offlineMapDirectoryName", uri.toString()).apply()
            folder = uri.toString()
        }
    }
    val folderName = remember(folder) {
        folder.takeIf { it.isNotEmpty() }?.let { runCatching { DocumentFile.fromTreeUri(context, Uri.parse(it))?.name }.getOrNull() ?: it }
    }

    SettingsScaffold(stringResource(R.string.offline_maps), onBack) {
        item {
            Text(
                stringResource(R.string.offline_maps_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = PassadaTheme.colors.muted,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            )
        }
        item {
            SwitchSettingsItem(
                title = stringResource(R.string.offline_maps_use),
                supporting = stringResource(R.string.offline_maps_use_hint),
                checked = useOffline,
                onCheckedChange = { on ->
                    useOffline = on
                    prefs.mapStyle = if (on) OFFLINE else ONLINE_DEFAULT
                },
            )
        }
        item {
            ClickableSettingsItem(
                title = stringResource(R.string.pref_map_directory),
                supporting = folderName ?: stringResource(R.string.offline_maps_no_folder),
                onClick = { picker.launch(null) },
            )
        }
        item {
            ClickableSettingsItem(
                title = stringResource(R.string.downloadMapsTitle),
                supporting = if (folder.isEmpty()) stringResource(R.string.downloadMapsSpecifyDirectory) else stringResource(R.string.offline_maps_download_hint),
                enabled = folder.isNotEmpty(),
                onClick = {
                    val doc = DocumentFile.fromTreeUri(context, Uri.parse(folder))
                    if (doc != null && doc.canWrite()) {
                        context.startActivity(Intent(context, DownloadMapsActivity::class.java))
                    } else {
                        Toast.makeText(context, R.string.downloadMapsSpecifyDirectory, Toast.LENGTH_LONG).show()
                    }
                },
            )
        }
    }
}
