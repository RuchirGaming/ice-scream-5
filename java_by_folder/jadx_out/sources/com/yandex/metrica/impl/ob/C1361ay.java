package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1361ay {
    private volatile long a;
    private Mj b;
    private InterfaceC1468ey c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ay$a */
    private static class a {
        static C1361ay a = new C1361ay();
    }

    public static C1361ay b() {
        return a.a;
    }

    public synchronized void a(long j, Long l) {
        this.a = (j - this.c.a()) / 1000;
        boolean z = true;
        if (this.b.a(true)) {
            if (l != null) {
                long jAbs = Math.abs(j - this.c.a());
                Mj mj = this.b;
                if (jAbs <= TimeUnit.SECONDS.toMillis(l.longValue())) {
                    z = false;
                }
                mj.d(z);
            } else {
                this.b.d(false);
            }
        }
        this.b.q(this.a);
        this.b.a();
    }

    public synchronized long c() {
        return this.a;
    }

    public synchronized void d() {
        a(Ba.g().r(), new C1441dy());
    }

    public synchronized boolean e() {
        return this.b.a(true);
    }

    private C1361ay() {
    }

    public synchronized void a() {
        this.b.d(false);
        this.b.a();
    }

    public void a(Mj mj, InterfaceC1468ey interfaceC1468ey) {
        this.b = mj;
        this.a = mj.c(0);
        this.c = interfaceC1468ey;
    }
}
