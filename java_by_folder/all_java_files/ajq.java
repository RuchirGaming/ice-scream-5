package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ajq {
    private final hg a;
    private final com.yandex.mobile.ads.nativeads.p b = new com.yandex.mobile.ads.nativeads.p();
    private final ajn c = new ajn();

    ajq(hg hgVar) {
        this.a = hgVar;
    }

    final void a(Context context, com.yandex.mobile.ads.nativeads.q qVar, com.yandex.mobile.ads.nativeads.j jVar, com.yandex.mobile.ads.nativeads.u uVar, ajo ajoVar) {
        ajm ajmVarA = ajn.a(this.a.k());
        if (ajmVarA != null) {
            ajmVarA.a(context, qVar, jVar, uVar, ajoVar);
        } else {
            ajoVar.a(y.a);
        }
    }
}
