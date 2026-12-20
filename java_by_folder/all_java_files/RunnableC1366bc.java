package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class RunnableC1366bc implements Runnable {
    private final C1378bo a;
    private final C1405co b;
    private final Zb c;
    private final Iy d;
    private final String e;
    private final C1339ac f;

    public RunnableC1366bc(C1378bo c1378bo, C1405co c1405co, Zb zb, Iy iy, String str) {
        this(c1378bo, c1405co, zb, iy, new C1339ac(), str);
    }

    private void a() {
        this.c.x();
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = true;
        if (this.d.isRunning() && this.a.a() && this.b.a()) {
            boolean zS = this.c.s();
            AbstractC1485fo abstractC1485foF = this.c.f();
            if (zS && !abstractC1485foF.b()) {
                zS = false;
            }
            while (this.d.isRunning() && zS) {
                boolean zA = this.f.a(this.c);
                boolean z2 = !zA && this.c.E();
                if (zA) {
                    this.b.b();
                } else {
                    this.b.c();
                }
                zS = z2;
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        a();
    }

    public RunnableC1366bc(C1378bo c1378bo, C1405co c1405co, Zb zb, Iy iy, C1339ac c1339ac, String str) {
        this.a = c1378bo;
        this.b = c1405co;
        this.c = zb;
        this.d = iy;
        this.f = c1339ac;
        this.e = str;
    }
}
