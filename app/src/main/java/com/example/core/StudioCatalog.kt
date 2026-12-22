package com.example.core

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.AutoFixHigh
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.ClosedCaption
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Hub
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.MovieCreation
import androidx.compose.material.icons.outlined.PermMedia
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.outlined.VideoFile
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

enum class ModuleSection {
    STUDIO_CREATE,
    STUDIO_EDIT,
    STUDIO_LIBRARY,
    WORKFLOW_BUILD,
    WORKFLOW_OPERATIONS,
}

enum class ModuleStatus(
    @StringRes val badgeRes: Int,
    val isActiveNow: Boolean,
) {
    ACTIVE(R.string.status_active, isActiveNow = true),
    PHASE_2(R.string.status_phase_2, isActiveNow = false),
    PHASE_3(R.string.status_phase_3, isActiveNow = false),
    PHASE_4(R.string.status_phase_4, isActiveNow = false),
    PHASE_5(R.string.status_phase_5, isActiveNow = false),
    PHASE_6(R.string.status_phase_6, isActiveNow = false),
}

data class StudioModuleItem(
    val id: String,
    val section: ModuleSection,
    @StringRes val titleRes: Int,
    @StringRes val descRes: Int,
    val icon: ImageVector,
    val status: ModuleStatus,
    val accentIsCoral: Boolean = false,
    val targetPhaseSummary: String,
    val architectureNote: String,
)

object StudioCatalog {
    val videoStudioModules: List<StudioModuleItem> = listOf(
        // Create & Direct
        StudioModuleItem(
            id = "create_new_video",
            section = ModuleSection.STUDIO_CREATE,
            titleRes = R.string.mod_new_video,
            descRes = R.string.mod_new_video_desc,
            icon = Icons.Rounded.AddCircleOutline,
            status = ModuleStatus.PHASE_2,
            accentIsCoral = true,
            targetPhaseSummary = "Phase 2 — Wizard & Project Setup",
            architectureNote = "Multi-step Compose wizard supporting YouTube, Shorts, Reels, TikTok, aspect ratios, target audience, language, and custom prompts saved via Room/project repository.",
        ),
        StudioModuleItem(
            id = "ai_video_generator",
            section = ModuleSection.STUDIO_CREATE,
            titleRes = R.string.mod_ai_generator,
            descRes = R.string.mod_ai_generator_desc,
            icon = Icons.Outlined.AutoAwesome,
            status = ModuleStatus.PHASE_2,
            accentIsCoral = true,
            targetPhaseSummary = "Phase 2 — Gemini AI Director",
            architectureNote = "Uses Firebase AI Logic (gemini-4-hydrogen with gemini-3.5-flash-lite fallback) to emit structured JSON scene plans, narration, overlays, and camera instructions.",
        ),
        StudioModuleItem(
            id = "script_writer",
            section = ModuleSection.STUDIO_CREATE,
            titleRes = R.string.mod_script_writer,
            descRes = R.string.mod_script_writer_desc,
            icon = Icons.Rounded.EditNote,
            status = ModuleStatus.PHASE_2,
            accentIsCoral = true,
            targetPhaseSummary = "Phase 2 — Editable Script & Storyboard",
            architectureNote = "Allows editing scene narration, durations, transitions, and visual prompts before sending the project to either Manual or AI Auto Editing.",
        ),
        StudioModuleItem(
            id = "my_projects",
            section = ModuleSection.STUDIO_CREATE,
            titleRes = R.string.mod_my_projects,
            descRes = R.string.mod_my_projects_desc,
            icon = Icons.Outlined.FolderOpen,
            status = ModuleStatus.PHASE_2,
            targetPhaseSummary = "Phase 2 (Local) & Phase 6 (Cloud Sync)",
            architectureNote = "Room persistence for immediate local autosave, rename, duplicate, and delete, expanding to user-scoped Firestore sync with Google Sign-In.",
        ),
        StudioModuleItem(
            id = "recent_projects",
            section = ModuleSection.STUDIO_CREATE,
            titleRes = R.string.mod_recent_projects,
            descRes = R.string.mod_recent_projects_desc,
            icon = Icons.Outlined.Schedule,
            status = ModuleStatus.PHASE_2,
            targetPhaseSummary = "Phase 2 — Project Recovery",
            architectureNote = "Tracks last modified timestamp and project state so interrupted scripts and editing plans resume cleanly.",
        ),

        // Editing & Audio
        StudioModuleItem(
            id = "manual_editor",
            section = ModuleSection.STUDIO_EDIT,
            titleRes = R.string.mod_manual_editor,
            descRes = R.string.mod_manual_editor_desc,
            icon = Icons.Outlined.MovieCreation,
            status = ModuleStatus.PHASE_3,
            accentIsCoral = true,
            targetPhaseSummary = "Phase 3 — Real Media3 Editor",
            architectureNote = "Backed by Android Media3 Transformer & ExoPlayer preview for importing media via Android Photo Picker, trimming, reordering, audio mixing, overlays, and real MP4 export.",
        ),
        StudioModuleItem(
            id = "ai_auto_editor",
            section = ModuleSection.STUDIO_EDIT,
            titleRes = R.string.mod_ai_auto_editor,
            descRes = R.string.mod_ai_auto_editor_desc,
            icon = Icons.Outlined.AutoFixHigh,
            status = ModuleStatus.PHASE_4,
            accentIsCoral = true,
            targetPhaseSummary = "Phase 4 — AI Auto Timeline",
            architectureNote = "Maps available user assets to narration beats, computes pacing and audio levels, and presents a reviewable Media3 timeline prior to rendering.",
        ),
        StudioModuleItem(
            id = "voice_studio",
            section = ModuleSection.STUDIO_EDIT,
            titleRes = R.string.mod_voice_studio,
            descRes = R.string.mod_voice_studio_desc,
            icon = Icons.Outlined.Mic,
            status = ModuleStatus.PHASE_3,
            targetPhaseSummary = "Phase 3 (Import/TTS) & Phase 4 (AI Voice)",
            architectureNote = "Integrates Android TextToSpeech, real audio file import, and modular provider adapters for cloud TTS voices with honest availability badges.",
        ),
        StudioModuleItem(
            id = "subtitle_generator",
            section = ModuleSection.STUDIO_EDIT,
            titleRes = R.string.mod_subtitles,
            descRes = R.string.mod_subtitles_desc,
            icon = Icons.Outlined.ClosedCaption,
            status = ModuleStatus.PHASE_3,
            targetPhaseSummary = "Phase 3 — Timed Captions & Overlays",
            architectureNote = "Generates editable SRT/timed cue entries aligned to scene durations and burns/overlays captions inside Media3 compositions.",
        ),

        // Library & Output
        StudioModuleItem(
            id = "media_library",
            section = ModuleSection.STUDIO_LIBRARY,
            titleRes = R.string.mod_media_library,
            descRes = R.string.mod_media_library_desc,
            icon = Icons.Outlined.PermMedia,
            status = ModuleStatus.PHASE_3,
            targetPhaseSummary = "Phase 3 — Zero-Permission Media Picker",
            architectureNote = "Uses Android Photo Picker (PickVisualMedia) and Storage Access Framework for audio/media references with persistent URI grants.",
        ),
        StudioModuleItem(
            id = "exported_videos",
            section = ModuleSection.STUDIO_LIBRARY,
            titleRes = R.string.mod_exports,
            descRes = R.string.mod_exports_desc,
            icon = Icons.Outlined.VideoFile,
            status = ModuleStatus.PHASE_3,
            targetPhaseSummary = "Phase 3 — Playable MP4 Output",
            architectureNote = "Lists only verified MP4 files saved to MediaStore/app Movies with real export progress, error recovery, and external share/play intents.",
        ),
        StudioModuleItem(
            id = "studio_settings",
            section = ModuleSection.STUDIO_LIBRARY,
            titleRes = R.string.mod_studio_settings,
            descRes = R.string.mod_studio_settings_desc,
            icon = Icons.Outlined.Settings,
            status = ModuleStatus.ACTIVE,
            targetPhaseSummary = "Phase 1 — Active Now",
            architectureNote = "Live theme switching, Firebase/App Check diagnostics, SDK version info, and transparent provider readiness matrix.",
        ),
    )

    val workflowModules: List<StudioModuleItem> = listOf(
        // Build & Design
        StudioModuleItem(
            id = "create_new_workflow",
            section = ModuleSection.WORKFLOW_BUILD,
            titleRes = R.string.mod_new_workflow,
            descRes = R.string.mod_new_workflow_desc,
            icon = Icons.Outlined.AccountTree,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — NL Builder & Flowchart Editor",
            architectureNote = "Converts plain-language goals via Gemini into structured workflow nodes with inputs, outputs, dependencies, and editable flowchart connections.",
        ),
        StudioModuleItem(
            id = "my_workflows",
            section = ModuleSection.WORKFLOW_BUILD,
            titleRes = R.string.mod_my_workflows,
            descRes = R.string.mod_my_workflows_desc,
            icon = Icons.Outlined.Layers,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — Workflow Persistence",
            architectureNote = "Save, duplicate, import, and export JSON workflow definitions with Draft/Ready/Running/Completed/Failed/Cancelled states.",
        ),
        StudioModuleItem(
            id = "workflow_templates",
            section = ModuleSection.WORKFLOW_BUILD,
            titleRes = R.string.mod_workflow_templates,
            descRes = R.string.mod_workflow_templates_desc,
            icon = Icons.Outlined.Build,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — Blueprint Library",
            architectureNote = "Provides verified starter pipelines separating real Gemini/Media3 automated steps from user-assisted manual web tool instructions.",
        ),
        StudioModuleItem(
            id = "workflow_assistant",
            section = ModuleSection.WORKFLOW_BUILD,
            titleRes = R.string.mod_workflow_assistant,
            descRes = R.string.mod_workflow_assistant_desc,
            icon = Icons.Outlined.SmartToy,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — AI Workflow Instructor",
            architectureNote = "Multi-turn Gemini instructor that explains nodes, flags missing connections, recommends alternatives, and diagnoses execution failures.",
        ),

        // Connect & Monitor
        StudioModuleItem(
            id = "connected_services",
            section = ModuleSection.WORKFLOW_OPERATIONS,
            titleRes = R.string.mod_connected_services,
            descRes = R.string.mod_connected_services_desc,
            icon = Icons.Outlined.Hub,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — Real Connector Registry",
            architectureNote = "Strict adapter layer showing real verified connection status, input/output schemas, auth requirements, and manual fallback steps for websites without APIs.",
        ),
        StudioModuleItem(
            id = "execution_history",
            section = ModuleSection.WORKFLOW_OPERATIONS,
            titleRes = R.string.mod_execution_history,
            descRes = R.string.mod_execution_history_desc,
            icon = Icons.Outlined.History,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — Execution Engine Logs",
            architectureNote = "Coroutines-based DAG runner passing typed outputs between nodes, recording step timings, logs, cancellation, and real output references.",
        ),
        StudioModuleItem(
            id = "failed_workflows",
            section = ModuleSection.WORKFLOW_OPERATIONS,
            titleRes = R.string.mod_failed_workflows,
            descRes = R.string.mod_failed_workflows_desc,
            icon = Icons.Outlined.ErrorOutline,
            status = ModuleStatus.PHASE_5,
            targetPhaseSummary = "Phase 5 — Failure Recovery & Retry",
            architectureNote = "Filters failed workflow runs, explains root causes cleanly, and supports retrying eligible failed steps without losing prior node outputs.",
        ),
        StudioModuleItem(
            id = "workflow_settings",
            section = ModuleSection.WORKFLOW_OPERATIONS,
            titleRes = R.string.mod_workflow_settings,
            descRes = R.string.mod_workflow_settings_desc,
            icon = Icons.Outlined.Settings,
            status = ModuleStatus.ACTIVE,
            targetPhaseSummary = "Phase 1 — Active Now",
            architectureNote = "Inspect runtime diagnostics, provider status, theme configuration, and build readiness.",
        ),
    )
}
