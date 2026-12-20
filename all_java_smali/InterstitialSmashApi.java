package com.ironsource.mediationsdk.sdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InterstitialSmashApi {
    void initInterstitial(String str, String str2);

    boolean isInterstitialReady();

    void loadInterstitial();

    void setInterstitialManagerListener(InterstitialManagerListener interstitialManagerListener);

    void showInterstitial();
}
