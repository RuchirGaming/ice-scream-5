package com.inmobi.media;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: RenderViewClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class o extends WebViewClient {
    private static final String b = o.class.getSimpleName();
    private boolean e;
    private List<String> c = new ArrayList();
    private boolean d = false;
    short a = -1;

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    o() {
    }

    final void a() {
        this.c.clear();
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        if (!(webView instanceof n) || Build.VERSION.SDK_INT < 21) {
            return false;
        }
        n nVar = (n) webView;
        String string = webResourceRequest.getUrl().toString();
        if (nVar.i) {
            webView.loadUrl(string);
            return true;
        }
        if (!nVar.j() && !nVar.c && !"about:blank".equals(string)) {
            nVar.d("redirect");
            return true;
        }
        nVar.getPlacementType();
        if (1 != nVar.getPlacementType()) {
            if (gy.a(nVar.getContainerContext(), string, null) != null) {
                nVar.getListener().a_();
            }
            return true;
        }
        if (nVar.c && gy.a(string)) {
            return false;
        }
        if (gy.a(nVar.getContainerContext(), string, null) != null) {
            nVar.getListener().a_();
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!(webView instanceof n)) {
            return false;
        }
        n nVar = (n) webView;
        if (nVar.i) {
            webView.loadUrl(str);
            return true;
        }
        if (!nVar.j() && !nVar.c && !"about:blank".equals(str)) {
            nVar.d("redirect");
            return true;
        }
        nVar.getPlacementType();
        if (1 != nVar.getPlacementType()) {
            if (gy.a(nVar.getContainerContext(), str, null) != null) {
                nVar.getListener().a_();
            }
            return true;
        }
        if (nVar.c && gy.a(str)) {
            return false;
        }
        if (gy.a(nVar.getContainerContext(), str, null) != null) {
            nVar.getListener().a_();
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (webView instanceof n) {
            this.d = false;
            ((n) webView).setAndUpdateViewState("Loading");
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (webView instanceof n) {
            n nVar = (n) webView;
            if (this.c.contains(str) && !this.d) {
                this.d = true;
                nVar.e(nVar.getMraidJsString());
            }
            if ("Loading".equals(nVar.getViewState())) {
                nVar.getListener().e(nVar);
                nVar.e("window.imaiview.broadcastEvent('ready');");
                nVar.e("window.mraidview.broadcastEvent('ready');");
                nVar.setAndUpdateViewState(nVar.getOriginalRenderView() == null ? "Default" : "Expanded");
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        if (str.matches("(.*)phpserver/db(.*)")) {
            Intent intent = new Intent(gc.a.NETWORK_REQUEST_RESPONSE.toString());
            intent.putExtra("url", str);
            gc.a(intent);
        }
        if (webView instanceof n) {
            n nVar = (n) webView;
            String url = nVar.getUrl();
            if (str == null || url == null || !str.contains("/mraid.js") || "about:blank".equals(url) || url.startsWith("file:")) {
                return;
            }
            if (!this.c.contains(url)) {
                this.c.add(url);
            }
            if (this.d) {
                return;
            }
            this.d = true;
            nVar.e(nVar.getMraidJsString());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        StringBuilder sb = new StringBuilder("Loading error. Error code:");
        sb.append(webResourceError.getErrorCode());
        sb.append(" Error msg:");
        sb.append((Object) webResourceError.getDescription());
        sb.append(" Failing url:");
        sb.append(webResourceRequest.getUrl());
    }

    private void a(WebView webView) {
        short s = this.a;
        if (-1 != s) {
            if (s > 0) {
                this.a = (short) (s - 1);
                return;
            }
            if (this.e) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new m(webView));
            this.e = true;
            if (webView instanceof n) {
                n nVar = (n) webView;
                HashMap map = new HashMap();
                map.put("creativeId", nVar.t);
                map.put("impressionId", nVar.getImpressionId());
                nVar.a("NetworkLoadLimitExceeded", map);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (Build.VERSION.SDK_INT < 21) {
            a(webView);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        a(webView);
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT < 26 || !(webView instanceof n)) {
            return false;
        }
        ha.a((byte) 1, b, "WebView crash detected, destroying ad");
        webView.destroy();
        return true;
    }
}
