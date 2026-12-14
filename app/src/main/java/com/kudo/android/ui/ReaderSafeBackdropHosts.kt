package com.kudo.android.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import com.kudo.android.ui.components.QuickScrollToTopHost
import com.kudo.android.ui.topic.ArticleFootnoteHost

/** Keep the same content tree mounted, but don't record a visible WebView into the root backdrops. */
@Composable
internal fun ReaderSafeBackdropHosts(nav: NavHostController, content: @Composable () -> Unit) {
    // visibleEntries includes a popped reader until its exit animation completes.
    val visible by nav.visibleEntries.collectAsState()
    val sampleBackdrop = visible.none { it.destination.route == IN_APP_WEB_ROUTE }
    ArticleFootnoteHost(sampleBackdrop = sampleBackdrop) {
        QuickScrollToTopHost(sampleBackdrop = sampleBackdrop, content = content)
    }
}
