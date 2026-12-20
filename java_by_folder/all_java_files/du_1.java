package com.tapjoy.internal;

import android.webkit.WebView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class du extends dt {
    public du(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        a(webView);
    }
}
