package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class akw implements akp<alo> {
    private final dq a;
    private final anw b;

    @Override // com.yandex.mobile.ads.impl.akp
    public final /* synthetic */ void a(View view, ali aliVar) {
        alo aloVar = (alo) aliVar;
        this.a.a(aloVar.b());
        this.b.a(view, aloVar);
    }

    akw(dq dqVar, anw anwVar) {
        this.a = dqVar;
        this.b = anwVar;
    }
}
