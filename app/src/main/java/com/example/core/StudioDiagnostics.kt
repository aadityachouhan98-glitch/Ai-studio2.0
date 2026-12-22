package com.example.core

import android.content.Context
import android.os.Build
import com.example.BuildConfig
import com.google.firebase.FirebaseApp

data class StudioDiagnostics(
    val packageName: String,
    val appVersion: String,
    val buildType: String,
    val androidSdk: String,
    val firebaseInitialized: Boolean,
    val firebaseProjectId: String,
    val appCheckState: AppCheckState,
    val firestoreConfigPresent: Boolean,
    val aiLogicReady: Boolean,
    val videoEngineStatus: String,
)

data class ProviderReadiness(
    val name: String,
    val role: String,
    val statusLabel: String,
    val isReady: Boolean,
    val details: String,
)

object DiagnosticsReader {
    fun read(context: Context): StudioDiagnostics {
        val firebaseApp = runCatching {
            FirebaseApp.getApps(context).firstOrNull()
        }.getOrNull()

        val projectId = firebaseApp?.options?.projectId?.takeIf { it.isNotBlank() } ?: "Not configured"
        val dbResId = context.resources.getIdentifier("firestore_database_id", "string", context.packageName)
        val hasFirestoreDb = dbResId != 0 && runCatching {
            context.getString(dbResId).isNotBlank()
        }.getOrDefault(false)

        val appCheck = currentAppCheckState
        val aiReady = firebaseApp != null &&
            appCheck != AppCheckState.UNINITIALIZED &&
            appCheck != AppCheckState.ERROR &&
            appCheck != AppCheckState.RELEASE_MISSING_KEY

        return StudioDiagnostics(
            packageName = BuildConfig.APPLICATION_ID,
            appVersion = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})",
            buildType = if (BuildConfig.DEBUG) "Debug" else "Release",
            androidSdk = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
            firebaseInitialized = firebaseApp != null,
            firebaseProjectId = projectId,
            appCheckState = appCheck,
            firestoreConfigPresent = hasFirestoreDb,
            aiLogicReady = aiReady,
            videoEngineStatus = "Not yet integrated (Phase 3: Media3 Transformer)",
        )
    }

    fun providerMatrix(diagnostics: StudioDiagnostics): List<ProviderReadiness> = listOf(
        ProviderReadiness(
            name = "Gemini (Firebase AI Logic)",
            role = "Script, Storyboard, Director & Workflow AI",
            statusLabel = if (diagnostics.aiLogicReady) "Provisioned" else "Needs Setup",
            isReady = diagnostics.aiLogicReady,
            details = if (diagnostics.aiLogicReady) {
                "Firebase project ${diagnostics.firebaseProjectId} & App Check wired. Director prompts arrive in Phase 2."
            } else {
                "App Check or Firebase initialization unavailable on this build."
            },
        ),
        ProviderReadiness(
            name = "Firestore & Google Sign-In",
            role = "Account Auth & Cloud Project Sync",
            statusLabel = if (diagnostics.firestoreConfigPresent) "Provisioned" else "Not Provisioned",
            isReady = diagnostics.firestoreConfigPresent,
            details = "Database ID resource verified. Credential Manager auth & rules deploy in Phase 6.",
        ),
        ProviderReadiness(
            name = "Media3 Transformer Engine",
            role = "Timeline Composition & MP4 Export",
            statusLabel = "Planned (Phase 3)",
            isReady = false,
            details = "Real hardware-backed Android video editing and MP4 export without fake render dialogs.",
        ),
        ProviderReadiness(
            name = "External AI Media Providers",
            role = "Image, Video & TTS APIs",
            statusLabel = "Not Connected",
            isReady = false,
            details = "Modular provider adapters and credential management arrive in Phase 4.",
        ),
    )
}
