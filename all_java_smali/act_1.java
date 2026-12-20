package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.instream.InstreamAdListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class act implements com.yandex.mobile.ads.instream.d {
    private final Handler a = new Handler(Looper.getMainLooper());
    private InstreamAdListener b;

    public final void a(InstreamAdListener instreamAdListener) {
        this.b = instreamAdListener;
    }

    @Override // com.yandex.mobile.ads.instream.d
    public final void a() {
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.act.1
            @Override // java.lang.Runnable
            public final void run() {
                if (act.this.b != null) {
                    act.this.b.onInstreamAdPrepared();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.d
    public final void b() {
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.act.2
            @Override // java.lang.Runnable
            public final void run() {
                if (act.this.b != null) {
                    act.this.b.onInstreamAdCompleted();
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.instream.d
    public final void a(final String str) {
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.act.3
            @Override // java.lang.Runnable
            public final void run() {
                if (act.this.b != null) {
                    act.this.b.onError(str);
                }
            }
        });
    }
}
