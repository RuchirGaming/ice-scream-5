package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1405co implements InterfaceC1458eo {
    private long a;
    private int b;
    private final Cdo c;
    private final Nt d;
    private final C1741pd e;
    private final InterfaceC1468ey f;

    public C1405co(Cdo cdo, Nt nt) {
        this(cdo, nt, new C1741pd(), new C1441dy());
    }

    private void d() {
        this.b = this.c.b();
        this.a = this.c.a();
    }

    public boolean a() {
        Nt nt = this.d;
        if (nt == null) {
            return true;
        }
        long j = this.a;
        if (j == 0) {
            return true;
        }
        return this.e.b(j, a(nt), "last send attempt");
    }

    public void b() {
        this.b = 1;
        this.a = 0L;
        this.c.a(1);
        this.c.a(this.a);
    }

    public void c() {
        long jB = this.f.b();
        this.a = jB;
        this.b++;
        this.c.a(jB);
        this.c.a(this.b);
    }

    C1405co(Cdo cdo, Nt nt, C1741pd c1741pd, InterfaceC1468ey interfaceC1468ey) {
        this.d = nt;
        this.c = cdo;
        this.e = c1741pd;
        this.f = interfaceC1468ey;
        d();
    }

    private int a(Nt nt) {
        int i = nt.b * ((1 << (this.b - 1)) - 1);
        int i2 = nt.a;
        return i <= i2 ? i : i2;
    }
}
