package com.yandex.mobile.ads.rewarded;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.AdRequestError;
import com.yandex.mobile.ads.impl.ds;
import com.yandex.mobile.ads.impl.ei;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;
import com.yandex.mobile.ads.impl.km;
import com.yandex.mobile.ads.impl.u;
import com.yandex.mobile.ads.impl.zs;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a implements zs {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private RewardedAdEventListener c;
    private final ds d;

    public a(Context context, ei eiVar) {
        this.d = new ds(context, eiVar);
    }

    public final void a(hg hgVar) {
        this.d.a(hgVar);
    }

    public final void a(kc.a aVar) {
        this.d.a(aVar);
    }

    final void a(RewardedAdEventListener rewardedAdEventListener) {
        synchronized (this.a) {
            this.c = rewardedAdEventListener;
        }
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void b() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdDismissed();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void a(u uVar) {
        this.d.a(uVar);
        final AdRequestError adRequestError = new AdRequestError(uVar.a(), uVar.b());
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdFailedToLoad(adRequestError);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void f() {
        this.d.a();
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdLoaded();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void h() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.5
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdShown();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void a() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.6
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdClosed();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void c() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.7
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        km.a(a.this.c, "onAdImpressionTracked", new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void d() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.8
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        km.a(a.this.c, "onAdapterImpressionTracked", new Object[0]);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void e() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.9
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdLeftApplication();
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.zs
    public final void g() {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.10
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onAdOpened();
                    }
                }
            }
        });
    }

    public final void a(final Reward reward) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.rewarded.a.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onRewarded(reward);
                    }
                }
            }
        });
    }
}
