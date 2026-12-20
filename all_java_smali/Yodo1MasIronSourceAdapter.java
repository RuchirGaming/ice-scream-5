package com.yodo1.mas.mediation.ironsource;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaDataConstants;
import com.ironsource.mediationsdk.sdk.BannerListener;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener;
import com.yodo1.mas.Yodo1Mas;
import com.yodo1.mas.analytics.Yodo1MasSensorHelper;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.helper.Yodo1MasBanner;
import com.yodo1.mas.helper.Yodo1MasHelper;
import com.yodo1.mas.mediation.Yodo1MasAdapterBase;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1MasIronSourceAdapter extends Yodo1MasAdapterBase {
    private IronSourceBannerLayout bannerAd;
    private final ISDemandOnlyRewardedVideoListener rewardListener = new ISDemandOnlyRewardedVideoListener() { // from class: com.yodo1.mas.mediation.ironsource.Yodo1MasIronSourceAdapter.1
        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadSuccess(String str) {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onRewardedVideoAdLoadSuccess, placementId: " + str);
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
            String str2 = "method: onRewardedVideoAdLoadFailed, placementId: " + str + ", error: " + ironSourceError.toString();
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasIronSourceAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Reward);
            Yodo1MasIronSourceAdapter.this.nextReward();
            Yodo1MasIronSourceAdapter.this.loadRewardAdvertDelayed();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdOpened(String str) {
            String str2 = "method: onRewardedVideoAdOpened, placementId: " + str;
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(1001, Yodo1Mas.AdType.Reward, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}");
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClosed(String str) {
            String str2 = "method: onRewardedVideoAdClosed, placementId: " + str;
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(1002, Yodo1Mas.AdType.Reward, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}");
            Yodo1MasIronSourceAdapter.this.loadRewardAdvert();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
            String str2 = "method: onRewardedVideoAdShowFailed, placementId: " + str + ", error: " + ironSourceError.toString();
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_SHOW_FAIL, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Reward);
            Yodo1MasIronSourceAdapter.this.nextReward();
            Yodo1MasIronSourceAdapter.this.loadRewardAdvert();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdClicked(String str) {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onRewardedVideoAdClicked, placementId: " + str);
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
        public void onRewardedVideoAdRewarded(String str) {
            String str2 = "method: onRewardedVideoAdRewarded, placementId: " + str;
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(2001, Yodo1Mas.AdType.Reward, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}");
        }
    };
    private final ISDemandOnlyInterstitialListener interstitialListener = new ISDemandOnlyInterstitialListener() { // from class: com.yodo1.mas.mediation.ironsource.Yodo1MasIronSourceAdapter.2
        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdReady(String str) {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onInterstitialAdReady, placementId: " + str);
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
            String str2 = "method: onInterstitialAdLoadFailed, placementId: " + str + ", error: " + ironSourceError.toString();
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasIronSourceAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Interstitial);
            Yodo1MasIronSourceAdapter.this.nextInterstitial();
            Yodo1MasIronSourceAdapter.this.loadInterstitialAdvertDelayed();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdOpened(String str) {
            String str2 = "method: onInterstitialAdOpened, placementId: " + str;
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(1001, Yodo1Mas.AdType.Interstitial, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}");
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClosed(String str) {
            String str2 = "method: onInterstitialAdClosed, placementId: " + str;
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(1002, Yodo1Mas.AdType.Interstitial, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}");
            Yodo1MasIronSourceAdapter.this.loadInterstitialAdvert();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
            String str2 = "method: onInterstitialAdShowFailed, placementId: " + str + ", error: " + ironSourceError.toString();
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str2);
            Yodo1MasIronSourceAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Interstitial);
            Yodo1MasIronSourceAdapter.this.nextInterstitial();
            Yodo1MasIronSourceAdapter.this.loadInterstitialAdvert();
        }

        @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyInterstitialListener
        public void onInterstitialAdClicked(String str) {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onInterstitialAdClicked, placementId: " + str);
        }
    };
    private final BannerListener bannerListener = new BannerListener() { // from class: com.yodo1.mas.mediation.ironsource.Yodo1MasIronSourceAdapter.3
        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdLoaded() {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onBannerAdLoaded");
            Yodo1MasIronSourceAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.LOADED;
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Banner, Yodo1MasSensorHelper.AdResult.SUCCESS);
            Yodo1MasIronSourceAdapter.this.callback(1003, Yodo1Mas.AdType.Banner, Yodo1MasIronSourceAdapter.this.TAG + ":{method: onBannerAdLoaded}");
        }

        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
            String str = "method: onBannerAdLoadFailed, error:" + ironSourceError.toString();
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, str);
            Yodo1MasIronSourceAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasIronSourceAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasIronSourceAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasIronSourceAdapter.this.TAG + ":{" + str + "}"), Yodo1Mas.AdType.Banner);
            Yodo1MasIronSourceAdapter.this.nextBanner();
            Yodo1MasIronSourceAdapter.this.loadBannerAdvertDelayed();
        }

        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdClicked() {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onBannerAdClicked");
        }

        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdScreenPresented() {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onBannerAdScreenPresented");
            Yodo1MasIronSourceAdapter.this.callback(1001, Yodo1Mas.AdType.Banner, Yodo1MasIronSourceAdapter.this.TAG + ":{method: onBannerAdScreenPresented}");
        }

        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdScreenDismissed() {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onBannerAdScreenDismissed");
            Yodo1MasIronSourceAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasIronSourceAdapter.this.callback(1002, Yodo1Mas.AdType.Banner, Yodo1MasIronSourceAdapter.this.TAG + ":{method: onBannerAdScreenDismissed}");
            Yodo1MasIronSourceAdapter.this.loadBannerAdvert();
        }

        @Override // com.ironsource.mediationsdk.sdk.BannerListener
        public void onBannerAdLeftApplication() {
            Log.d(Yodo1MasIronSourceAdapter.this.TAG, "method: onBannerAdLeftApplication");
        }
    };

    static /* synthetic */ void lambda$initSDK$0(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getAdvertCode() {
        return "ironsource";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getMediationVersion() {
        return "4.3.0";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getSDKVersion() {
        return "7.1.5.1";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void initSDK(Activity activity, Yodo1MasAdapterBase.Config config, Yodo1MasAdapterBase.InitCallback initCallback) {
        super.initSDK(activity, config, initCallback);
        if (isInitSDK()) {
            if (initCallback != null) {
                initCallback.onAdapterInitSuccessful(getAdvertCode());
                return;
            }
            return;
        }
        this.init = true;
        IronSource.setISDemandOnlyRewardedVideoListener(this.rewardListener);
        IronSource.setISDemandOnlyInterstitialListener(this.interstitialListener);
        if (Yodo1MasHelper.getInstance().isDebug()) {
            IronSource.setLogListener(new LogListener() { // from class: com.yodo1.mas.mediation.ironsource.-$$Lambda$Yodo1MasIronSourceAdapter$IiWAqT2Keif3WXWmNai__Cowy2U
                @Override // com.ironsource.mediationsdk.logger.LogListener
                public final void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i) {
                    Yodo1MasIronSourceAdapter.lambda$initSDK$0(ironSourceTag, str, i);
                }
            });
            IronSource.setAdaptersDebug(true);
        }
        if (TextUtils.isEmpty(config.appId)) {
            if (initCallback != null) {
                initCallback.onAdapterInitFailed(getAdvertCode(), new Yodo1MasError(Yodo1MasError.CODE_ADVERT_UNINITIALIZED, "config.appId is null"));
                return;
            }
            return;
        }
        IronSource.initISDemandOnly(activity, config.appId, IronSource.AD_UNIT.REWARDED_VIDEO, IronSource.AD_UNIT.INTERSTITIAL, IronSource.AD_UNIT.BANNER);
        if (Yodo1MasHelper.getInstance().isDebug()) {
            IntegrationHelper.validateIntegration(activity);
        }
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
        setIronSourcePrivacy();
    }

    private static void setIronSourcePrivacy() {
        IronSource.setConsent(Yodo1MasHelper.getInstance().isGDPRUserConsent());
        IronSource.setMetaData(MetaDataConstants.META_DATA_CCPA_KEY, Boolean.toString(Yodo1MasHelper.getInstance().isCCPADoNotSell()));
        IronSource.setMetaData(MetaDataConstants.META_DATA_COPPA_KEY, Boolean.toString(Yodo1MasHelper.getInstance().isCOPPAAgeRestricted()));
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase, com.yodo1.mas.mediation.Yodo1MasAdapterLifecycle
    public void onActivityResume(Activity activity) {
        super.onActivityResume(activity);
        if (isInitSDK()) {
            IronSource.onResume(activity);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase, com.yodo1.mas.mediation.Yodo1MasAdapterLifecycle
    public void onActivityPause(Activity activity) {
        super.onActivityPause(activity);
        if (isInitSDK()) {
            IronSource.onPause(activity);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isRewardAdvertLoaded() {
        super.isRewardAdvertLoaded();
        Yodo1MasAdapterBase.AdId rewardAdId = getRewardAdId();
        return (rewardAdId == null || TextUtils.isEmpty(rewardAdId.adId) || !IronSource.isISDemandOnlyRewardedVideoAvailable(rewardAdId.adId)) ? false : true;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadRewardAdvert(Activity activity) {
        Yodo1MasAdapterBase.AdId rewardAdId;
        super.loadRewardAdvert(activity);
        if (!isInitSDK() || (rewardAdId = getRewardAdId()) == null || TextUtils.isEmpty(rewardAdId.adId)) {
            return;
        }
        Log.d(this.TAG, "method: loadRewardAdvert, loading reward ad...");
        IronSource.loadISDemandOnlyRewardedVideo(rewardAdId.adId);
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showRewardAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showRewardAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Reward, advertCallback)) {
            Log.d(this.TAG, "method: showRewardAdvert, show reward ad...");
            IronSource.showISDemandOnlyRewardedVideo(getRewardAdId().adId);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isInterstitialAdvertLoaded() {
        super.isInterstitialAdvertLoaded();
        Yodo1MasAdapterBase.AdId interstitialAdId = getInterstitialAdId();
        return (interstitialAdId == null || TextUtils.isEmpty(interstitialAdId.adId) || !IronSource.isISDemandOnlyInterstitialReady(interstitialAdId.adId)) ? false : true;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadInterstitialAdvert(Activity activity) {
        Yodo1MasAdapterBase.AdId interstitialAdId;
        super.loadInterstitialAdvert(activity);
        if (!isInitSDK() || (interstitialAdId = getInterstitialAdId()) == null || TextUtils.isEmpty(interstitialAdId.adId)) {
            return;
        }
        Log.d(this.TAG, "method: loadInterstitialAdvert, load interstitial ad...");
        IronSource.loadISDemandOnlyInterstitial(interstitialAdId.adId);
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showInterstitialAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showInterstitialAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Interstitial, advertCallback)) {
            Log.d(this.TAG, "method: showInterstitialAdvert, show interstitial ad...");
            IronSource.showISDemandOnlyInterstitial(getInterstitialAdId().adId);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isBannerAdvertLoaded() {
        super.isBannerAdvertLoaded();
        Yodo1MasAdapterBase.AdId bannerAdId = getBannerAdId();
        return (this.bannerAd == null || bannerAdId == null || TextUtils.isEmpty(bannerAdId.adId) || this.bannerState != Yodo1MasAdapterBase.AdvertState.LOADED) ? false : true;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadBannerAdvert(Activity activity) {
        super.loadBannerAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId bannerAdId = getBannerAdId();
            if (bannerAdId != null && !TextUtils.isEmpty(bannerAdId.adId) && (this.bannerAd == null || !bannerAdId.adId.equals(this.bannerAd.getPlacementName()))) {
                IronSourceBannerLayout ironSourceBannerLayout = new IronSourceBannerLayout(activity, ISBannerSize.BANNER);
                this.bannerAd = ironSourceBannerLayout;
                ironSourceBannerLayout.setBannerListener(this.bannerListener);
                this.bannerAd.setPlacementName(bannerAdId.adId);
            }
            if (this.bannerAd == null || this.bannerState == Yodo1MasAdapterBase.AdvertState.LOADING) {
                return;
            }
            Log.d(this.TAG, "method: loadBannerAdvert, loading banner ad...");
            IronSource.loadBanner(this.bannerAd);
            this.bannerState = Yodo1MasAdapterBase.AdvertState.LOADING;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showBannerAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showBannerAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Banner, advertCallback)) {
            Log.d(this.TAG, "method: showBannerAdvert, show banner ad...");
            Yodo1MasBanner.showBanner(activity, this.bannerAd, jSONObject);
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissBannerAdvert(boolean z) {
        super.dismissBannerAdvert(z);
        IronSourceBannerLayout ironSourceBannerLayout = this.bannerAd;
        if (ironSourceBannerLayout != null) {
            Yodo1MasBanner.removeBanner(ironSourceBannerLayout);
            if (z) {
                IronSource.destroyBanner(this.bannerAd);
                this.bannerAd = null;
                this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
                loadBannerAdvert();
            }
        }
    }
}
