package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abt {
    private final abs a;
    private boolean e;
    private final afy c = new afy();
    private final Handler b = new Handler(Looper.getMainLooper());
    private final abr d = new abr();

    public abt(abs absVar) {
        this.a = absVar;
    }

    public final void a(int i, String str) {
        this.e = true;
        this.b.removeCallbacks(this.d);
        this.b.post(new abu(i, str, this.a));
    }

    public final void a() {
        if (this.e) {
            return;
        }
        this.c.a(new Runnable() { // from class: com.yandex.mobile.ads.impl.abt.1
            @Override // java.lang.Runnable
            public final void run() {
                abt.this.b.postDelayed(abt.this.d, 10000L);
            }
        });
    }

    public final void a(gj gjVar) {
        this.d.a(gjVar);
    }

    public final void b() {
        this.b.removeCallbacksAndMessages(null);
        this.d.a(null);
    }
}
