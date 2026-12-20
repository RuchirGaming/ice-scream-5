package com.yodo1.mas.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public interface InterstitialCallback {
    void onInterstitialClicked();

    void onInterstitialClosed();

    void onInterstitialShowFailed(AdErrorCode adErrorCode);

    void onInterstitialShowSucceeded();
}
