package com.yandex.mobile.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface AdEventListener {

    public static class SimpleAdEventListener implements AdEventListener {
        @Override // com.yandex.mobile.ads.AdEventListener
        public void onAdClosed() {
        }

        @Override // com.yandex.mobile.ads.AdEventListener
        public void onAdFailedToLoad(AdRequestError adRequestError) {
        }

        @Override // com.yandex.mobile.ads.AdEventListener
        public void onAdLeftApplication() {
        }

        @Override // com.yandex.mobile.ads.AdEventListener
        public void onAdLoaded() {
        }

        @Override // com.yandex.mobile.ads.AdEventListener
        public void onAdOpened() {
        }
    }

    void onAdClosed();

    void onAdFailedToLoad(AdRequestError adRequestError);

    void onAdLeftApplication();

    void onAdLoaded();

    void onAdOpened();
}
