package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface CustomEventInterstitialListener {
    void onInterstitialClicked();

    void onInterstitialDismissed();

    void onInterstitialImpression();

    void onInterstitialShowFail();

    void onInterstitialShown();

    void onLeaveApplication();
}
