package com.example.ui.screens.projects

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.MovieCreation
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.EmptyStateCard

@Composable
fun ProjectsScreen(
    modifier: Modifier = Modifier,
) {
    var selectedFilter by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .widthIn(max = 840.dp)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .testTag("projects_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(R.string.nav_projects),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            FilterChip(
                selected = selectedFilter == 0,
                onClick = { selectedFilter = 0 },
                label = { Text(stringResource(R.string.projects_tab_videos)) },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("projects_filter_videos"),
            )
            FilterChip(
                selected = selectedFilter == 1,
                onClick = { selectedFilter = 1 },
                label = { Text(stringResource(R.string.projects_tab_workflows)) },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("projects_filter_workflows"),
            )
        }

        if (selectedFilter == 0) {
            EmptyStateCard(
                icon = Icons.Outlined.MovieCreation,
                title = stringResource(R.string.projects_empty_videos_title),
                description = stringResource(R.string.projects_empty_videos_desc),
                badgeLabel = stringResource(R.string.status_phase_2),
            )
        } else {
            EmptyStateCard(
                icon = Icons.Outlined.AccountTree,
                title = stringResource(R.string.projects_empty_workflows_title),
                description = stringResource(R.string.projects_empty_workflows_desc),
                badgeLabel = stringResource(R.string.status_phase_5),
            )
        }
    }
}
