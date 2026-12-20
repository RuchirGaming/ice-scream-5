package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aev {
    private final Handler a = new Handler(Looper.getMainLooper());
    private final com.yandex.mobile.ads.instream.h b;
    private aeu c;
    private boolean d;

    public aev(com.yandex.mobile.ads.instream.h hVar) {
        this.b = hVar;
    }

    public final void a(aeu aeuVar) {
        this.c = aeuVar;
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.post(new a(this, (byte) 0));
    }

    public final void b() {
        if (this.d) {
            this.a.removeCallbacksAndMessages(null);
            this.d = false;
        }
    }

    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(aev aevVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jB = aev.this.b.b();
            if (aev.this.c != null) {
                aev.this.c.a(jB);
            }
            aev.this.a.postDelayed(this, 200L);
        }
    }
}
