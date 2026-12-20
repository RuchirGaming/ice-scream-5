package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1925wg extends AbstractC1744pg {
    private final C1829so b;
    private final Tj<C1619ko> c;
    private final C1866u d;
    private final C1711o e;
    private final C1763q f;

    public C1925wg(Qe qe, C1829so c1829so) {
        this(qe, c1829so, InterfaceC1509gl.a.a(C1619ko.class).a(qe.j()), new C1866u(qe.j()), new C1711o(), new C1763q(qe.j()));
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        Qe qeA = a();
        qeA.a().toString();
        if (!qeA.r().c() || !qeA.C()) {
            return false;
        }
        C1619ko c1619ko = this.c.read();
        C1619ko c1619koA = a(c1619ko);
        if (c1619koA != null) {
            a(c1619koA, w, qeA.u());
            this.c.a(c1619koA);
            return false;
        }
        if (!qeA.F()) {
            return false;
        }
        a(c1619ko, w, qeA.u());
        return false;
    }

    C1925wg(Qe qe, C1829so c1829so, Tj<C1619ko> tj, C1866u c1866u, C1711o c1711o, C1763q c1763q) {
        super(qe);
        this.b = c1829so;
        this.c = tj;
        this.d = c1866u;
        this.e = c1711o;
        this.f = c1763q;
    }

    private C1619ko a(C1619ko c1619ko) {
        List<C1803ro> list = c1619ko.a;
        r rVar = c1619ko.b;
        r rVarA = this.d.a();
        List<String> list2 = c1619ko.c;
        List<String> listA = this.f.a();
        List<C1803ro> listA2 = this.b.a(a().j(), list);
        if (listA2 == null && C1818sd.a(rVar, rVarA) && Dx.a(list2, listA)) {
            return null;
        }
        if (listA2 != null) {
            list = listA2;
        }
        return new C1619ko(list, rVarA, listA);
    }

    private void a(C1619ko c1619ko, W w, C1637lf c1637lf) {
        c1637lf.e(W.a(w, c1619ko.a, c1619ko.b, this.e, c1619ko.c));
    }
}
