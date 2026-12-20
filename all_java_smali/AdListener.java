package com.facebook.ads;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface AdListener {
    void onAdClicked(Ad ad);

    void onAdLoaded(Ad ad);

    void onError(Ad ad, AdError adError);

    void onLoggingImpression(Ad ad);
}
