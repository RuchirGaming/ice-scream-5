package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Gp implements Pp, InterfaceC1934wp {
    private final String a;
    private final int b;
    private final Iz<String> c;
    private final AbstractC1986yp d;
    private Wx e = Mx.b();

    Gp(int i, String str, Iz<String> iz, AbstractC1986yp abstractC1986yp) {
        this.b = i;
        this.a = str;
        this.c = iz;
        this.d = abstractC1986yp;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1934wp
    public final C1487fq.a a() {
        C1487fq.a aVar = new C1487fq.a();
        aVar.d = d();
        aVar.c = c().getBytes();
        aVar.f = new C1487fq.c();
        aVar.e = new C1487fq.b();
        return aVar;
    }

    public AbstractC1986yp b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    protected boolean e() {
        Gz gzA = this.c.a(c());
        if (gzA.b()) {
            return true;
        }
        if (!this.e.c()) {
            return false;
        }
        this.e.c("Attribute " + c() + " of type " + Np.a(d()) + " is skipped because " + gzA.a());
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.Pp
    public void a(Wx wx) {
        this.e = wx;
    }
}
