package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import com.yandex.mobile.ads.AdRequest;
import com.yandex.mobile.ads.AdSize;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class zu extends aaw implements aad {
    private final zs j;
    private final agj k;
    private final ei l;
    private agh m;
    private agh n;
    private final l o;
    private final zt p;
    private aae q;
    private dt r;
    private zq s;

    protected abstract agh a(agi agiVar);

    @Override // com.yandex.mobile.ads.impl.aaw
    protected final boolean a(int i) {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.aaw
    protected final boolean b() {
        return true;
    }

    public zu(Context context, com.yandex.mobile.ads.b bVar, zs zsVar, ei eiVar, zq zqVar) {
        super(context, zqVar, bVar, eiVar);
        this.l = eiVar;
        this.s = zqVar;
        this.j = zsVar;
        this.k = new agj();
        this.o = new zo();
        this.p = new zt();
        b(com.yandex.mobile.ads.a.a(AdSize.FULL_SCREEN));
        m.a().a("window_type_fullscreen", this.o);
    }

    public void a() {
        if (this.m == null || a_()) {
            return;
        }
        this.m.b();
    }

    public final void i() {
        aa<String> aaVarC = C();
        if (aaVarC == null || this.q == null) {
            return;
        }
        a(new zl.a(aaVarC).a(this.q).a());
        this.q = null;
    }

    public final void a(zl zlVar) {
        this.l.a(eh.AD_RENDER);
        o.a(this.b, zlVar, this.d);
        m();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    public final void a(AdRequest adRequest) {
        y();
        super.a(adRequest);
    }

    public final boolean j() {
        agh aghVar = this.m;
        return aghVar != null && aghVar.a();
    }

    @Override // com.yandex.mobile.ads.impl.aau
    protected final boolean a(ar arVar) {
        return arVar.b(this.b) > 0 && arVar.a(this.b) > 0;
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.ab.a
    public void a(int i, Bundle bundle) {
        getClass();
        if (i == 0) {
            a((WebView) null, bundle != null ? (Map) bundle.getSerializable("extra_tracking_parameters") : null);
            return;
        }
        if (i == 8) {
            v();
            return;
        }
        if (i == 2) {
            this.s.a(0);
            b(0);
            return;
        }
        if (i == 3) {
            this.s.a(8);
            b(8);
            return;
        }
        if (i == 4) {
            G();
            return;
        }
        if (i != 5) {
            if (i == 6) {
                w();
                return;
            }
            if (i == 16) {
                g();
            } else if (i == 17) {
                h();
            } else {
                super.a(i, bundle);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.aau
    protected final void a(String str, aa<String> aaVar, ar arVar) {
        aae aaeVar = new aae(this.b, this.e, aaVar, str, this.d);
        this.q = aaeVar;
        aaeVar.a(this);
        this.q.a();
    }

    @Override // com.yandex.mobile.ads.impl.aad
    public final void E() {
        f();
    }

    @Override // com.yandex.mobile.ads.impl.gj
    public final void a(WebView webView, Map<String, String> map) {
        this.l.b(eh.AD_RENDER);
        dt dtVar = this.r;
        if (dtVar != null) {
            dtVar.a();
        }
        F();
        if (zt.a(this.i)) {
            a(map);
        }
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void e() {
        aae aaeVar = this.q;
        if (aaeVar != null) {
            aaeVar.a((aad) null);
        }
        this.q = null;
        a(this.b, this.n, this.m);
        super.e();
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final synchronized void d() {
        super.d();
    }

    public final void F() {
        this.j.h();
        if (this.n != this.m) {
            a(this.b, this.n);
            this.n = this.m;
        }
    }

    private static void a(Context context, agh... aghVarArr) {
        for (agh aghVar : new HashSet(Arrays.asList(aghVarArr))) {
            if (aghVar != null) {
                aghVar.a(context);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void v() {
        super.v();
        this.j.a();
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void w() {
        super.w();
        this.j.g();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final void k() {
        this.j.f();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final void b(u uVar) {
        this.j.a(uVar);
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final void u() {
        b(y.j);
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.gj
    public final void a(u uVar) {
        super.a(uVar);
        z();
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public final void x() {
        super.x();
        this.j.e();
    }

    public final void G() {
        z();
        this.j.b();
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void g() {
        this.j.c();
    }

    @Override // com.yandex.mobile.ads.impl.az.a
    public final void h() {
        this.j.d();
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public void a(aa<String> aaVar) {
        super.a(aaVar);
        abv abvVar = new abv();
        abvVar.a(aaVar);
        this.r = new dt(this.b, aaVar, s(), this.l, abvVar);
        agh aghVarA = a(agj.a(aaVar));
        this.m = aghVarA;
        aghVarA.a(this.b, aaVar);
    }
}
