package com.yodo1.mas.mediation.mytarget;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.my.target.ads.InterstitialAd;
import com.my.target.ads.MyTargetView;
import com.my.target.ads.Reward;
import com.my.target.ads.RewardedAd;
import com.my.target.common.MyTargetPrivacy;
import com.yodo1.mas.Yodo1Mas;
import com.yodo1.mas.analytics.Yodo1MasSensorHelper;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.helper.Yodo1MasBanner;
import com.yodo1.mas.helper.Yodo1MasHelper;
import com.yodo1.mas.mediation.Yodo1MasAdapterBase;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1MasMyTargetAdapter extends Yodo1MasAdapterBase {
    private MyTargetView bannerAd;
    private String currentBannerId;
    private String currentInterstitialId;
    private String currentRewardId;
    private InterstitialAd interstitialAd;
    private RewardedAd rewardAd;
    private Yodo1MasAdapterBase.AdvertState rewardState = Yodo1MasAdapterBase.AdvertState.NONE;
    private Yodo1MasAdapterBase.AdvertState interstitialState = Yodo1MasAdapterBase.AdvertState.NONE;
    private final RewardedAd.RewardedAdListener rewardListener = new RewardedAd.RewardedAdListener() { // from class: com.yodo1.mas.mediation.mytarget.Yodo1MasMyTargetAdapter.1
        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onLoad(RewardedAd rewardedAd) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onLoad, reward: " + rewardedAd.getAdSource());
            Yodo1MasMyTargetAdapter.this.rewardState = Yodo1MasAdapterBase.AdvertState.LOADED;
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onNoAd(String str, RewardedAd rewardedAd) {
            String str2 = "method: onNoAd, reward: " + rewardedAd.getAdSource() + ", reason: " + str;
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str2);
            Yodo1MasMyTargetAdapter.this.rewardState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Reward, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasMyTargetAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Reward);
            Yodo1MasMyTargetAdapter.this.nextReward();
            Yodo1MasMyTargetAdapter.this.loadRewardAdvertDelayed();
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDisplay(RewardedAd rewardedAd) {
            String str = "method: onDisplay, reward: " + rewardedAd.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.callback(1001, Yodo1Mas.AdType.Reward, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onClick(RewardedAd rewardedAd) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onClick, reward: " + rewardedAd.getAdSource());
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onDismiss(RewardedAd rewardedAd) {
            String str = "method: onDismiss, reward: " + rewardedAd.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.callback(1002, Yodo1Mas.AdType.Reward, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
            Yodo1MasMyTargetAdapter.this.loadRewardAdvert();
        }

        @Override // com.my.target.ads.RewardedAd.RewardedAdListener
        public void onReward(Reward reward, RewardedAd rewardedAd) {
            String str = "method: onReward, reward: " + rewardedAd.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.callback(2001, Yodo1Mas.AdType.Reward, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
        }
    };
    private final InterstitialAd.InterstitialAdListener interstitialListener = new InterstitialAd.InterstitialAdListener() { // from class: com.yodo1.mas.mediation.mytarget.Yodo1MasMyTargetAdapter.2
        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onLoad(InterstitialAd interstitialAd) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onLoad, interstitial: " + interstitialAd.getAdSource());
            Yodo1MasMyTargetAdapter.this.interstitialState = Yodo1MasAdapterBase.AdvertState.LOADED;
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.SUCCESS);
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onNoAd(String str, InterstitialAd interstitialAd) {
            String str2 = "method: onNoAd, interstitial: " + interstitialAd.getAdSource() + ", reason: " + str;
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str2);
            Yodo1MasMyTargetAdapter.this.interstitialState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Interstitial, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasMyTargetAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Interstitial);
            Yodo1MasMyTargetAdapter.this.nextInterstitial();
            Yodo1MasMyTargetAdapter.this.loadInterstitialAdvertDelayed();
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onDisplay(InterstitialAd interstitialAd) {
            String str = "method: onDisplay, interstitial: " + interstitialAd.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.callback(1001, Yodo1Mas.AdType.Interstitial, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onClick(InterstitialAd interstitialAd) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onClick, interstitial: " + interstitialAd.getAdSource());
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onDismiss(InterstitialAd interstitialAd) {
            String str = "method: onDismiss, interstitial: " + interstitialAd.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.callback(1002, Yodo1Mas.AdType.Interstitial, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
            Yodo1MasMyTargetAdapter.this.loadInterstitialAdvert();
        }

        @Override // com.my.target.ads.InterstitialAd.InterstitialAdListener
        public void onVideoCompleted(InterstitialAd interstitialAd) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onVideoCompleted, interstitial: " + interstitialAd.getAdSource());
        }
    };
    private final MyTargetView.MyTargetViewListener bannerListener = new MyTargetView.MyTargetViewListener() { // from class: com.yodo1.mas.mediation.mytarget.Yodo1MasMyTargetAdapter.3
        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onLoad(MyTargetView myTargetView) {
            String str = "method: onLoad, banner: " + myTargetView.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.LOADED;
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Banner, Yodo1MasSensorHelper.AdResult.SUCCESS);
            Yodo1MasMyTargetAdapter.this.callback(1003, Yodo1Mas.AdType.Banner, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onNoAd(String str, MyTargetView myTargetView) {
            String str2 = "method: onNoAd, banner: " + myTargetView.getAdSource() + "reason: " + str;
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str2);
            Yodo1MasMyTargetAdapter.this.trackAdRequest(Yodo1Mas.AdType.Banner, Yodo1MasSensorHelper.AdResult.FAIL);
            Yodo1MasMyTargetAdapter.this.callback(new Yodo1MasError(Yodo1MasError.CODE_ADVERT_LOAD_FAIL, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str2 + "}"), Yodo1Mas.AdType.Banner);
            Yodo1MasMyTargetAdapter.this.nextBanner();
            Yodo1MasMyTargetAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasMyTargetAdapter.this.loadBannerAdvertDelayed();
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onShow(MyTargetView myTargetView) {
            String str = "method: onLoggingImpression, banner: " + myTargetView.getAdSource();
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, str);
            Yodo1MasMyTargetAdapter.this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
            Yodo1MasMyTargetAdapter.this.callback(1001, Yodo1Mas.AdType.Banner, Yodo1MasMyTargetAdapter.this.TAG + ":{" + str + "}");
        }

        @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
        public void onClick(MyTargetView myTargetView) {
            Log.d(Yodo1MasMyTargetAdapter.this.TAG, "method: onClick, banner: " + myTargetView.getAdSource());
        }
    };

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getAdvertCode() {
        return "mytarget";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getMediationVersion() {
        return "4.3.0";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public String getSDKVersion() {
        return "5.11.12";
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void initSDK(Activity activity, Yodo1MasAdapterBase.Config config, Yodo1MasAdapterBase.InitCallback initCallback) {
        super.initSDK(activity, config, initCallback);
        if (!isInitSDK()) {
            this.init = true;
            updatePrivacy();
            loadRewardAdvert();
            loadInterstitialAdvert();
            loadBannerAdvert();
        }
        if (initCallback != null) {
            initCallback.onAdapterInitSuccessful(getAdvertCode());
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void updatePrivacy() {
        super.updatePrivacy();
        setMyTargetPrivacy();
    }

    public static void setMyTargetPrivacy() {
        MyTargetPrivacy.setUserConsent(Yodo1MasHelper.getInstance().isGDPRUserConsent());
        MyTargetPrivacy.setCcpaUserConsent(!Yodo1MasHelper.getInstance().isCCPADoNotSell());
        MyTargetPrivacy.setUserAgeRestricted(Yodo1MasHelper.getInstance().isCOPPAAgeRestricted());
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isRewardAdvertLoaded() {
        super.isRewardAdvertLoaded();
        return this.rewardAd != null && this.rewardState == Yodo1MasAdapterBase.AdvertState.LOADED;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadRewardAdvert(Activity activity) {
        super.loadRewardAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId rewardAdId = getRewardAdId();
            if (rewardAdId != null && !TextUtils.isEmpty(rewardAdId.adId) && (this.rewardAd == null || !rewardAdId.adId.equals(this.currentRewardId))) {
                RewardedAd rewardedAd = new RewardedAd(Integer.parseInt(rewardAdId.adId), activity);
                this.rewardAd = rewardedAd;
                rewardedAd.setListener(this.rewardListener);
                this.currentRewardId = rewardAdId.adId;
            }
            if (this.rewardAd == null || this.rewardState == Yodo1MasAdapterBase.AdvertState.LOADING) {
                return;
            }
            Log.d(this.TAG, "method: loadRewardAdvert, loading reward ad...");
            this.rewardAd.load();
            this.rewardState = Yodo1MasAdapterBase.AdvertState.LOADING;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showRewardAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showRewardAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Reward, advertCallback)) {
            Log.d(this.TAG, "method: showRewardAdvert, show reward ad...");
            this.rewardAd.show();
            this.rewardState = Yodo1MasAdapterBase.AdvertState.NONE;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissRewardAdvert() {
        super.dismissRewardAdvert();
        RewardedAd rewardedAd = this.rewardAd;
        if (rewardedAd != null) {
            rewardedAd.dismiss();
        }
        this.rewardAd = null;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isInterstitialAdvertLoaded() {
        super.isInterstitialAdvertLoaded();
        return this.interstitialAd != null && this.interstitialState == Yodo1MasAdapterBase.AdvertState.LOADED;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadInterstitialAdvert(Activity activity) {
        super.loadInterstitialAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId interstitialAdId = getInterstitialAdId();
            if (interstitialAdId != null && !TextUtils.isEmpty(interstitialAdId.adId) && (this.interstitialAd == null || !interstitialAdId.adId.equals(this.currentInterstitialId))) {
                InterstitialAd interstitialAd = new InterstitialAd(Integer.parseInt(interstitialAdId.adId), activity);
                this.interstitialAd = interstitialAd;
                interstitialAd.setListener(this.interstitialListener);
                this.currentInterstitialId = interstitialAdId.adId;
            }
            if (this.interstitialAd == null || this.interstitialState == Yodo1MasAdapterBase.AdvertState.LOADING) {
                return;
            }
            Log.d(this.TAG, "method: loadInterstitialAdvert, loading interstitial ad...");
            this.interstitialAd.load();
            this.interstitialState = Yodo1MasAdapterBase.AdvertState.LOADING;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void showInterstitialAdvert(Activity activity, JSONObject jSONObject, Yodo1MasAdapterBase.AdvertCallback advertCallback) {
        super.showInterstitialAdvert(activity, jSONObject, advertCallback);
        if (isCanShow(Yodo1Mas.AdType.Interstitial, advertCallback)) {
            Log.d(this.TAG, "method: showInterstitialAdvert, show interstitial ad...");
            this.interstitialAd.show();
            this.interstitialState = Yodo1MasAdapterBase.AdvertState.NONE;
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void dismissInterstitialAdvert() {
        super.dismissInterstitialAdvert();
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.dismiss();
        }
        this.interstitialAd = null;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public boolean isBannerAdvertLoaded() {
        super.isBannerAdvertLoaded();
        return this.bannerAd != null && this.bannerState == Yodo1MasAdapterBase.AdvertState.LOADED;
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase
    public void loadBannerAdvert(Activity activity) {
        super.loadBannerAdvert(activity);
        if (isInitSDK()) {
            Yodo1MasAdapterBase.AdId bannerAdId = getBannerAdId();
            if (this.bannerAd == null) {
                MyTargetView myTargetView = new MyTargetView(activity);
                this.bannerAd = myTargetView;
                myTargetView.setListener(this.bannerListener);
            }
            if (bannerAdId != null && !TextUtils.isEmpty(bannerAdId.adId) && !bannerAdId.adId.equals(this.currentBannerId)) {
                this.bannerAd.setSlotId(Integer.parseInt(bannerAdId.adId));
                this.currentBannerId = bannerAdId.adId;
            }
            if (this.bannerAd == null || this.bannerState == Yodo1MasAdapterBase.AdvertState.LOADING) {
                return;
            }
            Log.d(this.TAG, "method: loadBannerAdvert, loading banner ad...");
            this.bannerAd.load();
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
        MyTargetView myTargetView = this.bannerAd;
        if (myTargetView != null) {
            Yodo1MasBanner.removeBanner(myTargetView);
            if (z) {
                this.bannerAd.destroy();
                this.bannerAd = null;
                this.bannerState = Yodo1MasAdapterBase.AdvertState.NONE;
                loadBannerAdvert();
            }
        }
    }

    @Override // com.yodo1.mas.mediation.Yodo1MasAdapterBase, com.yodo1.mas.mediation.Yodo1MasAdapterLifecycle
    public void onActivityDestroy(Activity activity) {
        super.onActivityDestroy(activity);
        MyTargetView myTargetView = this.bannerAd;
        if (myTargetView != null) {
            myTargetView.destroy();
            this.bannerAd = null;
        }
    }
}
