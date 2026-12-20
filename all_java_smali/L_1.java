package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class L {
    private static volatile L a;
    private final Qx b;
    private final C1498ga c;
    private final Ey d;

    private L() {
        this(new Qx(), new C1498ga(), new Ey());
    }

    public static L d() {
        g();
        return a;
    }

    public static void g() {
        if (a == null) {
            synchronized (L.class) {
                if (a == null) {
                    a = new L();
                }
            }
        }
    }

    public Gy a() {
        return this.d.a();
    }

    public Ey b() {
        return this.d;
    }

    public C1498ga c() {
        return this.c;
    }

    public Qx e() {
        return this.b;
    }

    public Vx f() {
        return this.b;
    }

    L(Qx qx, C1498ga c1498ga, Ey ey) {
        this.b = qx;
        this.c = c1498ga;
        this.d = ey;
    }
}
