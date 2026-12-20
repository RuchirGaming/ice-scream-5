package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.yandex.mobile.ads.AdRequest;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ae<T> implements ab.a, ag, am.b, asp.a<aa<T>> {
    protected final Context b;
    protected final ab d;
    protected final hg e;
    protected final ei f;
    protected final ai g;
    protected final ji h;
    protected aa<T> i;
    private final Executor j;
    private final am k;
    private final fb l;
    private final hi m;
    private final hm n;
    private final ho o;
    private int p;
    private boolean q;
    private long r;
    private t s;
    private String t;
    private com.yandex.mobile.ads.d u;
    protected final Handler a = new Handler(Looper.getMainLooper());
    protected final v c = new v(this);

    protected abstract cf<T> a(String str, String str2);

    protected ae(Context context, com.yandex.mobile.ads.b bVar, ei eiVar) {
        this.b = context;
        this.f = eiVar;
        ab abVar = new ab(this.a);
        this.d = abVar;
        abVar.a(this);
        this.p = x.b;
        this.k = am.a();
        this.l = new ez();
        this.e = new hg(bVar);
        Executor executorB = aj.a().b();
        this.j = executorB;
        this.h = new ji(context, executorB, eiVar);
        hi hiVar = new hi();
        this.m = hiVar;
        this.n = new hm(hiVar);
        this.o = hk.a();
        this.g = new ai(this.b, this.e);
    }

    public synchronized void a(AdRequest adRequest) {
        if (b()) {
            if (d(adRequest)) {
                this.f.a();
                this.f.a(eh.AD_LOADING);
                b(adRequest);
                return;
            }
            u();
        }
    }

    protected final synchronized void b(AdRequest adRequest) {
        a(adRequest, this.l);
    }

    protected final synchronized void a(final AdRequest adRequest, final fb fbVar) {
        c(x.c);
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ae.1
            @Override // java.lang.Runnable
            public final void run() {
                ae.this.c(adRequest);
                u uVarQ = ae.this.q();
                if (uVarQ == null) {
                    ae.a(ae.this, fbVar);
                } else {
                    ae.this.a(uVarQ);
                }
            }
        });
    }

    final void a(final fb fbVar) {
        this.f.a(eh.AUTOGRAB_LOADING);
        this.j.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ae.3
            @Override // java.lang.Runnable
            public final void run() {
                ae.this.n.a(ae.this.b, ae.this.o, new hp() { // from class: com.yandex.mobile.ads.impl.ae.3.1
                    @Override // com.yandex.mobile.ads.impl.hp
                    public final void a(String str) {
                        ae.this.f.b(eh.AUTOGRAB_LOADING);
                        ae.this.e.c(str);
                        ae.this.b(fbVar);
                    }
                });
            }
        });
    }

    final synchronized void b(final fb fbVar) {
        this.j.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ae.4
            @Override // java.lang.Runnable
            public final void run() {
                if (ae.this.a_()) {
                    return;
                }
                String strA = fbVar.a(ae.this.e);
                if (!TextUtils.isEmpty(strA)) {
                    ae.this.f.a(eh.NETWORK_REQUEST);
                    ae.this.e.a(fbVar.a());
                    cf<T> cfVarA = ae.this.a(strA, fbVar.a(ae.this.b, ae.this.e));
                    cfVarA.a(fc.a(this));
                    ae.this.c.a(cfVarA);
                    return;
                }
                ae.this.a(y.o);
            }
        });
    }

    protected final synchronized void c(AdRequest adRequest) {
        this.e.a(adRequest);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final synchronized AdRequest l() {
        return this.e.c();
    }

    protected final synchronized void c(int i) {
        this.p = i;
    }

    protected final synchronized void m() {
        c(x.b);
    }

    private synchronized boolean a() {
        return this.p == x.e;
    }

    private synchronized boolean b() {
        return this.p != x.c;
    }

    public final synchronized boolean n() {
        return this.p == x.d;
    }

    public final synchronized boolean o() {
        return this.p == x.a;
    }

    public final Context p() {
        return this.b;
    }

    protected u q() {
        return this.g.a();
    }

    public final void a_(String str) {
        this.e.a(str);
    }

    public final String r() {
        return this.e.d();
    }

    public final void a(t tVar) {
        this.s = tVar;
    }

    public final void b(ar arVar) {
        this.e.a(arVar);
    }

    public final hg s() {
        return this.e;
    }

    public void a(final u uVar) {
        kq.b(uVar.b(), new Object[0]);
        c(x.e);
        a(kc.c.ERROR);
        this.f.b(eh.AD_LOADING);
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ae.5
            @Override // java.lang.Runnable
            public final void run() {
                ae.this.b(uVar);
            }
        });
    }

    public void f() {
        t();
        k();
    }

    public final void t() {
        a(kc.c.SUCCESS);
        this.f.b(eh.AD_LOADING);
        c(x.d);
        this.r = SystemClock.elapsedRealtime();
    }

    protected void u() {
        k();
    }

    protected synchronized void k() {
        if (this.s != null) {
            this.s.e();
        }
    }

    public synchronized void v() {
        if (this.s != null) {
            this.s.a();
        }
    }

    public synchronized void w() {
        if (this.s != null) {
            this.s.f();
        }
    }

    public synchronized void x() {
        if (this.s != null) {
            this.s.d();
        }
    }

    public synchronized void d() {
        if (!a_()) {
            this.q = true;
            z();
            this.h.a();
            A();
            this.d.a(null);
            this.c.b();
            this.i = null;
            getClass().toString();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ag
    public final synchronized boolean a_() {
        return this.q;
    }

    @Override // com.yandex.mobile.ads.impl.ab.a
    public void a(int i, Bundle bundle) {
        if (i == 6) {
            w();
        } else if (i == 7) {
            x();
        } else {
            if (i != 8) {
                return;
            }
            v();
        }
    }

    public void e() {
        d();
        getClass();
    }

    public final void a(String str, String str2, String str3, String str4) {
        this.u = new com.yandex.mobile.ads.d.a().a(str3).b(str).c(str2).d(str4).a();
    }

    protected synchronized boolean d(AdRequest adRequest) {
        return this.i == null || this.r <= 0 || SystemClock.elapsedRealtime() - this.r > ((long) this.i.y()) || !(adRequest == null || adRequest.equals(this.e.c())) || a();
    }

    public void a(Intent intent) {
        intent.getAction();
    }

    public final void y() {
        getClass();
        this.k.a(this, this.b);
    }

    public final void z() {
        getClass();
        this.k.b(this, this.b);
    }

    protected final void A() {
        this.n.a(this.o);
    }

    protected final boolean B() {
        return !this.k.a(this.b);
    }

    public final void a_(boolean z) {
        this.e.a(z);
    }

    public final aa<T> C() {
        return this.i;
    }

    @Override // com.yandex.mobile.ads.impl.aro.b
    public synchronized void a(aa<T> aaVar) {
        this.f.b(eh.NETWORK_REQUEST);
        this.i = aaVar;
    }

    protected synchronized void b(u uVar) {
        if (this.s != null) {
            this.s.a(uVar);
        }
    }

    public void c(fb fbVar) {
        a(this.e.c(), fbVar);
    }

    public final ei D() {
        return this.f;
    }

    private void a(kc.c cVar) {
        this.f.a(eh.ADAPTER_LOADING, new el(cVar, this.t));
    }

    public final void b(String str) {
        this.t = str;
    }

    @Override // com.yandex.mobile.ads.impl.aro.a
    public final void a(arz arzVar) {
        if (arzVar instanceof r) {
            a(v.a(((r) arzVar).a()));
        }
    }

    static /* synthetic */ void a(ae aeVar, final fb fbVar) {
        aeVar.h.a(aeVar.u, new ji.a() { // from class: com.yandex.mobile.ads.impl.ae.2
            @Override // com.yandex.mobile.ads.impl.ji.a
            public final void a(hq hqVar, hr hrVar) {
                ae.this.e.a(hqVar);
                ae.this.e.a(hrVar);
                ae.this.a(fbVar);
            }

            @Override // com.yandex.mobile.ads.impl.ji.a
            public final void a(u uVar) {
                ae.this.a(uVar);
            }
        });
    }
}
