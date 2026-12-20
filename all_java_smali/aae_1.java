package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aae {
    private final Context a;
    private final hg b;
    private final aa<String> c;
    private final String d;
    private final zv e;
    private final aai f;
    private final aaj g;
    private final aah h;
    private final aba i;
    private final aao j;
    private final aag k;
    private final View l;

    public aae(Context context, hg hgVar, aa<String> aaVar, String str, ab abVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = hgVar;
        this.c = aaVar;
        this.d = str;
        Context applicationContext2 = applicationContext.getApplicationContext();
        zv zvVar = new zv(applicationContext2, aaVar);
        zvVar.setId(2);
        int iA = aaVar.a(applicationContext2);
        int iB = aaVar.b(applicationContext2);
        if (iA > 0 && iB > 0) {
            zvVar.layout(0, 0, iA, iB);
        }
        this.e = zvVar;
        this.f = new aai(this.a, hgVar, aaVar, abVar);
        this.g = new aaj(this.a, hgVar, aaVar, abVar);
        this.h = new aah();
        new abc();
        boolean zA = abc.a(this.d);
        abf.a();
        abe abeVarA = abf.a(zA);
        zv zvVar2 = this.e;
        aai aaiVar = this.f;
        aaj aajVar = this.g;
        this.i = abeVarA.a(zvVar2, aaiVar, aajVar, this.h, aajVar);
        new abc();
        boolean zA2 = abc.a(this.d);
        View viewA = aas.f.a(this.a);
        viewA.setOnClickListener(new aab(this.h, this.i));
        aao aaoVarA = aap.a(viewA, zA2, this.c.C());
        this.j = aaoVarA;
        aag aagVar = new aag(aaoVarA);
        this.k = aagVar;
        this.h.a(aagVar);
        this.f.a(this.k);
        this.l = this.j.a(this.e, this.c);
    }

    public final void a(aac aacVar) {
        this.h.a(aacVar);
    }

    public final void a(aad aadVar) {
        this.f.a(aadVar);
    }

    public final void a() {
        this.i.a(this.d);
    }

    public final void a(RelativeLayout relativeLayout) {
        this.j.a(relativeLayout);
        relativeLayout.addView(this.l);
        this.j.a();
    }

    public final void b() {
        this.h.a((aac) null);
        this.f.a((aad) null);
        this.i.b();
    }

    public final aaf c() {
        return this.k.a();
    }

    public final void d() {
        this.e.f();
    }

    public final void e() {
        this.e.e();
    }
}
