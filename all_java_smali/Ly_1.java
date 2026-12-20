package com.yandex.metrica.impl.ob;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ly implements ThreadFactory {
    private static final AtomicInteger a = new AtomicInteger(0);
    private final String b;

    public Ly(String str) {
        this.b = str;
    }

    public static int b() {
        return a.incrementAndGet();
    }

    private String c() {
        return a(this.b);
    }

    public Jy a() {
        return new Jy(c());
    }

    public static Ky a(String str, Runnable runnable) {
        return new Ly(str).newThread(runnable);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Ky newThread(Runnable runnable) {
        return new Ky(runnable, c());
    }

    public static String a(String str) {
        return str + "-" + b();
    }
}
