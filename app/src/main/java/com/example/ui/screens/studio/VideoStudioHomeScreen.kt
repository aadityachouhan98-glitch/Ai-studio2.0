package com.example.ui.screens.studio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.ModuleSection
import com.example.core.StudioCatalog
import com.example.core.StudioDiagnostics
import com.example.core.StudioModuleItem
import com.example.ui.components.ModuleCard
import com.example.ui.components.SectionHeader
import com.example.ui.components.StudioHeroBanner

@Composable
fun VideoStudioHomeScreen(
    diagnostics: StudioDiagnostics,
    onModuleSelected: (StudioModuleItem) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val createItems = remember {
        StudioCatalog.videoStudioModules.filter { it.section == ModuleSection.STUDIO_CREATE }
    }
    val editItems = remember {
        StudioCatalog.videoStudioModules.filter { it.section == ModuleSection.STUDIO_EDIT }
    }
    val libraryItems = remember {
        StudioCatalog.videoStudioModules.filter { it.section == ModuleSection.STUDIO_LIBRARY }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp)
            .testTag("studio_home_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item(key = "studio_hero") {
            StudioHeroBanner(
                imageRes = R.drawable.studio_hero_banner_1797918323476,
                contentDescription = stringResource(R.string.cd_studio_hero),
                eyebrow = stringResource(R.string.studio_hero_eyebrow),
                title = stringResource(R.string.studio_hero_title),
                description = stringResource(R.string.studio_hero_desc),
                statusLabel = if (diagnostics.aiLogicReady) "AI READY" else "PHASE 1 SHELL",
                accentColor = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        item(key = "header_create") {
            SectionHeader(
                title = stringResource(R.string.section_create_plan),
                trailingLabel = "5 MODULES",
            )
        }
        items(items = createItems, key = { it.id }) { item ->
            ModuleCard(
                item = item,
                onClick = { onModuleSelected(item) },
            )
        }

        item(key = "header_edit") {
            SectionHeader(
                title = stringResource(R.string.section_edit_audio),
                trailingLabel = "4 MODULES",
            )
        }
        items(items = editItems, key = { it.id }) { item ->
            ModuleCard(
                item = item,
                onClick = { onModuleSelected(item) },
            )
        }

        item(key = "header_library") {
            SectionHeader(
                title = stringResource(R.string.section_library_output),
                trailingLabel = "3 MODULES",
            )
        }
        items(items = libraryItems, key = { it.id }) { item ->
            ModuleCard(
                item = item,
                onClick = {
                    if (item.id == "studio_settings") onOpenSettings() else onModuleSelected(item)
                },
            )
        }
    }
}
