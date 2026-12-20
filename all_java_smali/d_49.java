package com.bytedance.sdk.openadsdk.core.widget.webview;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.z;
import com.bytedance.sdk.openadsdk.utils.q;
import com.google.android.exoplayer2.C;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: WebViewPool.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class d {
    private static final byte[] c = new byte[0];
    private static int d = 10;
    private static int e = 3;
    private static volatile d g;
    private List<WeakReference<SSWebView>> a;
    private List<WeakReference<SSWebView>> b;
    private final AtomicBoolean f = new AtomicBoolean(false);

    private d() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public static d a() {
        if (g == null) {
            synchronized (d.class) {
                if (g == null) {
                    g = new d();
                }
            }
        }
        return g;
    }

    public void b() {
        if (this.f.getAndSet(true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            d();
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        for (int i = 0; i < e; i++) {
            SSWebView sSWebView = new SSWebView(n.a());
            sSWebView.loadUrl("about:blank");
            this.a.add(new WeakReference<>(sSWebView));
        }
    }

    public WeakReference<SSWebView> c() {
        WeakReference<SSWebView> weakReference;
        WeakReference<SSWebView> weakReference2;
        q.e("webviewpool", "===start getWebView available:" + this.a.size() + " ,inuse:" + this.b.size());
        synchronized (c) {
            try {
                if (this.a.size() > 0 && this.a.get(0) != null) {
                    weakReference = this.a.get(0);
                    if (weakReference.get() != null) {
                        this.a.remove(0);
                        this.b.add(weakReference);
                    } else {
                        this.a.remove(0);
                        weakReference2 = new WeakReference<>(new SSWebView(n.a()));
                        this.b.add(weakReference2);
                    }
                    q.e("webviewpool", "===end getWebView available:" + this.a.size() + " ,inuse:" + this.b.size());
                    weakReference.get().loadUrl("about:blank");
                } else {
                    weakReference2 = new WeakReference<>(new SSWebView(n.a()));
                    this.b.add(weakReference2);
                }
                weakReference = weakReference2;
                q.e("webviewpool", "===end getWebView available:" + this.a.size() + " ,inuse:" + this.b.size());
                weakReference.get().loadUrl("about:blank");
            } catch (Exception unused) {
                WeakReference<SSWebView> weakReference3 = new WeakReference<>(new SSWebView(n.a()));
                this.b.add(weakReference3);
                weakReference = weakReference3;
            }
        }
        return weakReference;
    }

    public void a(ViewGroup viewGroup, WeakReference<SSWebView> weakReference, boolean z) {
        q.e("webviewpool", "===start removeWebView available:" + this.a.size() + " ,inuse:" + this.b.size());
        if (!z || weakReference == null || weakReference.get() == null) {
            return;
        }
        try {
            SSWebView sSWebView = weakReference.get();
            viewGroup.removeView(sSWebView);
            sSWebView.loadUrl("");
            sSWebView.stopLoading();
            sSWebView.setWebChromeClient(null);
            sSWebView.setWebViewClient(null);
            sSWebView.clearCache(true);
            sSWebView.clearHistory();
            sSWebView.getSettings().setJavaScriptEnabled(true);
            sSWebView.getSettings().setCacheMode(2);
            sSWebView.getSettings().setAppCacheEnabled(false);
            sSWebView.getSettings().setSupportZoom(false);
            sSWebView.getSettings().setUseWideViewPort(true);
            sSWebView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.getSettings().setDomStorageEnabled(true);
            sSWebView.getSettings().setBuiltInZoomControls(false);
            sSWebView.getSettings().setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            sSWebView.getSettings().setLoadWithOverviewMode(false);
            sSWebView.getSettings().setUserAgentString("android_client");
            sSWebView.getSettings().setDefaultTextEncodingName(C.UTF8_NAME);
            sSWebView.getSettings().setDefaultFontSize(16);
            z.a(n.a(), sSWebView);
            z.a(sSWebView);
            synchronized (c) {
                try {
                    this.b.remove(weakReference);
                    if (this.a.size() < e) {
                        SSWebView sSWebView2 = new SSWebView(n.a());
                        sSWebView2.loadUrl("about:blank");
                        this.a.add(new WeakReference<>(sSWebView2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
        q.e("webviewpool", "===end removeWebView available:" + this.a.size() + " ,inuse:" + this.b.size());
    }
}
