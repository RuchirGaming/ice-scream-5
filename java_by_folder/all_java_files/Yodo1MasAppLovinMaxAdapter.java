package com.yodo1.mas.mediation.applovin;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.yodo1.mas.Yodo1Mas;
import com.yodo1.mas.analytics.Yodo1MasSensorHelper;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.helper.Yodo1MasBanner;
import com.yodo1.mas.helper.Yodo1MasHelper;
import com.yodo1.mas.helper.model.Yodo1MasAdBuildConfig;
import com.yodo1.mas.mediation.Yodo1MasAdapterBase;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yodo1MasAppLovinMaxAdapter extends Yodo1MasAdapterBase {
    private MaxAdView bannerAd;
    private String currBannerUnitId;
    private MaxInterstitialAd interstitialAd;
    private MaxRewardedAd rewardAd;
    private final MaxRewardedAdListener rewardListener = new MaxRewardedAdListener() { // from class: com.yodo1.mas.mediation.applovin.Yodo1MasAppLovinMaxAdapter.1
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onAdLoaded, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            String str2 = "method: onAdLoadFailed, placementId: " + str + ", error: " + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str2);
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Reward);
            Yodo1MasAppLovinMaxAdapter.this.nextReward();
            Yodo1MasAppLovinMaxAdapter.this.loadRewardAdvertDelayed();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            String str = "method: onAdDisplayed, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1001, Yodo1Mas.AdType.Reward, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            String str = "method: onAdDisplayFailed, reward:" + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId() + ", error: " + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_SHOW_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}"), Yodo1Mas.AdType.Reward);
            Yodo1MasAppLovinMaxAdapter.this.nextReward();
            Yodo1MasAppLovinMaxAdapter.this.loadRewardAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            String str = "method: onAdHidden, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1002, Yodo1Mas.AdType.Reward, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
            Yodo1MasAppLovinMaxAdapter.this.loadRewardAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onAdClicked, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoStarted(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onRewardedVideoStarted, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onRewardedVideoCompleted(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onRewardedVideoCompleted, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            String str = "method: onUserRewarded, reward: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(2001, Yodo1Mas.AdType.Reward, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
        }
    };
    private final MaxAdListener interstitialListener = new MaxAdListener() { // from class: com.yodo1.mas.mediation.applovin.Yodo1MasAppLovinMaxAdapter.2
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onAdLoaded, interstitial: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            String str2 = "method: onAdLoadFailed, placementId: " + str + ", error:" + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str2);
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Interstitial);
            Yodo1MasAppLovinMaxAdapter.this.nextInterstitial();
            Yodo1MasAppLovinMaxAdapter.this.loadInterstitialAdvertDelayed();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            String str = "method: onAdDisplayed, interstitial: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1001, Yodo1Mas.AdType.Interstitial, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            String str = "method: onAdDisplayFailed, reward:" + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId() + ", error: " + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_SHOW_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}"), Yodo1Mas.AdType.Interstitial);
            Yodo1MasAppLovinMaxAdapter.this.nextInterstitial();
            Yodo1MasAppLovinMaxAdapter.this.loadInterstitialAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            String str = "method: onAdHidden, interstitial: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1002, Yodo1Mas.AdType.Interstitial, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
            Yodo1MasAppLovinMaxAdapter.this.loadInterstitialAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onAdClicked, interstitial: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
        }
    };
    private final MaxAdViewAdListener bannerListener = new MaxAdViewAdListener() { // from class: com.yodo1.mas.mediation.applovin.Yodo1MasAppLovinMaxAdapter.3
        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            String str = "method: onAdExpanded, banner: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1001, Yodo1Mas.AdType.Banner, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            String str = "method: onAdCollapsed, banner: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(1002, Yodo1Mas.AdType.Banner, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
            Yodo1MasAppLovinMaxAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasAppLovinMaxAdapter.this.loadBannerAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            String str = "method: onAdLoaded, banner: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.LOADED;
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Banner, Yodo1MasSensorHelper.AdResult.SUCCESS);
            Yodo1MasAppLovinMaxAdapter.this.callback(1003, Yodo1Mas.AdType.Banner, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            String str2 = "method: onAdLoadFailed, placementId: " + str + ", error:" + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str2);
            Yodo1MasAppLovinMaxAdapter.this.trackAdRequest(Yodo1Mas.AdType.Banner, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Banner);
            Yodo1MasAppLovinMaxAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasAppLovinMaxAdapter.this.nextBanner();
            Yodo1MasAppLovinMaxAdapter.this.loadBannerAdvertDelayed();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            String str = "method: onAdDisplayFailed, reward:" + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId() + ", error: " + maxError.getAdLoadFailureInfo();
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, str);
            Yodo1MasAppLovinMaxAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_SHOW_FAIL, Yodo1MasAppLovinMaxAdapter.this.TAG + ":{" + str + "}"), Yodo1Mas.AdType.Banner);
            Yodo1MasAppLovinMaxAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasAppLovinMaxAdapter.this.nextBanner();
            Yodo1MasAppLovinMaxAdapter.this.loadBannerAdvert();
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            Log.d(Yodo1MasAppLovinMaxAdapter.this.TAG, "method: onAdClicked, banner: " + maxAd.getNetworkName() + ", placementId: " + maxAd.getAdUnitId());
        }
    };

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getAdvertCode() {
        return "APPLOVIN";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getMediationVersion() {
        return "4.3.0";
    }

    public boolean isMax() {
        return true;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getSDKVersion() {
        return AppLovinSdk.VERSION;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void initSDK(Activity activity, Yodo1MasAdapterBase.Config config, final Yodo1MasAdapterBase.InitCallback initCallback) {
        super.initSDK(activity, config, initCallback);
        if (isInitSDK()) {
            if (initCallback != null) {
                initCallback.onAdapterInitSuccessful(getAdvertCode());
            }
        } else {
            this.init = true;
            if (isMax()) {
                AppLovinSdk.getInstance(this.currentActivity).setMediationProvider("max");
            }
            AppLovinSdk.initializeSdk(this.currentActivity, new AppLovinSdk.SdkInitializationListener() { // from class: com.yodo1.mas.mediation.applovin.-$$Lambda$Yodo1MasAppLovinMaxAdapter$IQzqOR91MbRHyvG81pTy56xEstw
                @Override // com.applovin.sdk.AppLovinSdk.SdkInitializationListener
                public final void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                    this.f$0.lambda$initSDK$0$Yodo1MasAppLovinMaxAdapter(initCallback, appLovinSdkConfiguration);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initSDK$0$Yodo1MasAppLovinMaxAdapter(Yodo1MasAdapterBase.InitCallback initCallback, AppLovinSdkConfiguration appLovinSdkConfiguration) {
        Log.d(this.TAG, "method: onSdkInitialized, configuration: " + appLovinSdkConfiguration.getConsentDialogState());
        updatePrivacy();
        loadRewardAdvert();
        loadInterstitialAdvert();
        loadBannerAdvert();
        if (initCallback != null) {
            initCallback.onAdapterInitSuccessful(getAdvertCode());
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void updatePrivacy() {
        super.updatePrivacy();
        if (this.currentActivity != null) {
            AppLovinPrivacySettings.setHasUserConsent(Yodo1MasHelper.getInstance().isGDPRUserConsent(), this.currentActivity);
            AppLovinPrivacySettings.setIsAgeRestrictedUser(Yodo1MasHelper.getInstance().isCOPPAAgeRestricted(), this.currentActivity);
            AppLovinPrivacySettings.setDoNotSell(Yodo1MasHelper.getInstance().isCCPADoNotSell(), this.currentActivity);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isRewardAdvertLoaded() {
        super.isRewardAdvertLoaded();
        MaxRewardedAd maxRewardedAd = this.rewardAd;
        return maxRewardedAd != null && maxRewardedAd.isReady();
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadRewardAdvert(Activity activity) {
        super.loadRewardAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId rewardAdId = getRewardAdId();
            if (rewardAdId != null && !TextUtils.isEmpty(rewardAdId.adId)) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(rewardAdId.adId, activity);
                this.rewardAd = maxRewardedAd;
                maxRewardedAd.setListener(this.rewardListener);
            }
            if (this.rewardAd != null) {
                Log.d(this.TAG, "method: loadRewardAdvert, loading reward ad...");
                this.rewardAd.loadAd();
            }
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showRewardAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showRewardAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Reward, advertCallback)) {
            Log.d(this.TAG, "method: showRewardAdvert, show reward ad...");
            String string = null;
            if (jSONObject != null && jSONObject.has(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT)) {
                try {
                    string = jSONObject.getString(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (isMax() && !TextUtils.isEmpty(string)) {
                this.rewardAd.showAd(string);
            } else {
                this.rewardAd.showAd();
            }
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissRewardAdvert() {
        super.dismissRewardAdvert();
        MaxRewardedAd maxRewardedAd = this.rewardAd;
        if (maxRewardedAd != null) {
            maxRewardedAd.destroy();
        }
        this.rewardAd = null;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isInterstitialAdvertLoaded() {
        super.isInterstitialAdvertLoaded();
        MaxInterstitialAd maxInterstitialAd = this.interstitialAd;
        return maxInterstitialAd != null && maxInterstitialAd.isReady();
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadInterstitialAdvert(Activity activity) {
        super.loadInterstitialAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId interstitialAdId = getInterstitialAdId();
            if (interstitialAdId != null && !TextUtils.isEmpty(interstitialAdId.adId)) {
                MaxInterstitialAd maxInterstitialAd = new MaxInterstitialAd(interstitialAdId.adId, activity);
                this.interstitialAd = maxInterstitialAd;
                maxInterstitialAd.setListener(this.interstitialListener);
            }
            if (this.interstitialAd != null) {
                Log.d(this.TAG, "method: loadRewardAdvert, loading interstitial ad...");
                this.interstitialAd.loadAd();
            }
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showInterstitialAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showInterstitialAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Interstitial, advertCallback)) {
            Log.d(this.TAG, "method: showInterstitialAdvert, show interstitial ad...");
            String string = null;
            if (jSONObject != null && jSONObject.has(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT)) {
                try {
                    string = jSONObject.getString(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (isMax() && !TextUtils.isEmpty(string)) {
                this.interstitialAd.showAd(string);
            } else {
                this.interstitialAd.showAd();
            }
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissInterstitialAdvert() {
        super.dismissInterstitialAdvert();
        MaxInterstitialAd maxInterstitialAd = this.interstitialAd;
        if (maxInterstitialAd != null) {
            maxInterstitialAd.destroy();
        }
        this.interstitialAd = null;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isBannerAdvertLoaded() {
        super.isBannerAdvertLoaded();
        return (this.bannerAd == null || getBannerAdId() == null || this.bannerState != Yodo1MasAdapterBase.AdvertState.LOADED) ? false : true;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadBannerAdvert(Activity activity) {
        super.loadBannerAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId bannerAdId = getBannerAdId();
            if (bannerAdId != null && !TextUtils.isEmpty(bannerAdId.adId) && (TextUtils.isEmpty(this.currBannerUnitId) || !bannerAdId.adId.equals(this.currBannerUnitId))) {
                MaxAdView maxAdView = new MaxAdView(bannerAdId.adId, activity);
                this.bannerAd = maxAdView;
                maxAdView.setListener(this.bannerListener);
                this.currBannerUnitId = bannerAdId.adId;
            }
            if (this.bannerAd == null || this.bannerState == Yodo1MasAdapterBase.AdvertState.LOADING) {
                return;
            }
            Log.d(this.TAG, "method: loadBannerAdvert, load banner ad...");
            Yodo1MasAdBuildConfig adBuildConfig = Yodo1MasHelper.getInstance().getAdBuildConfig();
            if (adBuildConfig != null && adBuildConfig.isEnableAdaptiveBanner()) {
                Log.d(this.TAG, "method: loadBannerAdvert, isAdaptiveBannerEnable is true");
                this.bannerAd.setLayoutParams(new FrameLayout.LayoutParams(-1, AppLovinSdkUtils.dpToPx(activity, MaxAdFormat.BANNER.getAdaptiveSize(activity).getHeight())));
                this.bannerAd.setExtraParameter("adaptive_banner", "true");
            }
            this.bannerAd.loadAd();
            this.bannerState = Yodo1MasAdapterBase.AdvertState.LOADING;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showBannerAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showBannerAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Banner, advertCallback)) {
            Log.d(this.TAG, "method: showBannerAdvert, show banner ad...");
            String string = null;
            if (jSONObject != null && jSONObject.has(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT)) {
                try {
                    string = jSONObject.getString(Yodo1MasAdapterBase.KEY_ARGUMENT_PLACEMENT);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                this.bannerAd.setPlacement(string);
            }
            Yodo1MasBanner.showBanner(activity, this.bannerAd, jSONObject);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissBannerAdvert(boolean z) {
        super.dismissBannerAdvert(z);
        MaxAdView maxAdView = this.bannerAd;
        if (maxAdView != null) {
            Yodo1MasBanner.removeBanner(maxAdView);
            if (z) {
                this.bannerAd.destroy();
                this.bannerAd = null;
                this.currBannerUnitId = null;
                this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
                loadBannerAdvert();
            }
        }
    }
}
