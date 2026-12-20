package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ip implements it {
    private static final long a = TimeUnit.SECONDS.toMillis(1);
    private static final Object b = new Object();
    private static volatile ip c;
    private final iv e;
    private io g;
    private boolean h;
    private final Handler d = new Handler(Looper.getMainLooper());
    private final iu f = new iu();

    static ip a(Context context) {
        if (c == null) {
            synchronized (b) {
                if (c == null) {
                    c = new ip(context);
                }
            }
        }
        return c;
    }

    private ip(Context context) {
        this.e = new iv(context);
    }

    final void a(iw iwVar) {
        synchronized (b) {
            io ioVar = this.g;
            if (ioVar != null) {
                iwVar.a(ioVar);
            } else {
                this.f.a(iwVar);
                if (!this.h) {
                    this.h = true;
                    this.d.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.ip.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ip.this.a();
                        }
                    }, a);
                    this.e.a(this);
                }
            }
        }
    }

    final void b(iw iwVar) {
        synchronized (b) {
            this.f.b(iwVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.it
    public final void a(io ioVar) {
        synchronized (b) {
            this.g = ioVar;
            b();
            this.f.a(ioVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.it
    public final void a() {
        synchronized (b) {
            b();
            this.f.a();
        }
    }

    private void b() {
        this.d.removeCallbacksAndMessages(null);
        this.h = false;
    }
}
