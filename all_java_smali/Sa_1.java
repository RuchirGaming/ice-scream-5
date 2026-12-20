package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Sa {
    private final InterfaceC1468ey a;
    private final C1741pd b;
    private final Mj c;
    private long d;
    private Kt e;
    private final Ja f;

    public Sa(Mj mj, Kt kt) {
        this(mj, kt, new C1441dy(), new C1741pd(), C1490ft.a());
    }

    private void b() {
        this.f.a();
    }

    public void a() {
        Kt kt = this.e;
        if (kt == null || !this.b.b(this.d, kt.a, "should send EVENT_IDENTITY_LIGHT")) {
            return;
        }
        b();
        long jB = this.a.b();
        this.d = jB;
        this.c.m(jB);
    }

    Sa(Mj mj, Kt kt, InterfaceC1468ey interfaceC1468ey, C1741pd c1741pd, Ja ja) {
        this.c = mj;
        this.e = kt;
        this.d = mj.e(0L);
        this.a = interfaceC1468ey;
        this.b = c1741pd;
        this.f = ja;
    }

    public void a(Kt kt) {
        this.e = kt;
    }
}
