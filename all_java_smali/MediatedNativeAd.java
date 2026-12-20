package com.yandex.mobile.ads.mediation.nativeads;

import com.yandex.mobile.ads.nativeads.NativeAdViewBinder;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
interface MediatedNativeAd {
    void bindNativeAd(NativeAdViewBinder nativeAdViewBinder);

    void destroy();

    MediatedNativeAdAssets getMediatedNativeAdAssets();

    void unbindNativeAd(NativeAdViewBinder nativeAdViewBinder);
}
