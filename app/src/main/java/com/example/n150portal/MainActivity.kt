package com.example.n150portal

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = "N150 Portal"
        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.loadsImagesAutomatically = true
        web.settings.cacheMode = WebSettings.LOAD_NO_CACHE
        web.clearCache(true)
        var retried = false
        web.webViewClient = object : WebViewClient() {
            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                if (request.isForMainFrame &&
                    error.errorCode == WebViewClient.ERROR_CACHE_MISS &&
                    !retried
                ) {
                    retried = true
                    view.settings.cacheMode = WebSettings.LOAD_NO_CACHE
                    view.loadUrl(URL)
                }
            }
        }
        web.loadUrl(URL)
        setContentView(web)
    }

    companion object {
        private const val URL = "https://umbrel-1.tailc642c9.ts.net:4433/"
    }
}
