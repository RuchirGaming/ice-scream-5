package com.inmobi.media;

import android.webkit.WebView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NetworkBlocker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class m implements Runnable {
    private WeakReference<WebView> a;

    m(WebView webView) {
        this.a = new WeakReference<>(webView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView = this.a.get();
        if (webView != null) {
            webView.getSettings().setBlockNetworkLoads(true);
        }
    }
}
