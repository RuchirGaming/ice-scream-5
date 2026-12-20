package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aim extends ain<aqo, alh> {
    private final apf a;

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ boolean a(View view, alh alhVar) {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* bridge */ /* synthetic */ void a(View view) {
        aqo aqoVar = (aqo) view;
        this.a.a(aqoVar);
        super.a(aqoVar);
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void a(akx akxVar, aiu aiuVar, alh alhVar) {
        alh alhVar2 = alhVar;
        aqo aqoVarA = a();
        if (aqoVarA != null) {
            aiuVar.a(akxVar, aqoVarA);
            aiuVar.a(akxVar, new ajd(aqoVarA, alhVar2 != null ? alhVar2.a().a() : null));
        }
    }

    @Override // com.yandex.mobile.ads.impl.ain
    public final /* synthetic */ void b(View view, alh alhVar) {
        avo<apm> avoVarA = alhVar.a();
        this.a.a((aqo) view, avoVarA);
    }

    public aim(aqo aqoVar, apk apkVar, hg hgVar, aa<?> aaVar) {
        super(aqoVar);
        this.a = new apf(aqoVar.getContext(), this, apkVar, hgVar, aaVar);
    }
}
