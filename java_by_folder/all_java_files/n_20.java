package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: compiled from: JsBridgeUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class n {
    public static void a(Uri uri, com.bytedance.sdk.openadsdk.core.w wVar) {
        if (wVar == null || !wVar.a(uri)) {
            return;
        }
        try {
            wVar.b(uri);
        } catch (Exception e) {
            q.d("WebView", "TTAndroidObj handleUri exception: " + e);
        }
    }

    public static String a(WebView webView, int i) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i;
    }
}
