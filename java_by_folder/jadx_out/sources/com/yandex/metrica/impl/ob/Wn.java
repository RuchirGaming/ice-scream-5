package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wn extends _b<C1807rs> {
    private Context r;
    private C1351ao s;
    private final C1608kd t;
    private final _m u;
    private Mj v;
    private final Yn w;
    private final InterfaceC1906vn x;
    private long y;
    private Xn z;

    public Wn(Context context, C1351ao c1351ao, C1608kd c1608kd, InterfaceC1906vn interfaceC1906vn) {
        this(context, c1351ao, c1608kd, interfaceC1906vn, Ba.g().r(), new C1807rs(), new Yn(context));
    }

    private boolean I() {
        Xn xnA = this.w.a(this.u.d);
        this.z = xnA;
        if (xnA.a()) {
            return false;
        }
        return c(AbstractC1443e.a(this.z.c));
    }

    private void J() {
        this.y = this.v.h(-1L) + 1;
        ((C1807rs) this.j).a(this.y);
    }

    private void K() {
        this.w.a(this.z);
    }

    private void L() {
        this.v.p(this.y).a();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public boolean E() {
        return super.E() & (!r());
    }

    @Override // com.yandex.metrica.impl.ob._b
    protected void G() {
        K();
    }

    @Override // com.yandex.metrica.impl.ob._b
    protected void H() {
        K();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void a(Uri.Builder builder) {
        ((C1807rs) this.j).a(builder, this.s);
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected void b(Throwable th) {
        L();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Zb.a d() {
        return Zb.a.LOCATION;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public Nt m() {
        return this.s.v();
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    protected boolean t() {
        if (this.t.c() || TextUtils.isEmpty(this.s.h()) || TextUtils.isEmpty(this.s.B()) || C1818sd.b(e())) {
            return false;
        }
        return I();
    }

    @Override // com.yandex.metrica.impl.ob._b, com.yandex.metrica.impl.ob.Zb
    public boolean w() {
        boolean zW = super.w();
        L();
        return zW;
    }

    @Override // com.yandex.metrica.impl.ob.Zb
    public void y() {
        this.x.a();
    }

    Wn(Context context, C1351ao c1351ao, C1608kd c1608kd, InterfaceC1906vn interfaceC1906vn, Mj mj, C1807rs c1807rs, Yn yn) {
        super(c1807rs);
        this.r = context;
        this.s = c1351ao;
        this.t = c1608kd;
        this.x = interfaceC1906vn;
        this.u = c1351ao.D();
        this.v = mj;
        this.w = yn;
        J();
        a(this.s.E());
    }
}
