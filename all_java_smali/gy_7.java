package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.yandex.mobile.ads.impl.aax.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gy<T extends View & aax.a> {
    private final T a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final gx c;
    private final gz d;
    private Runnable e;

    public gy(T t, gx gxVar, gz gzVar) {
        this.a = t;
        this.c = gxVar;
        this.d = gzVar;
    }

    public final void a() {
        if (this.e == null) {
            a aVar = new a(this.a, this.d, this.b, this.c);
            this.e = aVar;
            this.b.post(aVar);
        }
    }

    public final void b() {
        this.b.removeCallbacksAndMessages(null);
        this.e = null;
    }

    static class a<T extends View & aax.a> implements Runnable {
        private final WeakReference<gz> a;
        private final WeakReference<T> b;
        private final Handler c;
        private final gx d;

        a(T t, gz gzVar, Handler handler, gx gxVar) {
            this.b = new WeakReference<>(t);
            this.a = new WeakReference<>(gzVar);
            this.c = handler;
            this.d = gxVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            T t = this.b.get();
            gz gzVar = this.a.get();
            if (t == null || gzVar == null) {
                return;
            }
            gzVar.a(gx.a(t));
            this.c.postDelayed(this, 200L);
        }
    }
}
