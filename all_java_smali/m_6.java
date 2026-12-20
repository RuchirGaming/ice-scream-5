package com.yandex.mobile.ads.mediation.nativeads;

import com.yandex.mobile.ads.nativeads.NativeAdViewBinder;
import com.yandex.mobile.ads.nativeads.am;
import com.yandex.mobile.ads.nativeads.bl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class m implements bl {
    private final bl a;
    private final MediatedNativeAd b;

    m(bl blVar, MediatedNativeAd mediatedNativeAd) {
        this.a = blVar;
        this.b = mediatedNativeAd;
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar) {
        this.a.a(amVar);
        NativeAdViewBinder nativeAdViewBinderB = amVar.b();
        if (nativeAdViewBinderB != null) {
            this.b.unbindNativeAd(nativeAdViewBinderB);
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a(am amVar, com.yandex.mobile.ads.nativeads.f fVar) {
        this.a.a(amVar, fVar);
        NativeAdViewBinder nativeAdViewBinderB = amVar.b();
        if (nativeAdViewBinderB != null) {
            this.b.bindNativeAd(nativeAdViewBinderB);
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.bl
    public final void a() {
        this.a.a();
    }
}
