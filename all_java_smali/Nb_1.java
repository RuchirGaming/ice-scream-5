package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Nb implements Thread.UncaughtExceptionHandler {
    private static final AtomicBoolean a = new AtomicBoolean();
    private final List<AbstractC1613ki> b;
    private final Thread.UncaughtExceptionHandler c;
    private final C1690ne d;
    private final C1815sa e;
    private final Vx f;

    public Nb(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Context context, List<AbstractC1613ki> list) {
        this(uncaughtExceptionHandler, list, new C1815sa(context), L.d().f());
    }

    public static boolean a() {
        return a.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            a.set(true);
            a(new C1746pi(th, new C1559ii(new C1582je().apply(thread), this.d.a(thread), this.f.a()), null, this.e.a(), this.e.b()));
        } finally {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    void a(C1746pi c1746pi) {
        Iterator<AbstractC1613ki> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(c1746pi);
        }
    }

    Nb(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, List<AbstractC1613ki> list, C1815sa c1815sa, Vx vx) {
        this.d = new C1690ne();
        this.b = list;
        this.c = uncaughtExceptionHandler;
        this.e = c1815sa;
        this.f = vx;
    }
}
