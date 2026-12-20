package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class aaw extends aau implements az.a {
    private final be j;
    private final cw k;
    private final az l;
    private cz m;
    private final es n;
    private final abq o;
    private final w p;
    private final bg q;

    protected abstract boolean a(int i);

    protected abstract boolean b();

    protected aaw(Context context, cw cwVar, com.yandex.mobile.ads.b bVar, ei eiVar) {
        super(context, bVar, eiVar);
        this.q = new bg() { // from class: com.yandex.mobile.ads.impl.aaw.1
            @Override // com.yandex.mobile.ads.impl.bg
            public final as a(int i) {
                as.a aVar;
                if (aaw.this.B()) {
                    aVar = as.a.APPLICATION_INACTIVE;
                } else if (aaw.b(aaw.this)) {
                    if (aaw.this.i()) {
                        aVar = as.a.SUPERVIEW_HIDDEN;
                    } else if (!aaw.this.a(i) || !aaw.this.b()) {
                        aVar = as.a.NOT_VISIBLE_FOR_PERCENT;
                    } else {
                        aVar = as.a.SUCCESS;
                    }
                } else {
                    aVar = as.a.AD_NOT_LOADED;
                }
                return new as(aVar, new da());
            }
        };
        this.k = cwVar;
        abq abqVar = new abq();
        this.o = abqVar;
        this.p = new w(abqVar);
        dr drVar = new dr(context, s());
        this.l = new az(this, drVar, this.p);
        be beVarA = bf.a(this.b, s(), drVar, this.q, fc.a(this));
        this.j = beVarA;
        beVarA.a(this.l);
        this.n = new es(this.b, s());
    }

    @Override // com.yandex.mobile.ads.impl.aau
    public final void b(aa<String> aaVar) {
        if (a(aaVar.e())) {
            super.b(aaVar);
        } else {
            a(y.e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.am.b
    public void a(Intent intent) {
        intent.getAction();
        a();
        this.j.a(intent, a());
    }

    public void b(int i) {
        ht htVarA = hs.a().a(this.b);
        if (htVarA != null && htVarA.o()) {
            if (i == 0) {
                this.j.a();
            } else {
                this.j.b();
            }
        } else if (a()) {
            this.j.a();
        } else {
            this.j.b();
        }
        getClass().toString();
        Integer.valueOf(i);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public void d() {
        super.d();
        this.j.b();
        cz czVar = this.m;
        if (czVar != null) {
            czVar.c();
        }
    }

    protected final az H() {
        return this.l;
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public synchronized void a(aa<String> aaVar) {
        super.a((aa) aaVar);
        this.m = new cz(this.b, this.k, aaVar, this.e, this.p, aaVar.h());
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.ab.a
    public void a(int i, Bundle bundle) {
        if (i == 9) {
            this.n.d();
            this.j.c();
        } else if (i == 14) {
            this.l.b();
        } else if (i == 15) {
            this.l.c();
        } else {
            super.a(i, bundle);
        }
    }

    protected final void a(Map<String, String> map) {
        this.o.a(this.i);
        if (this.i != null) {
            List<bw> listA = fc.a(this.i, map);
            this.l.a(this.i, listA);
            this.j.a(this.i, listA);
        }
        this.n.a(this.i != null ? this.i.i() : null);
        I();
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(String str) {
        c(str);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public void w() {
        super.w();
        this.n.a();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public void v() {
        super.v();
        getClass();
        this.n.b();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public synchronized void x() {
        super.x();
        this.n.c();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public void e() {
        super.e();
        this.n.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized void I() {
        this.j.a();
        if (this.m != null) {
            this.m.b();
        }
    }

    protected final boolean J() {
        return i() || B();
    }

    private boolean a() {
        return this.k.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        return !a();
    }

    static /* synthetic */ boolean b(aaw aawVar) {
        return aawVar.i != null;
    }
}
