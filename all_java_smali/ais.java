package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ais implements aiu {
    private final com.yandex.mobile.ads.nativeads.am a;
    private final com.yandex.mobile.ads.nativeads.f b;

    @Override // com.yandex.mobile.ads.impl.aiu
    public final void a(akx akxVar, View view) {
    }

    public ais(com.yandex.mobile.ads.nativeads.am amVar, com.yandex.mobile.ads.nativeads.f fVar) {
        this.a = amVar;
        this.b = fVar;
    }

    @Override // com.yandex.mobile.ads.impl.aiu
    public final void a(akx akxVar, aja ajaVar) {
        this.b.a(akxVar, akxVar.d(), this.a, ajaVar);
    }
}
