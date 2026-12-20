package com.yandex.mobile.ads.mediation.nativeads;

import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.nativeads.bl;
import com.yandex.mobile.ads.nativeads.bm;
import com.yandex.mobile.ads.nativeads.by;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class p implements bm {
    private final MediatedNativeAd a;
    private final bm b = new by();

    p(MediatedNativeAd mediatedNativeAd) {
        this.a = mediatedNativeAd;
    }

    @Override // com.yandex.mobile.ads.nativeads.bm
    public final bl a(ale aleVar) {
        return new m(this.b.a(aleVar), this.a);
    }
}
