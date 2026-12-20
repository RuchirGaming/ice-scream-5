package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1769qf {
    private final Jj a;
    private final InterfaceC1468ey b;
    private final C1741pd c;
    private C1464eu d;
    private long e;

    public C1769qf(Context context, Le le) {
        this(new Jj(C1616kl.a(context).b(le)), new C1441dy(), new C1741pd());
    }

    public boolean a(Boolean bool) {
        C1464eu c1464eu;
        return Cx.a(bool) && (c1464eu = this.d) != null && this.c.a(this.e, c1464eu.a, "should report diagnostic");
    }

    public void a() {
        long jA = this.b.a();
        this.e = jA;
        this.a.d(jA).a();
    }

    public C1769qf(Jj jj, InterfaceC1468ey interfaceC1468ey, C1741pd c1741pd) {
        this.a = jj;
        this.b = interfaceC1468ey;
        this.c = c1741pd;
        this.e = jj.k();
    }

    public void a(C1464eu c1464eu) {
        this.d = c1464eu;
    }
}
