package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b implements cw {
    private WeakReference<e> a;

    b(e eVar) {
        this.a = new WeakReference<>(eVar);
    }

    @Override // com.yandex.mobile.ads.impl.cw
    public final boolean a() {
        e eVar = this.a.get();
        return (eVar == null || fo.d(eVar)) ? false : true;
    }
}
