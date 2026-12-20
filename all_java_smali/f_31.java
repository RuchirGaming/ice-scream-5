package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.utils.q;
import com.ironsource.sdk.constants.Events;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: ExpressClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class f extends com.bytedance.sdk.openadsdk.core.widget.webview.c {
    private com.bytedance.sdk.openadsdk.core.e.i a;

    public f(Context context, w wVar, com.bytedance.sdk.openadsdk.core.e.i iVar, com.bytedance.sdk.openadsdk.d.k kVar) {
        super(context, wVar, iVar.P(), kVar);
        this.a = iVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            q.c("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            WebResourceResponse webResourceResponseA = a(webView, str);
            a(jCurrentTimeMillis, System.currentTimeMillis(), str, webResourceResponseA != null ? 1 : 2);
            if (webResourceResponseA != null) {
                return webResourceResponseA;
            }
        } catch (Throwable th) {
            q.c("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.g = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.h = false;
        super.onPageStarted(webView, str, bitmap);
    }

    private WebResourceResponse a(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.e.h hVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a aVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a(str);
        if (aVarA != com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE) {
            for (com.bytedance.sdk.openadsdk.core.e.h hVar2 : this.a.H()) {
                if (!TextUtils.isEmpty(hVar2.a()) && !TextUtils.isEmpty(str)) {
                    String strA = hVar2.a();
                    if (strA.startsWith("https")) {
                        strA = strA.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strA)) {
                        hVar = hVar2;
                        break;
                    }
                }
            }
        }
        if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE || hVar != null) {
            return b(str);
        }
        return com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(str, aVarA);
    }

    private WebResourceResponse b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File fileA = com.bytedance.sdk.openadsdk.j.a.a.a().a(com.bytedance.sdk.openadsdk.j.a.a.a().a(str, 0, 0, null));
            if (fileA == null || !fileA.exists() || fileA.length() <= 0) {
                return null;
            }
            return new WebResourceResponse(com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE.a(), Events.CHARSET_FORMAT, new FileInputStream(fileA));
        } catch (Throwable th) {
            q.c("ExpressClient", "get image WebResourceResponse error", th);
            return null;
        }
    }

    private void a(long j, long j2, String str, int i) {
        if (this.f == null || this.f.a() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a aVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a(str);
        if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.HTML) {
            this.f.a().a(str, j, j2, i);
        } else if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.JS) {
            this.f.a().b(str, j, j2, i);
        }
    }
}
