package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ait implements aiu {
    private final com.yandex.mobile.ads.nativeads.am a;
    private final com.yandex.mobile.ads.nativeads.f b;
    private final alb c;
    private final fn d = new fn();

    public ait(com.yandex.mobile.ads.nativeads.am amVar, com.yandex.mobile.ads.nativeads.f fVar, alb albVar) {
        this.a = amVar;
        this.b = fVar;
        this.c = albVar;
    }

    @Override // com.yandex.mobile.ads.impl.aiu
    public final void a(akx akxVar, View view) {
        if (view.getTag() == null) {
            view.setTag(fn.a(akxVar.a()));
        }
    }

    @Override // com.yandex.mobile.ads.impl.aiu
    public final void a(akx akxVar, aja ajaVar) {
        alb albVarD = akxVar.d();
        if (albVarD == null) {
            albVarD = this.c;
        }
        this.b.a(akxVar, albVarD, this.a, ajaVar);
    }
}
