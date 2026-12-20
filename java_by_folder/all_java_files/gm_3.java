package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: WebViewNetworkTask.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gm {
    private static final String d = gm.class.getSimpleName();
    public gh a;
    public WebViewClient b;
    public a c;

    public gm(gh ghVar, WebViewClient webViewClient) {
        this.b = webViewClient;
        this.a = ghVar;
    }

    /* JADX INFO: compiled from: WebViewNetworkTask.java */
    public class a extends WebView {
        public boolean a;

        public a(Context context) {
            super(context);
        }

        @Override // android.webkit.WebView
        public final void destroy() {
            this.a = true;
            super.destroy();
        }
    }
}
