package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apf {
    private final apj a = new apj();
    private final aps b;
    private final ape c;
    private apd d;

    public apf(Context context, aim aimVar, apk apkVar, hg hgVar, aa<?> aaVar) {
        this.c = new ape(aimVar, apkVar, hgVar, aaVar);
        this.b = new aps(context, hgVar, aaVar);
    }

    public final void a(aqo aqoVar) {
        apd apdVar = this.d;
        if (apdVar != null) {
            apdVar.b(aqoVar);
        }
    }

    public final void a(aqo aqoVar, avo<apm> avoVar) {
        aqoVar.setAspectRatio(apj.a(avoVar));
        apq apqVarA = this.b.a(avoVar);
        apd apdVarA = this.c.a(aqoVar.getContext(), apqVarA, avoVar);
        this.d = apdVarA;
        apdVarA.a(aqoVar);
    }
}
