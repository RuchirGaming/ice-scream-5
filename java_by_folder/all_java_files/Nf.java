package com.yandex.metrica.impl.ob;

import android.net.Uri;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Nf extends AbstractC1393cc<C1756ps, C1525ha.a> {
    private final Rf o;
    private final W p;
    private final Sf q;
    private final Pf.a r;
    private final InterfaceC1468ey s;
    private Gx t;
    private final String u;
    private final Jj v;
    private Qf w;

    public Nf(Rf rf, W w, Sf sf, Jj jj) {
        this(rf, w, sf, jj, new Pf.a(), new C1441dy(), new Gx(), new C1756ps(), new C1471fa());
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean E() {
        return super.E() & (!r());
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void a(Uri.Builder builder) {
        ((C1756ps) this.j).a(builder, this.w);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public String b() {
        return this.u;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void b(Throwable th) {
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Zb.a d() {
        return Zb.a.DIAGNOSTIC;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean t() {
        Qf qfC = this.o.c();
        this.w = qfC;
        if (!(qfC.C() && !C1818sd.b(this.w.G()))) {
            return false;
        }
        a(this.w.G());
        byte[] bArrA = this.r.a(this.p, this.w, this.q, this.v).a();
        byte[] bArrA2 = null;
        try {
            bArrA2 = this.t.a(bArrA);
        } catch (Throwable unused) {
        }
        if (!C1818sd.a(bArrA2)) {
            a("Content-Encoding", "gzip");
            bArrA = bArrA2;
        }
        a(bArrA);
        return true;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean u() {
        boolean zU = super.u();
        a(this.s.a());
        return zU;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean w() {
        C1525ha.a aVarF = F();
        return aVarF != null && "accepted".equals(aVarF.a);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void y() {
    }

    Nf(Rf rf, W w, Sf sf, Jj jj, Pf.a aVar, InterfaceC1468ey interfaceC1468ey, Gx gx, C1756ps c1756ps, C1471fa c1471fa) {
        super(c1471fa, c1756ps);
        this.o = rf;
        this.p = w;
        this.q = sf;
        this.v = jj;
        this.r = aVar;
        this.s = interfaceC1468ey;
        this.t = gx;
        this.u = Nf.class.getName() + "@" + Integer.toHexString(hashCode());
    }
}
