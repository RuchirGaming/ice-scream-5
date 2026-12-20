package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ajs implements ajm {
    private final ajy a = new ajy();

    ajs() {
    }

    @Override // com.yandex.mobile.ads.impl.ajm
    public final void a(Context context, com.yandex.mobile.ads.nativeads.q qVar, com.yandex.mobile.ads.nativeads.j jVar, com.yandex.mobile.ads.nativeads.u uVar, ajo ajoVar) {
        NativeGenericAd nativeGenericAdA;
        ale aleVar;
        ajx ajxVarA;
        List<ale> listC = qVar.c().c();
        if (listC == null || listC.isEmpty() || (aleVar = listC.get(0)) == null || (ajxVarA = ajy.a(aleVar.b())) == null) {
            nativeGenericAdA = null;
        } else {
            com.yandex.mobile.ads.nativeads.bl blVarA = uVar.c().a(aleVar);
            nativeGenericAdA = ajxVarA.a(context, aleVar, new com.yandex.mobile.ads.nativeads.ab(context, aleVar, jVar, blVarA), jVar, com.yandex.mobile.ads.nativeads.p.a(qVar, com.yandex.mobile.ads.nativeads.p.a(qVar, aleVar), blVarA, uVar, new aok()));
        }
        if (nativeGenericAdA != null) {
            ajoVar.a(nativeGenericAdA);
        } else {
            ajoVar.a(y.a);
        }
    }
}
