package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1505gh implements InterfaceC1585jh<C1639lh> {
    private final Qe a;
    private final C1796rh b;
    private final C1926wh c;
    private final C1771qh d;
    private final Ja e;
    private final C1441dy f;

    public AbstractC1505gh(Qe qe, C1796rh c1796rh, C1926wh c1926wh, C1771qh c1771qh, Ja ja, C1441dy c1441dy) {
        this.a = qe;
        this.b = c1796rh;
        this.c = c1926wh;
        this.d = c1771qh;
        this.e = ja;
        this.f = c1441dy;
    }

    private C1693nh b(C1639lh c1639lh) {
        long jA = this.b.a();
        this.c.e(jA).c(TimeUnit.MILLISECONDS.toSeconds(c1639lh.a)).d(c1639lh.a).b(0L).a(true).a();
        this.a.l().a(jA, this.d.b(), TimeUnit.MILLISECONDS.toSeconds(c1639lh.b));
        return b();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1585jh
    public final C1612kh a() {
        if (this.c.g()) {
            return new C1612kh(this.a, this.c, b(), this.f);
        }
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1585jh
    public final C1612kh a(C1639lh c1639lh) {
        if (this.c.g()) {
            this.e.reportEvent("create session with non-empty storage");
        }
        return new C1612kh(this.a, this.c, b(c1639lh));
    }

    C1693nh b() {
        return C1693nh.a(this.d).a(this.c.h()).b(this.c.d()).a(this.c.b()).c(this.c.e()).e(this.c.f()).d(this.c.c()).a();
    }
}
