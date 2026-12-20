package com.applovin.mediation;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public interface MaxRewardedAdListener extends MaxAdListener {
    void onRewardedVideoCompleted(MaxAd maxAd);

    void onRewardedVideoStarted(MaxAd maxAd);

    void onUserRewarded(MaxAd maxAd, MaxReward maxReward);
}
