package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akk implements com.yandex.mobile.ads.nativeads.a {
    private final aa a;
    private final hg b;
    private final com.yandex.mobile.ads.nativeads.s c;
    private final any d;
    private final ako e;
    private final com.yandex.mobile.ads.nativeads.b f;
    private final com.yandex.mobile.ads.nativeads.br g;
    private kc.a h;

    public akk(Context context, aa aaVar, hg hgVar, com.yandex.mobile.ads.nativeads.s sVar, com.yandex.mobile.ads.nativeads.br brVar) {
        this.a = aaVar;
        this.b = hgVar;
        this.c = sVar;
        this.g = brVar;
        this.e = new ako(new en(context, hgVar));
        this.f = new com.yandex.mobile.ads.nativeads.b(sVar);
        this.d = new any(context, hgVar, aaVar);
    }

    public final void a(kc.a aVar) {
        this.h = aVar;
        this.d.a(aVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.a
    public final void a(View view, akx akxVar, alb albVar, com.yandex.mobile.ads.nativeads.am amVar) {
        this.c.a(albVar);
        Context context = view.getContext();
        en enVar = new en(context, this.b);
        ab abVarA = this.f.a();
        dp dpVarA = this.d.a(akxVar.a(), "url");
        akn aknVar = new akn(enVar, this.a, this.g.a(context, this.b, abVarA));
        akm akmVarA = aknVar.a(dpVarA);
        akr akrVar = new akr(this.b, this.a, dpVarA, aknVar, amVar, this.c, this.h);
        this.e.a(albVar.c());
        akrVar.a(view, albVar.a());
        akmVarA.a(albVar.d());
    }
}
