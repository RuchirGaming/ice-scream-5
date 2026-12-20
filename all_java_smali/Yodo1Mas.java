package com.yodo1.mas;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.event.Yodo1MasAdEvent;
import com.yodo1.mas.helper.Yodo1MasHelper;
import com.yodo1.mas.helper.model.Yodo1MasAdBuildConfig;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class Yodo1Mas {
    public static final int BannerBottom = 32;
    public static final int BannerHorizontalCenter = 2;
    public static final int BannerLeft = 1;
    public static final int BannerRight = 4;
    public static final int BannerTop = 8;
    public static final int BannerVerticalCenter = 16;
    private static Yodo1Mas helper;

    public interface AdvertListener {
        void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent);

        void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError);

        void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent);
    }

    public static abstract class BannerListener implements AdvertListener {
        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
        }
    }

    public interface InitListener {
        void onMasInitFailed(Yodo1MasError yodo1MasError);

        void onMasInitSuccessful();
    }

    public static abstract class InterstitialListener implements AdvertListener {
        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
        }
    }

    public static abstract class RewardListener implements AdvertListener {
        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
        }

        @Override // com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
        }

        public abstract void onAdvertRewardEarned(Yodo1MasAdEvent yodo1MasAdEvent);
    }

    public static Yodo1Mas getInstance() {
        if (helper == null) {
            synchronized (Yodo1Mas.class) {
                if (helper == null) {
                    helper = new Yodo1Mas();
                }
            }
        }
        return helper;
    }

    public static String getSdkVersion() {
        return Yodo1MasHelper.getSdkVersion();
    }

    public void init(Activity activity, String str) {
        Yodo1MasHelper.getInstance().initSDK(activity, str, null);
    }

    public void init(Activity activity, String str, InitListener initListener) {
        Yodo1MasHelper.getInstance().initSDK(activity, str, initListener);
    }

    public void setGDPR(boolean z) {
        Yodo1MasHelper.getInstance().setGDPR(z);
    }

    public boolean isGDPRUserConsent() {
        return Yodo1MasHelper.getInstance().isGDPRUserConsent();
    }

    public void setCOPPA(boolean z) {
        Yodo1MasHelper.getInstance().setCOPPA(z);
    }

    public boolean isCOPPAAgeRestricted() {
        return Yodo1MasHelper.getInstance().isCOPPAAgeRestricted();
    }

    public void setCCPA(boolean z) {
        Yodo1MasHelper.getInstance().setCCPA(z);
    }

    public boolean isCCPADoNotSell() {
        return Yodo1MasHelper.getInstance().isCCPADoNotSell();
    }

    public void setRewardListener(RewardListener rewardListener) {
        Yodo1MasHelper.getInstance().setRewardListener(rewardListener);
    }

    public void setInterstitialListener(InterstitialListener interstitialListener) {
        Yodo1MasHelper.getInstance().setInterstitialListener(interstitialListener);
    }

    public void setBannerListener(BannerListener bannerListener) {
        Yodo1MasHelper.getInstance().setBannerListener(bannerListener);
    }

    public Activity getCurrentActivity() {
        return Yodo1MasHelper.getInstance().getCurrentActivity();
    }

    public AdvertisingIdClient.Info getAdvertisingId(Context context) {
        return Yodo1MasHelper.getInstance().getAdvertisingId(context);
    }

    public boolean isRewardedAdLoaded() {
        return Yodo1MasHelper.getInstance().isRewardAdvertLoaded();
    }

    public void showRewardedAd(Activity activity) {
        Yodo1MasHelper.getInstance().showRewardAdvert(activity);
    }

    public void showRewardedAd(Activity activity, String str) {
        Yodo1MasHelper.getInstance().showRewardAdvert(activity, str);
    }

    public boolean isInterstitialAdLoaded() {
        return Yodo1MasHelper.getInstance().isInterstitialAdvertLoaded();
    }

    public void showInterstitialAd(Activity activity) {
        Yodo1MasHelper.getInstance().showInterstitialAdvert(activity);
    }

    public void showInterstitialAd(Activity activity, String str) {
        Yodo1MasHelper.getInstance().showInterstitialAdvert(activity, str);
    }

    public boolean isBannerAdLoaded() {
        return Yodo1MasHelper.getInstance().isBannerAdvertLoaded();
    }

    public void showBannerAd(Activity activity) {
        Yodo1MasHelper.getInstance().showBannerAdvert(activity);
    }

    public void showBannerAd(Activity activity, String str) {
        Yodo1MasHelper.getInstance().showBannerAdvert(activity, str);
    }

    public void showBannerAd(Activity activity, int i) {
        Yodo1MasHelper.getInstance().showBannerAdvert(activity, i);
    }

    public void showBannerAd(Activity activity, int i, int i2, int i3) {
        Yodo1MasHelper.getInstance().showBannerAdvert(activity, i, i2, i3);
    }

    public void showBannerAd(Activity activity, String str, int i, int i2, int i3) {
        Yodo1MasHelper.getInstance().showBannerAdvert(activity, str, i, i2, i3);
    }

    public void dismissBannerAd() {
        Yodo1MasHelper.getInstance().dismissBannerAdvert();
    }

    public void dismissBannerAd(boolean z) {
        Yodo1MasHelper.getInstance().dismissBannerAdvert(z);
    }

    public void setAdBuildConfig(Yodo1MasAdBuildConfig yodo1MasAdBuildConfig) {
        Yodo1MasHelper.getInstance().setAdBuildConfig(yodo1MasAdBuildConfig);
    }

    public enum AdType {
        Reward(1),
        Interstitial(2),
        Banner(3);

        private final int value;

        AdType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }
}
