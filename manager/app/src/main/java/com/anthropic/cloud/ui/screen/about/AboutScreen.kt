package com.anthropic.cloud.ui.screen.about

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.dropUnlessResumed
import com.anthropic.cloud.BuildConfig
import com.anthropic.cloud.R
import com.anthropic.cloud.ui.LocalUiMode
import com.anthropic.cloud.ui.UiMode
import com.anthropic.cloud.ui.navigation3.LocalNavigator
import com.anthropic.cloud.ui.util.AppInfo

@Composable
fun AboutScreen() {
    val navigator = LocalNavigator.current
    val uriHandler = LocalUriHandler.current
    val htmlString = stringResource(
        id = R.string.about_source_code,
        "<b><a href=\"https://github.com/KOWX712/KernelSU\">GitHub</a></b>",
        "<b><a href=\"https://t.me/kowsu_build\">Telegram</a></b>"
    )
    val state = AboutUiState(
        title = stringResource(R.string.about),
        appName = AppInfo.appName(),
        appIconRes = AppInfo.appIconRes(),
        versionName = BuildConfig.VERSION_NAME,
        links = extractLinks(htmlString),
    )
    val actions = AboutScreenActions(
        onBack = dropUnlessResumed { navigator.pop() },
        onOpenLink = uriHandler::openUri,
    )

    when (LocalUiMode.current) {
        UiMode.Miuix -> AboutScreenMiuix(state, actions)
        UiMode.Material -> AboutScreenMaterial(state, actions)
    }
}
