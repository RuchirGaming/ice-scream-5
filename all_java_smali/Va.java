package com.yandex.metrica.impl.ob;

import android.os.Handler;
import android.os.SystemClock;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Va {
    private final Handler a;
    private final AbstractC1918w b;
    private final Wa c;

    Va(Handler handler, AbstractC1918w abstractC1918w) {
        this.a = handler;
        this.b = abstractC1918w;
        this.c = new Wa(handler, abstractC1918w);
    }

    private static long c(AbstractC1918w abstractC1918w) {
        return SystemClock.uptimeMillis() + ((long) a(abstractC1918w));
    }

    void a() {
        b(this.a, this.b, this.c);
    }

    void b() {
        a(this.a, this.b, this.c);
    }

    static void a(Handler handler, AbstractC1918w abstractC1918w, Runnable runnable) {
        b(handler, abstractC1918w, runnable);
        handler.postAtTime(runnable, b(abstractC1918w), c(abstractC1918w));
    }

    private static void b(Handler handler, AbstractC1918w abstractC1918w, Runnable runnable) {
        handler.removeCallbacks(runnable, b(abstractC1918w));
    }

    private static String b(AbstractC1918w abstractC1918w) {
        return abstractC1918w.c().b().a();
    }

    private static int a(AbstractC1918w abstractC1918w) {
        return ((Integer) C1549hy.a((int) abstractC1918w.c().b().m(), 10)).intValue() * TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
    }
}
