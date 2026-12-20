package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class gw extends gh {
    private String a;

    gw(gi giVar) {
        super(giVar);
    }

    final void a(String str) {
        this.a = str;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (Build.VERSION.SDK_INT < 21 && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.a) && a(Uri.parse(str.toLowerCase(Locale.US)))) {
            return b(this.a);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        if (!TextUtils.isEmpty(this.a) && (url = webResourceRequest.getUrl()) != null && a(url)) {
            return b(this.a);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    private static boolean a(Uri uri) {
        return "mraid.js".equals(uri.getLastPathSegment());
    }

    private static WebResourceResponse b(String str) {
        return new WebResourceResponse("text/javascript", C.UTF8_NAME, new ByteArrayInputStream(str.getBytes()));
    }
}
