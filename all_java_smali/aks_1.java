package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aks implements akp<ali> {
    private final dc a;
    private final com.yandex.mobile.ads.nativeads.s b;

    aks(dc dcVar, com.yandex.mobile.ads.nativeads.s sVar) {
        this.a = dcVar;
        this.b = sVar;
    }

    @Override // com.yandex.mobile.ads.impl.akp
    public final void a(View view, ali aliVar) {
        this.b.f();
        this.a.a(kc.b.CLOSE);
    }
}
