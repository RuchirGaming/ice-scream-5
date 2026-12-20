package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class avt {
    private final avj a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private b c;
    private boolean d;

    interface b {
        void a(long j, long j2);
    }

    avt(avj avjVar) {
        this.a = avjVar;
    }

    final void a(b bVar) {
        this.c = bVar;
    }

    final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.post(new a(this, (byte) 0));
    }

    final void b() {
        if (this.d) {
            this.c = null;
            this.b.removeCallbacksAndMessages(null);
            this.d = false;
        }
    }

    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(avt avtVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jE = avt.this.a.e();
            long jD = avt.this.a.d();
            if (avt.this.c != null) {
                avt.this.c.a(jD, jE);
            }
            avt.this.b.postDelayed(this, 200L);
        }
    }
}
