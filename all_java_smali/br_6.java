package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class br implements a {
    private final n a;
    private com.google.android.play.core.internal.co<Context> b;
    private com.google.android.play.core.internal.co<dm> c;
    private com.google.android.play.core.internal.co<bb> d;
    private com.google.android.play.core.internal.co<bz> e;
    private com.google.android.play.core.internal.co<ar> f;
    private com.google.android.play.core.internal.co<String> g;
    private com.google.android.play.core.internal.co<w> h;
    private com.google.android.play.core.internal.co<Executor> i;
    private com.google.android.play.core.internal.co<cp> j;
    private com.google.android.play.core.internal.co<aw> k;
    private com.google.android.play.core.internal.co<bt> l;
    private com.google.android.play.core.internal.co<dw> m;
    private com.google.android.play.core.internal.co<df> n;
    private com.google.android.play.core.internal.co<com.google.android.play.core.common.a> o;
    private com.google.android.play.core.internal.co<dk> p;
    private com.google.android.play.core.internal.co<dp> q;
    private com.google.android.play.core.internal.co<bk> r;
    private com.google.android.play.core.internal.co<cs> s;
    private com.google.android.play.core.internal.co<bw> t;
    private com.google.android.play.core.internal.co<bn> u;
    private com.google.android.play.core.internal.co<Executor> v;
    private com.google.android.play.core.internal.co<cz> w;
    private com.google.android.play.core.internal.co<com.google.android.play.core.splitinstall.p> x;
    private com.google.android.play.core.internal.co<j> y;
    private com.google.android.play.core.internal.co<AssetPackManager> z;

    /* synthetic */ br(n nVar) {
        this.a = nVar;
        s sVar = new s(nVar);
        this.b = sVar;
        com.google.android.play.core.internal.co<dm> coVarB = com.google.android.play.core.internal.cm.b(new dn(sVar));
        this.c = coVarB;
        this.d = com.google.android.play.core.internal.cm.b(new bc(this.b, coVarB));
        com.google.android.play.core.internal.co<bz> coVarB2 = com.google.android.play.core.internal.cm.b(ca.a);
        this.e = coVarB2;
        this.f = com.google.android.play.core.internal.cm.b(new as(this.b, coVarB2));
        this.g = com.google.android.play.core.internal.cm.b(new t(this.b));
        this.h = new com.google.android.play.core.internal.cl();
        com.google.android.play.core.internal.co<Executor> coVarB3 = com.google.android.play.core.internal.cm.b(o.a);
        this.i = coVarB3;
        this.j = com.google.android.play.core.internal.cm.b(new cq(this.d, this.h, this.e, coVarB3));
        com.google.android.play.core.internal.cl clVar = new com.google.android.play.core.internal.cl();
        this.k = clVar;
        this.l = com.google.android.play.core.internal.cm.b(new bu(this.d, this.h, clVar, this.e));
        this.m = com.google.android.play.core.internal.cm.b(new dx(this.d));
        this.n = com.google.android.play.core.internal.cm.b(new dg(this.d));
        com.google.android.play.core.internal.co<com.google.android.play.core.common.a> coVarB4 = com.google.android.play.core.internal.cm.b(com.google.android.play.core.common.c.b());
        this.o = coVarB4;
        this.p = com.google.android.play.core.internal.cm.b(new dl(this.d, this.h, this.j, this.i, this.e, coVarB4));
        this.q = com.google.android.play.core.internal.cm.b(new dq(this.d, this.h));
        com.google.android.play.core.internal.co<bk> coVarB5 = com.google.android.play.core.internal.cm.b(new bl(this.h));
        this.r = coVarB5;
        com.google.android.play.core.internal.co<cs> coVarB6 = com.google.android.play.core.internal.cm.b(new ct(this.j, this.d, coVarB5));
        this.s = coVarB6;
        this.t = com.google.android.play.core.internal.cm.b(new bx(this.j, this.h, this.l, this.m, this.n, this.p, this.q, coVarB6));
        this.u = com.google.android.play.core.internal.cm.b(bo.a);
        com.google.android.play.core.internal.co<Executor> coVarB7 = com.google.android.play.core.internal.cm.b(u.a);
        this.v = coVarB7;
        com.google.android.play.core.internal.cl.b(this.k, com.google.android.play.core.internal.cm.b(new ax(this.b, this.j, this.t, this.h, this.e, this.u, this.i, coVarB7)));
        com.google.android.play.core.internal.co<cz> coVarB8 = com.google.android.play.core.internal.cm.b(new da(this.g, this.k, this.e, this.b, this.c, this.i));
        this.w = coVarB8;
        com.google.android.play.core.internal.cl.b(this.h, com.google.android.play.core.internal.cm.b(new r(this.b, this.f, coVarB8)));
        com.google.android.play.core.internal.co<com.google.android.play.core.splitinstall.p> coVarB9 = com.google.android.play.core.internal.cm.b(com.google.android.play.core.splitinstall.q.b(this.b));
        this.x = coVarB9;
        com.google.android.play.core.internal.co<j> coVarB10 = com.google.android.play.core.internal.cm.b(new k(this.d, this.h, this.k, coVarB9, this.j, this.e, this.u, this.i, this.o));
        this.y = coVarB10;
        this.z = com.google.android.play.core.internal.cm.b(new q(coVarB10, this.b));
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final AssetPackManager a() {
        return this.z.a();
    }

    @Override // com.google.android.play.core.assetpacks.a
    public final void b(AssetPackExtractionService assetPackExtractionService) {
        assetPackExtractionService.a = s.c(this.a);
        assetPackExtractionService.b = this.y.a();
        assetPackExtractionService.c = this.d.a();
    }
}
