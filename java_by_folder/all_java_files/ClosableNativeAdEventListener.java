package com.yandex.mobile.ads.nativeads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface ClosableNativeAdEventListener extends NativeAdEventListener {

    public static class SimpleClosableNativeAdEventListener extends NativeAdEventListener.SimpleNativeAdEventListener implements ClosableNativeAdEventListener {
        @Override // com.yandex.mobile.ads.nativeads.ClosableNativeAdEventListener
        public void closeNativeAd() {
        }
    }

    void closeNativeAd();
}
