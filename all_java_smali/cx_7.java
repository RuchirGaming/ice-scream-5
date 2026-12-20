package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class cx {
    private final cw a;
    private final b b;
    private final Handler c = new Handler(Looper.getMainLooper());
    private boolean d;

    public interface b {
        void a();
    }

    static /* synthetic */ boolean c(cx cxVar) {
        cxVar.d = true;
        return true;
    }

    cx(cw cwVar, b bVar) {
        this.a = cwVar;
        this.b = bVar;
    }

    final void a() {
        this.c.post(new a(this, (byte) 0));
    }

    final void b() {
        this.c.removeCallbacksAndMessages(null);
    }

    private final class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(cx cxVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (cx.this.d) {
                return;
            }
            if (cx.this.a.a()) {
                cx.c(cx.this);
                cx.this.b.a();
            } else {
                cx.this.c.postDelayed(cx.this.new a(), 300L);
            }
        }
    }
}
