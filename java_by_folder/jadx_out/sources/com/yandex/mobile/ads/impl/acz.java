package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdLoadListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class acz implements acy.a {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private InstreamAdLoadListener c;

    acz() {
    }

    @Override // com.yandex.mobile.ads.impl.acy.a
    public final void a(final InstreamAd instreamAd) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acz.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (acz.this.a) {
                    if (acz.this.c != null) {
                        acz.this.c.onInstreamAdLoaded(instreamAd);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.acy.a
    public final void a(final String str) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.acz.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (acz.this.a) {
                    if (acz.this.c != null) {
                        acz.this.c.onInstreamAdFailedToLoad(str);
                    }
                }
            }
        });
    }

    final void a(InstreamAdLoadListener instreamAdLoadListener) {
        synchronized (this.a) {
            this.c = instreamAdLoadListener;
        }
    }
}
