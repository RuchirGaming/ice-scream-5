package com.ironsource.adapters.pangle;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConfig;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class PangleAdapter extends AbstractAdapter {
    private static final String APP_ID = "appID";
    private static final String GitHash = "cff23fa2a";
    private static final String META_DATA_COPPA_ADULT_VALUE = "0";
    private static final String META_DATA_COPPA_CHILD_VALUE = "1";
    private static final String META_DATA_COPPA_KEY = "Pangle_COPPA";
    private static final String PLACEMENT_ID = "slotID";
    private static final String VERSION = "4.3.1";
    private static AtomicBoolean mDidCallInitSDK = new AtomicBoolean(false);
    private static TTAdConfig.Builder mTTAConfigBuilder = new TTAdConfig.Builder();
    private static TTAdNative mTTAdNative;
    private final int PANGLE_NO_FILL_ERROR;
    private ConcurrentHashMap<String, Boolean> mInterstitialAdsAvailability;
    private ConcurrentHashMap<String, TTNativeExpressAd> mPlacementIdToBannerAd;
    private ConcurrentHashMap<String, IronSourceBannerLayout> mPlacementIdToBannerLayout;
    private ConcurrentHashMap<String, BannerSmashListener> mPlacementIdToBannerSmashListener;
    private ConcurrentHashMap<String, TTFullScreenVideoAd> mPlacementIdToInterstitialAd;
    private ConcurrentHashMap<String, InterstitialSmashListener> mPlacementIdToInterstitialSmashListener;
    private ConcurrentHashMap<String, TTRewardVideoAd> mPlacementIdToRewardedVideoAd;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mPlacementIdToRewardedVideoSmashListener;
    private ConcurrentHashMap<String, Boolean> mRewardedVideoAdsAvailability;

    private interface ResultListener {
        void onFail(IronSourceError ironSourceError);

        void onSuccess();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.1";
    }

    public static PangleAdapter startAdapter(String str) {
        return new PangleAdapter(str);
    }

    private PangleAdapter(String str) {
        super(str);
        this.PANGLE_NO_FILL_ERROR = 20001;
        IronLog.INTERNAL.verbose("");
        this.mPlacementIdToRewardedVideoSmashListener = new ConcurrentHashMap<>();
        this.mPlacementIdToRewardedVideoAd = new ConcurrentHashMap<>();
        this.mRewardedVideoAdsAvailability = new ConcurrentHashMap<>();
        this.mPlacementIdToInterstitialSmashListener = new ConcurrentHashMap<>();
        this.mPlacementIdToInterstitialAd = new ConcurrentHashMap<>();
        this.mInterstitialAdsAvailability = new ConcurrentHashMap<>();
        this.mPlacementIdToBannerSmashListener = new ConcurrentHashMap<>();
        this.mPlacementIdToBannerLayout = new ConcurrentHashMap<>();
        this.mPlacementIdToBannerAd = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        return new IntegrationData("Pangle", "4.3.1");
    }

    public static String getAdapterSDKVersion() {
        return TTAdSdk.getAdManager() != null ? TTAdSdk.getAdManager().getSDKVersion() : "Pangle sdk was not initiated yet";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return TTAdSdk.getAdManager().getSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        String str2 = list.get(0);
        IronLog.ADAPTER_API.verbose("key = " + str + ", value = " + str2);
        if (isValidCOPPAMetaData(str, str2)) {
            setCOPPAValue(str2);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        IronLog.ADAPTER_API.verbose("consent = " + z);
        mTTAConfigBuilder.setGDPR(z ? 1 : 0);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initRewardedVideoForBidding(String str, String str2, JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.INTERNAL.verbose("");
        initRewardedVideo(jSONObject, rewardedVideoSmashListener, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.1
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                rewardedVideoSmashListener.onRewardedVideoInitSuccess();
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.INTERNAL.verbose("");
        initRewardedVideo(jSONObject, rewardedVideoSmashListener, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.2
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                PangleAdapter.this.fetchRewardedVideoForAutomaticLoad(jSONObject, rewardedVideoSmashListener);
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        });
    }

    private void initRewardedVideo(final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener, final ResultListener resultListener) {
        validateParams(jSONObject, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.3
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                final String strOptString = jSONObject.optString("appID");
                String strOptString2 = jSONObject.optString(PangleAdapter.PLACEMENT_ID);
                IronLog.ADAPTER_API.verbose("placementId = " + strOptString2);
                PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.put(strOptString2, rewardedVideoSmashListener);
                PangleAdapter.this.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PangleAdapter.this.initSDK(strOptString);
                        resultListener.onSuccess();
                    }
                });
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                resultListener.onFail(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        loadRewardedVideo(jSONObject, false, rewardedVideoSmashListener, null, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.4
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadRewardedVideoForBidding(JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener, String str) {
        loadRewardedVideo(jSONObject, true, rewardedVideoSmashListener, str, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.5
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(ironSourceError);
            }
        });
    }

    private void loadRewardedVideo(final JSONObject jSONObject, final boolean z, RewardedVideoSmashListener rewardedVideoSmashListener, final String str, final ResultListener resultListener) {
        validateParams(jSONObject, IronSourceConstants.REWARDED_VIDEO_AD_UNIT, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.6
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                final String strOptString = jSONObject.optString(PangleAdapter.PLACEMENT_ID);
                IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
                PangleAdapter.this.mRewardedVideoAdsAvailability.put(strOptString, false);
                PangleAdapter.this.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PangleAdapter.mTTAdNative.loadRewardVideoAd(PangleAdapter.this.createAdSlot(strOptString, z, false, str), PangleAdapter.this.new RewardedVideoAdLoadListener(strOptString));
                        resultListener.onSuccess();
                    }
                });
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                resultListener.onFail(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        final String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (isRewardedVideoAvailable(jSONObject)) {
            final TTRewardVideoAd tTRewardVideoAd = this.mPlacementIdToRewardedVideoAd.get(strOptString);
            this.mRewardedVideoAdsAvailability.put(strOptString, false);
            postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.7
                @Override // java.lang.Runnable
                public void run() {
                    tTRewardVideoAd.setRewardAdInteractionListener(PangleAdapter.this.new RewardedVideoAdInteractionListener(strOptString));
                    tTRewardVideoAd.showRewardVideoAd(ContextProvider.getInstance().getCurrentActiveActivity());
                }
            });
        } else {
            IronLog.INTERNAL.error("show failed - no ad for placement");
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, getProviderName() + " - show failed no ad found"));
        }
        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        return this.mRewardedVideoAdsAvailability.containsKey(strOptString) && this.mRewardedVideoAdsAvailability.get(strOptString).booleanValue();
    }

    private class RewardedVideoAdLoadListener implements TTAdNative.RewardVideoAdListener {
        private String mPlacementId;

        RewardedVideoAdLoadListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i, String str) {
            String str2 = "load failed for placementId = " + this.mPlacementId + ", error code = " + i + ", message = " + str;
            IronLog.ADAPTER_CALLBACK.verbose(str2);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            if (i == 20001) {
                i = IronSourceError.ERROR_RV_LOAD_NO_FILL;
            }
            rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(i, str2));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoAdLoad(TTRewardVideoAd tTRewardVideoAd) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            if (tTRewardVideoAd != null) {
                PangleAdapter.this.mPlacementIdToRewardedVideoAd.put(this.mPlacementId, tTRewardVideoAd);
                PangleAdapter.this.mRewardedVideoAdsAvailability.put(this.mPlacementId, true);
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
            } else {
                IronLog.ADAPTER_CALLBACK.verbose("load failed - ad is null");
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, PangleAdapter.this.getProviderName(), "load failed - ad is null"));
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.RewardVideoAdListener
        public void onRewardVideoCached() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
        }
    }

    private class RewardedVideoAdInteractionListener implements TTRewardVideoAd.RewardAdInteractionListener {
        private String mPlacementId;

        RewardedVideoAdInteractionListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdShow() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                rewardedVideoSmashListener.onRewardedVideoAdOpened();
                rewardedVideoSmashListener.onRewardedVideoAdStarted();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdVideoBarClick() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                rewardedVideoSmashListener.onRewardedVideoAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onAdClose() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                rewardedVideoSmashListener.onRewardedVideoAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoComplete() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                rewardedVideoSmashListener.onRewardedVideoAdEnded();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onVideoError() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
            if (rewardedVideoSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, PangleAdapter.this.getProviderName() + " video error"));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onRewardVerify(boolean z, int i, String str) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            IronLog.ADAPTER_CALLBACK.verbose("rewardVerify = " + z);
            IronLog.ADAPTER_CALLBACK.verbose("rewardAmount = " + i);
            IronLog.ADAPTER_CALLBACK.verbose("rewardName = " + str);
            if (z) {
                RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) PangleAdapter.this.mPlacementIdToRewardedVideoSmashListener.get(this.mPlacementId);
                if (rewardedVideoSmashListener == null) {
                    IronLog.INTERNAL.verbose("listener is null");
                } else {
                    rewardedVideoSmashListener.onRewardedVideoAdRewarded();
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTRewardVideoAd.RewardAdInteractionListener
        public void onSkippedVideo() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.INTERNAL.verbose("");
        initInterstitial(str, str2, jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        IronLog.INTERNAL.verbose("");
        initInterstitial(jSONObject, interstitialSmashListener, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.8
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                interstitialSmashListener.onInterstitialInitSuccess();
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                interstitialSmashListener.onInterstitialInitFailed(ironSourceError);
            }
        });
    }

    private void initInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener, final ResultListener resultListener) {
        validateParams(jSONObject, "Interstitial", new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.9
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                final String strOptString = jSONObject.optString("appID");
                String strOptString2 = jSONObject.optString(PangleAdapter.PLACEMENT_ID);
                IronLog.ADAPTER_API.verbose("placementId = " + strOptString2);
                PangleAdapter.this.mPlacementIdToInterstitialSmashListener.put(strOptString2, interstitialSmashListener);
                PangleAdapter.this.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PangleAdapter.this.initSDK(strOptString);
                        resultListener.onSuccess();
                    }
                });
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                resultListener.onFail(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadInterstitialForBidding(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String str) {
        loadInterstitialInternal(jSONObject.optString(PLACEMENT_ID), true, interstitialSmashListener, str);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        loadInterstitialInternal(jSONObject.optString(PLACEMENT_ID), false, interstitialSmashListener, null);
    }

    private void loadInterstitialInternal(final String str, final boolean z, InterstitialSmashListener interstitialSmashListener, final String str2) {
        if (TextUtils.isEmpty(str)) {
            IronLog.INTERNAL.error("error - missing param = slotID");
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " - placement id is empty"));
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + str);
        this.mInterstitialAdsAvailability.put(str, false);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.10
            @Override // java.lang.Runnable
            public void run() {
                PangleAdapter.mTTAdNative.loadFullScreenVideoAd(PangleAdapter.this.createAdSlot(str, z, false, str2), PangleAdapter.this.new InterstitialAdLoadListener(str));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        final String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (isInterstitialReady(jSONObject)) {
            final TTFullScreenVideoAd tTFullScreenVideoAd = this.mPlacementIdToInterstitialAd.get(strOptString);
            this.mInterstitialAdsAvailability.put(strOptString, false);
            postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.11
                @Override // java.lang.Runnable
                public void run() {
                    tTFullScreenVideoAd.setFullScreenVideoAdInteractionListener(PangleAdapter.this.new InterstitialAdInteractionListener(strOptString));
                    tTFullScreenVideoAd.showFullScreenVideoAd(ContextProvider.getInstance().getCurrentActiveActivity());
                }
            });
        } else {
            IronLog.INTERNAL.error("show failed - no ad found for placement");
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", getProviderName() + " - show failed no ad found"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        return this.mInterstitialAdsAvailability.containsKey(strOptString) && this.mInterstitialAdsAvailability.get(strOptString).booleanValue();
    }

    private class InterstitialAdLoadListener implements TTAdNative.FullScreenVideoAdListener {
        private String mPlacementId;

        InterstitialAdLoadListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i, String str) {
            String str2 = "load failed for placementId = " + this.mPlacementId + ", error code = " + i + ", message = " + str;
            IronLog.ADAPTER_CALLBACK.verbose(str2);
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) PangleAdapter.this.mPlacementIdToInterstitialSmashListener.get(this.mPlacementId);
            if (interstitialSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            if (i == 20001) {
                i = IronSourceError.ERROR_IS_LOAD_NO_FILL;
            }
            interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(i, str2));
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onFullScreenVideoAdLoad(TTFullScreenVideoAd tTFullScreenVideoAd) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) PangleAdapter.this.mPlacementIdToInterstitialSmashListener.get(this.mPlacementId);
            if (interstitialSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                if (tTFullScreenVideoAd != null) {
                    PangleAdapter.this.mPlacementIdToInterstitialAd.put(this.mPlacementId, tTFullScreenVideoAd);
                    PangleAdapter.this.mInterstitialAdsAvailability.put(this.mPlacementId, true);
                    interstitialSmashListener.onInterstitialAdReady();
                    return;
                }
                interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Interstitial", PangleAdapter.this.getProviderName(), "load failed - ad is null"));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.FullScreenVideoAdListener
        public void onFullScreenVideoCached() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
        }
    }

    private class InterstitialAdInteractionListener implements TTFullScreenVideoAd.FullScreenVideoAdInteractionListener {
        private String mPlacementId;

        InterstitialAdInteractionListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdShow() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) PangleAdapter.this.mPlacementIdToInterstitialSmashListener.get(this.mPlacementId);
            if (interstitialSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                interstitialSmashListener.onInterstitialAdOpened();
                interstitialSmashListener.onInterstitialAdShowSucceeded();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdVideoBarClick() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) PangleAdapter.this.mPlacementIdToInterstitialSmashListener.get(this.mPlacementId);
            if (interstitialSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                interstitialSmashListener.onInterstitialAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onAdClose() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) PangleAdapter.this.mPlacementIdToInterstitialSmashListener.get(this.mPlacementId);
            if (interstitialSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                interstitialSmashListener.onInterstitialAdClosed();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onVideoComplete() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
        }

        @Override // com.bytedance.sdk.openadsdk.TTFullScreenVideoAd.FullScreenVideoAdInteractionListener
        public void onSkippedVideo() {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initBannerForBidding(String str, String str2, final JSONObject jSONObject, final BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        validateParams(jSONObject, IronSourceConstants.BANNER_AD_UNIT, new ResultListener() { // from class: com.ironsource.adapters.pangle.PangleAdapter.12
            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onSuccess() {
                final String strOptString = jSONObject.optString("appID");
                String strOptString2 = jSONObject.optString(PangleAdapter.PLACEMENT_ID);
                IronLog.ADAPTER_API.verbose("placementId = " + strOptString2);
                PangleAdapter.this.mPlacementIdToBannerSmashListener.put(strOptString2, bannerSmashListener);
                PangleAdapter.this.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PangleAdapter.this.initSDK(strOptString);
                    }
                });
                bannerSmashListener.onBannerInitSuccess();
            }

            @Override // com.ironsource.adapters.pangle.PangleAdapter.ResultListener
            public void onFail(IronSourceError ironSourceError) {
                bannerSmashListener.onBannerInitFailed(ironSourceError);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadBannerForBidding(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener, final String str) {
        IronLog.ADAPTER_API.verbose("");
        final String strOptString = jSONObject.optString(PLACEMENT_ID);
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("error - missing param = slotID");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " - placement id is empty"));
            return;
        }
        if (ironSourceBannerLayout == null) {
            IronLog.INTERNAL.error("banner is null");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("banner layout is null"));
            return;
        }
        if (!isBannerSizeSupported(ironSourceBannerLayout.getSize())) {
            IronLog.INTERNAL.error("loadBanner - size not supported, size = " + ironSourceBannerLayout.getSize().getDescription());
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        this.mPlacementIdToBannerLayout.put(strOptString, ironSourceBannerLayout);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.13
            @Override // java.lang.Runnable
            public void run() {
                PangleAdapter.mTTAdNative.loadBannerExpressAd(PangleAdapter.this.createAdSlot(strOptString, true, true, str), PangleAdapter.this.new BannerAdLoadListener(strOptString));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.INTERNAL.warning("unimplemented method");
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(JSONObject jSONObject) {
        IronLog.ADAPTER_API.verbose("");
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        this.mPlacementIdToBannerLayout.remove(strOptString);
        this.mPlacementIdToBannerAd.remove(strOptString);
    }

    private class BannerAdLoadListener implements TTAdNative.NativeExpressAdListener {
        private String mPlacementId;

        public BannerAdLoadListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.a.b
        public void onError(int i, String str) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            String str2 = "load failed for placementId = " + this.mPlacementId + ", error code = " + i + ", message = " + str;
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                bannerSmashListener.onBannerAdLoadFailed(i == 20001 ? new IronSourceError(606, str2) : ErrorBuilder.buildLoadFailedError(str2));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
        public void onNativeExpressAdLoad(List<TTNativeExpressAd> list) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            if (list == null || list.size() == 0) {
                IronLog.INTERNAL.verbose("Pangle ads is null or empty");
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Pangle ads is null or empty"));
            } else {
                final TTNativeExpressAd tTNativeExpressAd = list.get(0);
                PangleAdapter.this.mPlacementIdToBannerAd.put(this.mPlacementId, tTNativeExpressAd);
                PangleAdapter.this.postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.pangle.PangleAdapter.BannerAdLoadListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        tTNativeExpressAd.setExpressInteractionListener(PangleAdapter.this.new BannerAdInteractionListener(BannerAdLoadListener.this.mPlacementId));
                        tTNativeExpressAd.render();
                    }
                });
            }
        }
    }

    private class BannerAdInteractionListener implements TTNativeExpressAd.ExpressAdInteractionListener {
        private String mPlacementId;

        BannerAdInteractionListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdClicked(View view, int i) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                bannerSmashListener.onBannerAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onAdShow(View view, int i) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
                return;
            }
            try {
                bannerSmashListener.onBannerAdShown();
            } catch (Exception unused) {
                IronLog.ADAPTER_CALLBACK.error("onBannerAdShown: method isn't supported on current mediation version");
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderFail(View view, String str, int i) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            String str2 = "load failed for placementId = " + this.mPlacementId + ", error code = " + i + ", message = " + str;
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener == null) {
                IronLog.INTERNAL.verbose("listener is null");
            } else {
                bannerSmashListener.onBannerAdLoadFailed(new IronSourceError(i, str2));
            }
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
        public void onRenderSuccess(View view, float f, float f2) {
            IronLog.ADAPTER_CALLBACK.verbose("placement = " + this.mPlacementId);
            BannerSmashListener bannerSmashListener = (BannerSmashListener) PangleAdapter.this.mPlacementIdToBannerSmashListener.get(this.mPlacementId);
            if (bannerSmashListener != null) {
                IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout) PangleAdapter.this.mPlacementIdToBannerLayout.get(this.mPlacementId);
                if (ironSourceBannerLayout != null && ironSourceBannerLayout.getSize() != null) {
                    bannerSmashListener.onBannerAdLoaded(((TTNativeExpressAd) PangleAdapter.this.mPlacementIdToBannerAd.get(this.mPlacementId)).getExpressAdView(), PangleAdapter.this.getBannerLayoutParams(ironSourceBannerLayout.getSize()));
                    return;
                } else {
                    IronLog.INTERNAL.verbose("banner layout is null");
                    return;
                }
            }
            IronLog.INTERNAL.verbose("listener is null");
        }
    }

    private void validateParams(JSONObject jSONObject, String str, ResultListener resultListener) {
        if (TextUtils.isEmpty(jSONObject.optString("appID"))) {
            IronLog.INTERNAL.error("error - missing param = appID");
            resultListener.onFail(ErrorBuilder.buildInitFailedError("missing param = appID", str));
        } else if (TextUtils.isEmpty(jSONObject.optString(PLACEMENT_ID))) {
            IronLog.INTERNAL.error("error - missing param = slotID");
            resultListener.onFail(ErrorBuilder.buildInitFailedError("missing param = slotID", str));
        } else {
            resultListener.onSuccess();
        }
    }

    private Map<String, Object> getBiddingData() {
        String biddingToken = TTAdSdk.getAdManager().getBiddingToken();
        if (TextUtils.isEmpty(biddingToken)) {
            biddingToken = "";
        }
        IronLog.ADAPTER_API.verbose("token = " + biddingToken);
        HashMap map = new HashMap();
        map.put(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY, biddingToken);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSDK(String str) {
        if (mDidCallInitSDK.compareAndSet(false, true)) {
            IronLog.ADAPTER_API.verbose("appId = " + str);
            if (mTTAConfigBuilder == null) {
                mTTAConfigBuilder = new TTAdConfig.Builder();
            }
            mTTAConfigBuilder.appId(str);
            mTTAConfigBuilder.appName("IronSource mediation - Pangle adapter version 4.3.1");
            if (isAdaptersDebugEnabled()) {
                IronLog.INTERNAL.verbose("adapter debug value = true");
                mTTAConfigBuilder.debug(true);
            }
            TTAdSdk.init(ContextProvider.getInstance().getApplicationContext(), mTTAConfigBuilder.build());
        }
        mTTAdNative = TTAdSdk.getAdManager().createAdNative(ContextProvider.getInstance().getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AdSlot createAdSlot(String str, boolean z, boolean z2, String str2) {
        IronLog.ADAPTER_API.verbose("placementId = " + str);
        AdSlot.Builder builder = new AdSlot.Builder();
        builder.setCodeId(str);
        if (z2) {
            FrameLayout.LayoutParams bannerLayoutParams = getBannerLayoutParams(this.mPlacementIdToBannerLayout.get(str).getSize());
            builder.setExpressViewAcceptedSize(bannerLayoutParams.width, bannerLayoutParams.height);
            builder.isExpressAd(true);
        } else {
            Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
            builder.setImageAcceptedSize(AdapterUtils.dpToPixels(currentActiveActivity, currentActiveActivity.getResources().getConfiguration().screenWidthDp), AdapterUtils.dpToPixels(currentActiveActivity, currentActiveActivity.getResources().getConfiguration().screenHeightDp));
        }
        if (z) {
            builder.withBid(str2);
        }
        return builder.build();
    }

    private boolean isBannerSizeSupported(ISBannerSize iSBannerSize) {
        if (iSBannerSize == null) {
            IronLog.INTERNAL.error("bannerSize is null");
            return false;
        }
        String description = iSBannerSize.getDescription();
        byte b = -1;
        int iHashCode = description.hashCode();
        if (iHashCode != -387072689) {
            if (iHashCode != 79011241) {
                if (iHashCode == 1951953708 && description.equals("BANNER")) {
                    b = 0;
                }
            } else if (description.equals("SMART")) {
                b = 2;
            }
        } else if (description.equals("RECTANGLE")) {
            b = 1;
        }
        if (b == 0 || b == 1) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        return !AdapterUtils.isLargeScreen(ContextProvider.getInstance().getCurrentActiveActivity());
    }

    private FrameLayout.LayoutParams getBannerLayout(int i, int i2) {
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        return new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, i), AdapterUtils.dpToPixels(currentActiveActivity, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    public FrameLayout.LayoutParams getBannerLayoutParams(ISBannerSize iSBannerSize) {
        byte b = 0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        String description = iSBannerSize.getDescription();
        int iHashCode = description.hashCode();
        if (iHashCode != -387072689) {
            if (iHashCode != 79011241) {
                if (iHashCode != 1951953708 || !description.equals("BANNER")) {
                    b = -1;
                }
            } else if (description.equals("SMART")) {
                b = 2;
            } else {
                b = -1;
            }
        } else if (description.equals("RECTANGLE")) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == 0) {
            layoutParams = getBannerLayout(320, 50);
        } else if (b == 1) {
            layoutParams = getBannerLayout(300, 250);
        } else if (b == 2) {
            if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getCurrentActiveActivity())) {
                layoutParams = getBannerLayout(728, 90);
            } else {
                layoutParams = getBannerLayout(320, 50);
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    private void setCOPPAValue(String str) {
        String str2 = str.equals(META_DATA_COPPA_ADULT_VALUE) ? "Adult" : "Child";
        IronLog.INTERNAL.verbose("value = " + str2);
        mTTAConfigBuilder.coppa(getCOPPAMetaDataValue(str));
    }

    public static boolean isValidCOPPAMetaData(String str, String str2) {
        IronLog.INTERNAL.verbose("key = " + str + ", value = " + str2);
        return str.equalsIgnoreCase(META_DATA_COPPA_KEY) && (str2.equals(META_DATA_COPPA_ADULT_VALUE) || str2.equals("1"));
    }

    public static int getCOPPAMetaDataValue(String str) {
        return str.equals(META_DATA_COPPA_ADULT_VALUE) ? 0 : 1;
    }
}
