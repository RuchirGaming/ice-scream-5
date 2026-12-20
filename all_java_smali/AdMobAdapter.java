package com.ironsource.adapters.admob;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyAppOptions;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdMobAdapter extends AbstractAdapter implements INetworkInitCallbackListener {
    public static int BN_FAILED_TO_RELOAD_ERROR_CODE = 103;
    private static final String CORE_SDK_VERSION = "20.0.0";
    private static final String GitHash = "49b46b22c";
    public static int IS_NOT_READY_ERROR_CODE = 104;
    public static int RV_NOT_READY_ERROR_CODE = 101;
    private static final String VERSION = "4.3.19";
    private static Boolean mCCPAValue;
    private static Boolean mConsent;
    private static Integer mCoppaValue;
    private static Integer mEuValue;
    private final String ADMOB_TFCD_KEY;
    private final String ADMOB_TFUA_KEY;
    private final String AD_UNIT_ID;
    private final String INIT_RESPONSE_REQUIRED;
    private final String IRONSOURCE_REQUEST_AGENT;
    private final String NETWORK_ONLY_INIT;
    private ConcurrentHashMap<String, AdView> mAdIdToBannerAd;
    private ConcurrentHashMap<String, InterstitialAd> mAdIdToInterstitialAd;
    private ConcurrentHashMap<String, RewardedAd> mAdIdToRewardedVideoAd;
    private ConcurrentHashMap<String, BannerSmashListener> mAdUnitIdToBannerListener;
    private ConcurrentHashMap<String, InterstitialSmashListener> mAdUnitIdToInterstitialListener;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mAdUnitIdToRewardedVideoListener;
    private ConcurrentHashMap<String, Boolean> mInterstitialAdsAvailability;
    private ConcurrentHashMap<String, Boolean> mRewardedVideoAdsAvailability;
    private static AtomicBoolean mWasInitCalled = new AtomicBoolean(false);
    private static HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();
    private static InitState mInitState = InitState.INIT_STATE_NONE;

    private enum InitState {
        INIT_STATE_NONE,
        INIT_STATE_IN_PROGRESS,
        INIT_STATE_SUCCESS,
        INIT_STATE_FAILED
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNoFillError(int i) {
        return i == 3 || i == 9;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return CORE_SDK_VERSION;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.19";
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackLoadSuccess(String str) {
    }

    public static AdMobAdapter startAdapter(String str) {
        return new AdMobAdapter(str);
    }

    private AdMobAdapter(String str) {
        super(str);
        this.IRONSOURCE_REQUEST_AGENT = AdColonyAppOptions.IRONSOURCE;
        this.AD_UNIT_ID = "adUnitId";
        this.NETWORK_ONLY_INIT = "networkOnlyInit";
        this.INIT_RESPONSE_REQUIRED = "initResponseRequired";
        this.ADMOB_TFCD_KEY = "admob_tfcd";
        this.ADMOB_TFUA_KEY = "admob_tfua";
        IronLog.INTERNAL.verbose("");
        this.mAllBannerSmashes = new CopyOnWriteArrayList<>();
        this.mAdIdToInterstitialAd = new ConcurrentHashMap<>();
        this.mInterstitialAdsAvailability = new ConcurrentHashMap<>();
        this.mAdIdToBannerAd = new ConcurrentHashMap<>();
        this.mAdUnitIdToRewardedVideoListener = new ConcurrentHashMap<>();
        this.mAdIdToRewardedVideoAd = new ConcurrentHashMap<>();
        this.mRewardedVideoAdsAvailability = new ConcurrentHashMap<>();
        this.mAdUnitIdToInterstitialListener = new ConcurrentHashMap<>();
        this.mAdUnitIdToBannerListener = new ConcurrentHashMap<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData(AdColonyAppOptions.ADMOB, "4.3.19");
        integrationData.activities = new String[]{AdActivity.CLASS_NAME};
        return integrationData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSDK(JSONObject jSONObject) {
        if (mInitState == InitState.INIT_STATE_NONE || mInitState == InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
        if (mWasInitCalled.compareAndSet(false, true)) {
            mInitState = InitState.INIT_STATE_IN_PROGRESS;
            IronLog.ADAPTER_API.verbose("");
            if (jSONObject.optBoolean("networkOnlyInit", true)) {
                IronLog.ADAPTER_API.verbose("disableMediationAdapterInitialization");
                MobileAds.disableMediationAdapterInitialization(ContextProvider.getInstance().getCurrentActiveActivity());
            }
            if (jSONObject.optBoolean("initResponseRequired", false)) {
                IronLog.ADAPTER_API.verbose("init and wait for callback");
                MobileAds.initialize(ContextProvider.getInstance().getApplicationContext(), new OnInitializationCompleteListener() { // from class: com.ironsource.adapters.admob.AdMobAdapter.1
                    @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
                    public void onInitializationComplete(InitializationStatus initializationStatus) {
                        AdapterStatus adapterStatus = initializationStatus.getAdapterStatusMap().get("com.google.android.gms.ads.MobileAds");
                        if ((adapterStatus != null ? adapterStatus.getInitializationState() : null) == AdapterStatus.State.READY) {
                            IronLog.ADAPTER_API.verbose("initializationStatus = READY");
                            AdMobAdapter.this.initializationSuccess();
                        } else {
                            IronLog.ADAPTER_API.verbose("initializationStatus = NOT READY");
                            AdMobAdapter.this.initializationFailure();
                        }
                    }
                });
            } else {
                IronLog.ADAPTER_API.verbose("init without callback");
                MobileAds.initialize(ContextProvider.getInstance().getApplicationContext());
                initializationSuccess();
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        final String strOptString = jSONObject.optString("adUnitId");
        IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("adUnitId is empty");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        } else {
            postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.put(strOptString, rewardedVideoSmashListener);
                    if (AdMobAdapter.mInitState != InitState.INIT_STATE_SUCCESS) {
                        if (AdMobAdapter.mInitState != InitState.INIT_STATE_FAILED) {
                            AdMobAdapter.this.initSDK(jSONObject);
                            return;
                        }
                        IronLog.INTERNAL.verbose("onRewardedVideoAvailabilityChanged(false) - placementName = " + strOptString);
                        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                        return;
                    }
                    IronLog.INTERNAL.verbose("loadVideo - placementName = " + strOptString);
                    AdMobAdapter.this.loadRewardedVideoAdFromAdMob(strOptString);
                }
            });
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(final JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                AdMobAdapter.this.loadRewardedVideoAdFromAdMob(jSONObject.optString("adUnitId"));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        return isRewardedVideoAvailableForAdUnitId(jSONObject.optString("adUnitId"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRewardedVideoAvailableForAdUnitId(String str) {
        return this.mRewardedVideoAdsAvailability.containsKey(str) && this.mRewardedVideoAdsAvailability.get(str).booleanValue();
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                final String strOptString = jSONObject.optString("adUnitId");
                RewardedAd rewardedAd = (RewardedAd) AdMobAdapter.this.mAdIdToRewardedVideoAd.get(strOptString);
                IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
                if (rewardedAd != null && AdMobAdapter.this.isRewardedVideoAvailableForAdUnitId(strOptString)) {
                    AdMobAdapter.this.mAdIdToRewardedVideoAd.remove(strOptString);
                    rewardedAd.setFullScreenContentCallback(AdMobAdapter.this.createRVFullScreenCallback(strOptString));
                    rewardedAd.show(ContextProvider.getInstance().getCurrentActiveActivity(), new OnUserEarnedRewardListener() { // from class: com.ironsource.adapters.admob.AdMobAdapter.4.1
                        @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                        public void onUserEarnedReward(RewardItem rewardItem) {
                            IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + strOptString);
                            if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(strOptString)) {
                                ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(strOptString)).onRewardedVideoAdRewarded();
                            }
                        }
                    });
                } else {
                    rewardedVideoSmashListener.onRewardedVideoAdShowFailed(new IronSourceError(AdMobAdapter.RV_NOT_READY_ERROR_CODE, AdMobAdapter.this.getProviderName() + "showRewardedVideo rv not ready " + strOptString));
                }
                AdMobAdapter.this.mRewardedVideoAdsAvailability.put(strOptString, false);
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadRewardedVideoAdFromAdMob(final String str) {
        IronLog.ADAPTER_API.verbose("adUnitId = " + str);
        this.mRewardedVideoAdsAvailability.put(str, false);
        RewardedAd.load(ContextProvider.getInstance().getApplicationContext(), str, createAdRequest(), new RewardedAdLoadCallback() { // from class: com.ironsource.adapters.admob.AdMobAdapter.5
            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdLoaded(RewardedAd rewardedAd) {
                AdMobAdapter.this.mAdIdToRewardedVideoAd.put(str, rewardedAd);
                AdMobAdapter.this.mRewardedVideoAdsAvailability.put(str, true);
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(str)) {
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoAvailabilityChanged(true);
                }
            }

            @Override // com.google.android.gms.ads.AdLoadCallback
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                IronLog.ADAPTER_CALLBACK.error("adUnitId = " + str);
                int code = loadAdError.getCode();
                String str2 = loadAdError.getMessage() + "( " + code + " )";
                if (AdMobAdapter.this.isNoFillError(code)) {
                    code = IronSourceError.ERROR_RV_LOAD_NO_FILL;
                    str2 = "No Fill";
                }
                if (loadAdError.getCause() != null) {
                    str2 = str2 + "Caused by " + loadAdError.getCause();
                }
                IronLog.ADAPTER_CALLBACK.error("adapterError = " + str2);
                if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(str)) {
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoAvailabilityChanged(false);
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoLoadFailed(new IronSourceError(code, str2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FullScreenContentCallback createRVFullScreenCallback(final String str) {
        return new FullScreenContentCallback() { // from class: com.ironsource.adapters.admob.AdMobAdapter.6
            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                int code = adError.getCode();
                String str2 = adError.getMessage() + "( " + code + " )";
                if (adError.getCause() != null) {
                    str2 = str2 + " Caused by - " + adError.getCause();
                }
                IronLog.ADAPTER_CALLBACK.error("adapterError = " + str2);
                if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(str)) {
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoAdShowFailed(new IronSourceError(code, AdMobAdapter.this.getProviderName() + "onRewardedAdFailedToShow " + str + " " + str2));
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(str)) {
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoAdOpened();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.containsKey(str)) {
                    ((RewardedVideoSmashListener) AdMobAdapter.this.mAdUnitIdToRewardedVideoListener.get(str)).onRewardedVideoAdClosed();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdImpression() {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
            }
        };
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        final String strOptString = jSONObject.optString("adUnitId");
        if (TextUtils.isEmpty(strOptString)) {
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params: 'adUnitId' ", "Interstitial"));
            return;
        }
        IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                AdMobAdapter.this.mAdUnitIdToInterstitialListener.put(strOptString, interstitialSmashListener);
                if (AdMobAdapter.mInitState != InitState.INIT_STATE_SUCCESS) {
                    if (AdMobAdapter.mInitState != InitState.INIT_STATE_FAILED) {
                        AdMobAdapter.this.initSDK(jSONObject);
                        return;
                    }
                    IronLog.INTERNAL.verbose("onInterstitialInitFailed - placementName = " + strOptString);
                    interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("AdMob sdk init failed", "Interstitial"));
                    return;
                }
                IronLog.INTERNAL.verbose("onInterstitialInitSuccess - placementName = " + strOptString);
                interstitialSmashListener.onInterstitialInitSuccess();
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(final JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                final String strOptString = jSONObject.optString("adUnitId");
                IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
                AdMobAdapter.this.mInterstitialAdsAvailability.put(strOptString, false);
                InterstitialAd.load(ContextProvider.getInstance().getApplicationContext(), strOptString, AdMobAdapter.this.createAdRequest(), new InterstitialAdLoadCallback() { // from class: com.ironsource.adapters.admob.AdMobAdapter.8.1
                    @Override // com.google.android.gms.ads.AdLoadCallback
                    public void onAdLoaded(InterstitialAd interstitialAd) {
                        String adUnitId = interstitialAd.getAdUnitId();
                        IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + adUnitId);
                        AdMobAdapter.this.mAdIdToInterstitialAd.put(strOptString, interstitialAd);
                        AdMobAdapter.this.mInterstitialAdsAvailability.put(adUnitId, true);
                        interstitialAd.setFullScreenContentCallback(AdMobAdapter.this.createISFullScreenCallback(strOptString));
                        if (AdMobAdapter.this.mAdUnitIdToInterstitialListener.containsKey(adUnitId)) {
                            ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(adUnitId)).onInterstitialAdReady();
                        }
                    }

                    @Override // com.google.android.gms.ads.AdLoadCallback
                    public void onAdFailedToLoad(LoadAdError loadAdError) {
                        IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + strOptString);
                        int code = loadAdError.getCode();
                        String str = loadAdError.getMessage() + "( " + code + " ) ";
                        if (AdMobAdapter.this.isNoFillError(code)) {
                            code = IronSourceError.ERROR_IS_LOAD_NO_FILL;
                            str = "No Fill";
                        }
                        if (loadAdError.getCause() != null) {
                            str = str + " Caused by - " + loadAdError.getCause();
                        }
                        IronLog.ADAPTER_CALLBACK.error("adapterError = " + str);
                        if (AdMobAdapter.this.mAdUnitIdToInterstitialListener.containsKey(strOptString)) {
                            ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(strOptString)).onInterstitialAdLoadFailed(new IronSourceError(code, str));
                        }
                    }
                });
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.9
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adUnitId");
                InterstitialAd interstitialAd = AdMobAdapter.this.getInterstitialAd(strOptString);
                IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
                AdMobAdapter.this.mAdIdToInterstitialAd.remove(strOptString);
                if (interstitialAd != null && AdMobAdapter.this.isInterstitialReadyForAdUnitId(strOptString)) {
                    IronLog.ADAPTER_API.verbose(TJAdUnitConstants.String.BEACON_SHOW_PATH);
                    interstitialAd.show(ContextProvider.getInstance().getCurrentActiveActivity());
                } else {
                    interstitialSmashListener.onInterstitialAdShowFailed(new IronSourceError(AdMobAdapter.IS_NOT_READY_ERROR_CODE, AdMobAdapter.this.getProviderName() + "showInterstitial is not ready " + strOptString));
                }
                AdMobAdapter.this.mInterstitialAdsAvailability.put(strOptString, false);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public final boolean isInterstitialReady(JSONObject jSONObject) {
        return isInterstitialReadyForAdUnitId(jSONObject.optString("adUnitId"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInterstitialReadyForAdUnitId(String str) {
        if (this.mInterstitialAdsAvailability.get(str) != null) {
            return this.mInterstitialAdsAvailability.get(str).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FullScreenContentCallback createISFullScreenCallback(final String str) {
        return new FullScreenContentCallback() { // from class: com.ironsource.adapters.admob.AdMobAdapter.10
            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                int code = adError.getCode();
                String str2 = adError.getMessage() + "( " + code + " )";
                if (adError.getCause() != null) {
                    str2 = str2 + " Caused by - " + adError.getCause();
                }
                IronLog.ADAPTER_CALLBACK.error("adapterError = " + str2);
                if (AdMobAdapter.this.mAdUnitIdToInterstitialListener.containsKey(str)) {
                    ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(str)).onInterstitialAdShowFailed(new IronSourceError(code, AdMobAdapter.this.getProviderName() + "onInterstitialAdShowFailed " + str + " " + str2));
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToInterstitialListener.containsKey(str)) {
                    ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(str)).onInterstitialAdOpened();
                    ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(str)).onInterstitialAdShowSucceeded();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToInterstitialListener.containsKey(str)) {
                    ((InterstitialSmashListener) AdMobAdapter.this.mAdUnitIdToInterstitialListener.get(str)).onInterstitialAdClosed();
                }
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdImpression() {
                IronLog.ADAPTER_CALLBACK.verbose("");
            }
        };
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void initBanners(String str, String str2, final JSONObject jSONObject, final BannerSmashListener bannerSmashListener) {
        final String strOptString = jSONObject.optString("adUnitId");
        if (TextUtils.isEmpty(strOptString)) {
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("AdMobAdapter loadBanner adUnitId is empty", IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.11
            @Override // java.lang.Runnable
            public void run() {
                AdMobAdapter.this.mAdUnitIdToBannerListener.put(strOptString, bannerSmashListener);
                if (AdMobAdapter.mInitState != InitState.INIT_STATE_SUCCESS) {
                    if (AdMobAdapter.mInitState != InitState.INIT_STATE_FAILED) {
                        AdMobAdapter.this.initSDK(jSONObject);
                        return;
                    }
                    IronLog.INTERNAL.verbose("onBannerInitFailed - placementName = " + strOptString);
                    bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("AdMob sdk init failed", IronSourceConstants.BANNER_AD_UNIT));
                    return;
                }
                IronLog.INTERNAL.verbose("onBannerInitSuccess - placementName = " + strOptString);
                bannerSmashListener.onBannerInitSuccess();
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void loadBanner(final IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, final BannerSmashListener bannerSmashListener) {
        if (ironSourceBannerLayout == null) {
            IronLog.ADAPTER_API.error("banner == null");
            return;
        }
        final String strOptString = jSONObject.optString("adUnitId");
        final AdSize adSize = getAdSize(ironSourceBannerLayout.getSize(), AdapterUtils.isLargeScreen(ironSourceBannerLayout.getActivity()));
        if (adSize == null) {
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(AdColonyAppOptions.ADMOB));
            return;
        }
        IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.12
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AdView adView = new AdView(ironSourceBannerLayout.getActivity());
                    adView.setAdSize(adSize);
                    adView.setAdUnitId(strOptString);
                    adView.setAdListener(AdMobAdapter.this.createBannerAdListener(adView, strOptString));
                    AdMobAdapter.this.mAdIdToBannerAd.put(strOptString, adView);
                    AdRequest adRequestCreateAdRequest = AdMobAdapter.this.createAdRequest();
                    IronLog.ADAPTER_API.verbose("loadAd");
                    adView.loadAd(adRequestCreateAdRequest);
                } catch (Exception e) {
                    bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("AdMobAdapter loadBanner exception " + e.getMessage()));
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, final JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        final String strOptString = jSONObject.optString("adUnitId");
        IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.13
            @Override // java.lang.Runnable
            public void run() {
                if (AdMobAdapter.this.mAdIdToBannerAd.get(jSONObject.optString("adUnitId")) != null) {
                    AdRequest adRequestCreateAdRequest = AdMobAdapter.this.createAdRequest();
                    AdView adView = (AdView) AdMobAdapter.this.mAdIdToBannerAd.get(jSONObject.optString("adUnitId"));
                    if (adView == null) {
                        if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(strOptString)) {
                            ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(strOptString)).onBannerAdLoadFailed(new IronSourceError(AdMobAdapter.BN_FAILED_TO_RELOAD_ERROR_CODE, AdMobAdapter.this.getProviderName() + "reloadBanner missing banner " + strOptString));
                            return;
                        }
                        return;
                    }
                    adView.loadAd(adRequestCreateAdRequest);
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(final JSONObject jSONObject) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.admob.AdMobAdapter.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strOptString = jSONObject.optString("adUnitId");
                    IronLog.ADAPTER_API.verbose("adUnitId = " + strOptString);
                    if (AdMobAdapter.this.mAdIdToBannerAd.containsKey(strOptString)) {
                        ((AdView) AdMobAdapter.this.mAdIdToBannerAd.get(strOptString)).destroy();
                        AdMobAdapter.this.mAdIdToBannerAd.remove(strOptString);
                    }
                } catch (Exception e) {
                    IronLog.ADAPTER_API.error("e = " + e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AdListener createBannerAdListener(final AdView adView, final String str) {
        return new AdListener() { // from class: com.ironsource.adapters.admob.AdMobAdapter.15
            @Override // com.google.android.gms.ads.AdListener
            public void onAdClosed() {
                super.onAdClosed();
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(str)) {
                    ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdScreenDismissed();
                }
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                String str2;
                IronSourceError ironSourceErrorBuildLoadFailedError;
                super.onAdFailedToLoad(loadAdError);
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (loadAdError != null) {
                    str2 = loadAdError.getMessage() + "( " + loadAdError.getCode() + " ) ";
                    if (loadAdError.getCause() != null) {
                        str2 = str2 + " Caused by - " + loadAdError.getCause();
                    }
                    ironSourceErrorBuildLoadFailedError = AdMobAdapter.this.isNoFillError(loadAdError.getCode()) ? new IronSourceError(606, str2) : ErrorBuilder.buildLoadFailedError(str2);
                } else {
                    str2 = "Banner failed to load (loadAdError is null)";
                    ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("Banner failed to load (loadAdError is null)");
                }
                IronLog.ADAPTER_CALLBACK.error(str2 + str2);
                if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(str)) {
                    ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdLoadFailed(ironSourceErrorBuildLoadFailedError);
                }
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdOpened() {
                super.onAdOpened();
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(str)) {
                    ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdClicked();
                    ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdScreenPresented();
                }
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdLoaded() {
                super.onAdLoaded();
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(str)) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdLoaded(adView, layoutParams);
                }
            }

            @Override // com.google.android.gms.ads.AdListener
            public void onAdImpression() {
                super.onAdImpression();
                IronLog.ADAPTER_CALLBACK.verbose("adUnitId = " + str);
                if (AdMobAdapter.this.mAdUnitIdToBannerListener.containsKey(str)) {
                    try {
                        ((BannerSmashListener) AdMobAdapter.this.mAdUnitIdToBannerListener.get(str)).onBannerAdShown();
                    } catch (Exception unused) {
                        IronLog.ADAPTER_CALLBACK.error("onBannerAdShown: method isn't supported on current mediation version");
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AdRequest createAdRequest() {
        AdRequest.Builder builder = new AdRequest.Builder();
        builder.setRequestAgent(AdColonyAppOptions.IRONSOURCE);
        setRequestConfiguration();
        if (mConsent != null || mCCPAValue != null) {
            Bundle bundle = new Bundle();
            Boolean bool = mConsent;
            if (bool != null && !bool.booleanValue()) {
                IronLog.ADAPTER_API.verbose("mConsent = " + mConsent);
                bundle.putString("npa", "1");
            }
            if (mCCPAValue != null) {
                IronLog.ADAPTER_API.verbose("mCCPAValue = " + mCCPAValue);
                bundle.putInt("rdp", mCCPAValue.booleanValue() ? 1 : 0);
            }
            builder.addNetworkExtrasBundle(com.google.ads.mediation.admob.AdMobAdapter.class, bundle);
        }
        return builder.build();
    }

    private void setRequestConfiguration() {
        RequestConfiguration.Builder builder = MobileAds.getRequestConfiguration().toBuilder();
        Integer num = mCoppaValue;
        RequestConfiguration requestConfigurationBuild = num != null ? builder.setTagForChildDirectedTreatment(num.intValue()).build() : null;
        Integer num2 = mEuValue;
        if (num2 != null) {
            requestConfigurationBuild = builder.setTagForUnderAgeOfConsent(num2.intValue()).build();
        }
        if (requestConfigurationBuild != null) {
            MobileAds.setRequestConfiguration(requestConfigurationBuild);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    private AdSize getAdSize(ISBannerSize iSBannerSize, boolean z) {
        byte b;
        switch (iSBannerSize.getDescription()) {
            case "RECTANGLE":
                b = 2;
                break;
            case "LARGE":
                b = 1;
                break;
            case "SMART":
                b = 3;
                break;
            case "BANNER":
                b = 0;
                break;
            case "CUSTOM":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return AdSize.BANNER;
        }
        if (b == 1) {
            return AdSize.LARGE_BANNER;
        }
        if (b == 2) {
            return AdSize.MEDIUM_RECTANGLE;
        }
        if (b == 3) {
            return z ? AdSize.LEADERBOARD : AdSize.BANNER;
        }
        if (b != 4) {
            return null;
        }
        return new AdSize(iSBannerSize.getWidth(), iSBannerSize.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterstitialAd getInterstitialAd(String str) {
        if (TextUtils.isEmpty(str) || !this.mAdIdToInterstitialAd.containsKey(str)) {
            return null;
        }
        return this.mAdIdToInterstitialAd.get(str);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        IronLog.ADAPTER_API.verbose("consent = " + z);
        mConsent = Boolean.valueOf(z);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(String str, List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        String str2 = list.get(0);
        IronLog.ADAPTER_API.verbose("key = " + str + ", value = " + str2);
        if (MetaDataUtils.isValidCCPAMetaData(str, str2)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str2));
        } else {
            setAdMobMetaDataValue(str.toLowerCase(Locale.ENGLISH), str2.toLowerCase(Locale.ENGLISH));
        }
    }

    private void setCCPAValue(boolean z) {
        IronLog.ADAPTER_API.verbose("value = " + z);
        mCCPAValue = Boolean.valueOf(z);
    }

    private void setAdMobMetaDataValue(String str, String str2) {
        String valueForType = MetaDataUtils.formatValueForType(str2, MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN);
        if (TextUtils.isEmpty(valueForType)) {
            IronLog.ADAPTER_API.verbose("MetaData value for key " + str + " is invalid " + str2);
            return;
        }
        byte b = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != 1374613845) {
            if (iHashCode == 1374614400 && str.equals("admob_tfua")) {
                b = 1;
            }
        } else if (str.equals("admob_tfcd")) {
            b = 0;
        }
        if (b == 0) {
            mCoppaValue = Integer.valueOf(getAdMobCoppaValue(valueForType));
            IronLog.ADAPTER_API.verbose("key = " + str + ", coppaValue = " + mCoppaValue);
        } else if (b == 1) {
            mEuValue = Integer.valueOf(getAdMobEuValue(valueForType));
            IronLog.ADAPTER_API.verbose("key = " + str + ", euValue = " + mEuValue);
        }
        setRequestConfiguration();
    }

    private int getAdMobCoppaValue(String str) {
        return MetaDataUtils.getMetaDataBooleanValue(str) ? 1 : 0;
    }

    private int getAdMobEuValue(String str) {
        return MetaDataUtils.getMetaDataBooleanValue(str) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializationSuccess() {
        mInitState = InitState.INIT_STATE_SUCCESS;
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializationFailure() {
        mInitState = InitState.INIT_STATE_FAILED;
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackFailed(null);
        }
        initCallbackListeners.clear();
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        Iterator<InterstitialSmashListener> it = this.mAdUnitIdToInterstitialListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitSuccess();
        }
        Iterator<BannerSmashListener> it2 = this.mAdUnitIdToBannerListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitSuccess();
        }
        Iterator<String> it3 = this.mAdUnitIdToRewardedVideoListener.keySet().iterator();
        while (it3.hasNext()) {
            loadRewardedVideoAdFromAdMob(it3.next());
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        Iterator<InterstitialSmashListener> it = this.mAdUnitIdToInterstitialListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("AdMob sdk init failed", "Interstitial"));
        }
        Iterator<BannerSmashListener> it2 = this.mAdUnitIdToBannerListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitFailed(ErrorBuilder.buildInitFailedError("AdMob sdk init failed", IronSourceConstants.BANNER_AD_UNIT));
        }
        Iterator<String> it3 = this.mAdUnitIdToRewardedVideoListener.keySet().iterator();
        while (it3.hasNext()) {
            this.mAdUnitIdToRewardedVideoListener.get(it3.next()).onRewardedVideoAvailabilityChanged(false);
        }
    }
}
