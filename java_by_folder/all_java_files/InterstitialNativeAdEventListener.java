package com.yandex.mobile.ads.interstitial.template.listener;

import com.yandex.mobile.ads.impl.n;
import com.yandex.mobile.ads.nativeads.NativeAdEventListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InterstitialNativeAdEventListener implements NativeAdEventListener {
    private final n a;

    public InterstitialNativeAdEventListener(n nVar) {
        this.a = nVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdEventListener
    public void onAdClosed() {
        this.a.a(8, null);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdEventListener
    public void onAdLeftApplication() {
        this.a.a(7, null);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdEventListener
    public void onAdOpened() {
        this.a.a(6, null);
    }

    public void onAdImpressionTracked() {
        this.a.a(16, null);
    }

    public void onAdapterImpressionTracked() {
        this.a.a(17, null);
    }
}
