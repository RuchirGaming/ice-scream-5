package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.InterstitialEventListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afw implements zs {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private final ds c;
    private InterstitialEventListener d;

    public afw(Context context, ei eiVar) {
        this.c = new ds(context, eiVar);
    }

    public final void a(hg hgVar) {
        this.c.a(hgVar);
    }

    public final void a(kc.a aVar) {
        this.c.a(aVar);
    }

    final InterstitialEventListener i() {
        InterstitialEventListener interstitialEventListener;
        synchronized (this.a) {
            interstitialEventListener = this.d;
        }
        return interstitialEventListener;
    }

    final void a(InterstitialEventListener interstitialEventListener) {
        synchronized (this.a) {
            this.d = interstitialEventListener;
        }
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void b() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onInterstitialDismissed();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void c() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        km.a(afw.this.d, "onAdImpressionTracked", new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void d() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        km.a(afw.this.d, "onAdapterImpressionTracked", new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void a(u uVar) {
        this.c.a(uVar);
        final AdRequestError adRequestError = new AdRequestError(uVar.a(), uVar.b());
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onInterstitialFailedToLoad(adRequestError);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void f() {
        this.c.a();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.5
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onInterstitialLoaded();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void h() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.6
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onInterstitialShown();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void a() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.7
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onAdClosed();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void e() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.8
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onAdLeftApplication();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void g() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.afw.9
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (afw.this.a) {
                    if (afw.this.d != null) {
                        afw.this.d.onAdOpened();
                    }
                }
            }
        });
    }
}
