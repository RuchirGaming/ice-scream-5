package com.yandex.mobile.ads.nativeads;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface NativeAdUnit {
    void bindAdUnit(NativeAdUnitView nativeAdUnitView) throws NativeAdException;

    List<? extends NativeGenericAd> getNativeAds();

    String getSponsored();

    void setAdEventListener(NativeAdEventListener nativeAdEventListener);

    void shouldOpenLinksInApp(boolean z);
}
