package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.AdRequestError;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface NativeAdUnitLoadListener {
    void onNativeAdUnitFailedToLoad(AdRequestError adRequestError);

    void onNativeAdUnitLoaded(NativeAdUnit nativeAdUnit);
}
