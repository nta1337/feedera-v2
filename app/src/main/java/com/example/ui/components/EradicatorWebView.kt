package com.example.ui.components

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.os.Build
import android.view.ViewGroup
import android.webkit.ConsoleMessage
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.model.Quote
import com.example.eradicator.EradicatorEngine
import com.example.eradicator.SocialPlatform

class EradicatorJsBridge(
    private val onSearchRequested: () -> Unit,
    private val onInboxRequested: () -> Unit,
    private val onRefreshQuoteRequested: () -> Unit
) {
    @JavascriptInterface
    fun triggerNativeSearch() {
        onSearchRequested()
    }

    @JavascriptInterface
    fun navigateToInbox() {
        onInboxRequested()
    }

    @JavascriptInterface
    fun refreshQuote() {
        onRefreshQuoteRequested()
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun EradicatorWebView(
    platform: SocialPlatform,
    targetUrl: String,
    quote: Quote?,
    isEradicatorActive: Boolean,
    onUrlChanged: (String) -> Unit,
    onLoadingStateChanged: (Boolean) -> Unit,
    onSearchTriggered: () -> Unit,
    onInboxTriggered: () -> Unit,
    onRefreshQuoteTriggered: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var webViewInstance by remember { mutableStateOf<WebView?>(null) }
    var canGoBack by remember { mutableStateOf(false) }

    // Intercept back button to navigate within webview history
    BackHandler(enabled = canGoBack) {
        webViewInstance?.let { webView ->
            if (webView.canGoBack()) {
                webView.goBack()
            }
        }
    }

    // Effect when targetUrl changes from outside (e.g. search query or platform change)
    LaunchedEffect(targetUrl) {
        webViewInstance?.let { webView ->
            if (webView.url != targetUrl) {
                webView.loadUrl(targetUrl)
            }
        }
    }

    // Effect when quote or active state changes -> re-inject script instantly
    LaunchedEffect(quote, isEradicatorActive, platform) {
        webViewInstance?.let { webView ->
            val script = EradicatorEngine.generateInjectionJs(platform, quote, isEradicatorActive)
            webView.evaluateJavascript(script, null)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                WebView(ctx).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )

                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        databaseEnabled = true
                        cacheMode = WebSettings.LOAD_DEFAULT
                        mediaPlaybackRequiresUserGesture = true // Crucial: Stop autoplaying videos/sounds!
                        loadWithOverviewMode = true
                        useWideViewPort = true
                        setSupportZoom(false)
                        builtInZoomControls = false
                        displayZoomControls = false
                        mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                        userAgentString = "Mozilla/5.0 (Linux; Android 13; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36 FeedEradicator/1.0"
                    }

                    addJavascriptInterface(
                        EradicatorJsBridge(
                            onSearchRequested = onSearchTriggered,
                            onInboxRequested = onInboxTriggered,
                            onRefreshQuoteRequested = onRefreshQuoteTriggered
                        ),
                        "AndroidInterface"
                    )

                    webViewClient = object : WebViewClient() {
                        override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                            super.onPageStarted(view, url, favicon)
                            onLoadingStateChanged(true)
                            url?.let { onUrlChanged(it) }
                            canGoBack = view?.canGoBack() == true

                            // Inject early CSS blocker
                            val earlyScript = EradicatorEngine.generateInjectionJs(platform, quote, isEradicatorActive)
                            view?.evaluateJavascript(earlyScript, null)
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                            onLoadingStateChanged(false)
                            url?.let { onUrlChanged(it) }
                            canGoBack = view?.canGoBack() == true

                            // Full injection
                            val script = EradicatorEngine.generateInjectionJs(platform, quote, isEradicatorActive)
                            view?.evaluateJavascript(script, null)
                        }

                        override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
                            super.doUpdateVisitedHistory(view, url, isReload)
                            canGoBack = view?.canGoBack() == true
                            val script = EradicatorEngine.generateInjectionJs(platform, quote, isEradicatorActive)
                            view?.evaluateJavascript(script, null)
                        }

                        override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                            return false // Open internally
                        }
                    }

                    webChromeClient = object : WebChromeClient() {
                        override fun onProgressChanged(view: WebView?, newProgress: Int) {
                            super.onProgressChanged(view, newProgress)
                            if (newProgress >= 70) {
                                val script = EradicatorEngine.generateInjectionJs(platform, quote, isEradicatorActive)
                                view?.evaluateJavascript(script, null)
                            }
                        }

                        override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                            return true
                        }
                    }

                    loadUrl(targetUrl)
                    webViewInstance = this
                }
            },
            update = { webView ->
                webViewInstance = webView
            }
        )
    }

    DisposableEffect(Unit) {
        onDispose {
            webViewInstance?.stopLoading()
            webViewInstance?.destroy()
            webViewInstance = null
        }
    }
}
