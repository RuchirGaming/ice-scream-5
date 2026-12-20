package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aij extends ain<gk, alc> {
    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ boolean a(View view, alc alcVar) {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        super.a((gk) view);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, alc alcVar) {
        gk gkVar = (gk) view;
        alc alcVar2 = alcVar;
        String strA = alcVar2.a();
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        gkVar.setAspectRatio(alcVar2.b());
        gkVar.c(strA);
    }

    public aij(gk gkVar) {
        super(gkVar);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(akx akxVar, aiu aiuVar, alc alcVar) {
        gk gkVarA = a();
        if (gkVarA != null) {
            aiuVar.a(akxVar, gkVarA);
            aiuVar.a(akxVar, new ajc(gkVarA));
        }
    }
}
