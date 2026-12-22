package com.example.ui.screens.workflow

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
fun WorkflowDirectorHomeScreen(
    diagnostics: StudioDiagnostics,
    onModuleSelected: (StudioModuleItem) -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val buildItems = remember {
        StudioCatalog.workflowModules.filter { it.section == ModuleSection.WORKFLOW_BUILD }
    }
    val operationItems = remember {
        StudioCatalog.workflowModules.filter { it.section == ModuleSection.WORKFLOW_OPERATIONS }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp)
            .testTag("workflow_home_list"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        item(key = "workflow_hero") {
            StudioHeroBanner(
                imageRes = R.drawable.workflow_hero_banner_1797918343596,
                contentDescription = stringResource(R.string.cd_workflow_hero),
                eyebrow = stringResource(R.string.workflow_hero_eyebrow),
                title = stringResource(R.string.workflow_hero_title),
                description = stringResource(R.string.workflow_hero_desc),
                statusLabel = if (diagnostics.aiLogicReady) "PHASE 5 READY" else "PHASE 1 SHELL",
                accentColor = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        item(key = "header_wf_build") {
            SectionHeader(
                title = stringResource(R.string.section_build_design),
                trailingLabel = "4 MODULES",
            )
        }
        items(items = buildItems, key = { it.id }) { item ->
            ModuleCard(
                item = item,
                onClick = { onModuleSelected(item) },
            )
        }

        item(key = "header_wf_ops") {
            SectionHeader(
                title = stringResource(R.string.section_connect_run),
                trailingLabel = "4 MODULES",
            )
        }
        items(items = operationItems, key = { it.id }) { item ->
            ModuleCard(
                item = item,
                onClick = {
                    if (item.id == "workflow_settings") onOpenSettings() else onModuleSelected(item)
                },
            )
        }
    }
}
