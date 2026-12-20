package com.ironsource.adapters.vungle;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Banners;
import com.vungle.warren.InitCallback;
import com.vungle.warren.Plugin;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.VungleNativeAd;
import com.vungle.warren.error.VungleException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class VungleAdapter extends AbstractAdapter implements INetworkInitCallbackListener, InitCallback, VungleBannerListener.BannerListener, VungleInterstitialLoadListener.InterstitialListener, VungleInterstitialPlayListener.InterstitialListener, VungleRewardedVideoLoadListener.RewardedVideoListener, VungleRewardedVideoPlayListener.RewardedVideoListener {
    private static final String APP_ID = "AppID";
    private static final String CONSENT_MESSAGE_VERSION = "1.0.0";
    private static final String GitHash = "3f972dda1";
    private static final int MAX_BID_TOKEN_SIZE = 10;
    private static final String ORIENTATION_AUTO_ROTATE = "AUTO_ROTATE";
    private static final String ORIENTATION_FLAG = "vungle_adorientation";
    private static final String ORIENTATION_LANDSCAPE = "LANDSCAPE";
    private static final String ORIENTATION_PORTRAIT = "PORTRAIT";
    private static final String PLACEMENT_ID = "PlacementId";
    private static final String VERSION = "4.3.8";
    private static Set<String> mInitiatedAdUnits;
    private ISBannerSize mCurrentBannerSize;
    private ConcurrentHashMap<String, BannerSmashListener> mPlacementIdToBannerSmashListener;
    private ConcurrentHashMap<String, InterstitialSmashListener> mPlacementIdToInterstitialSmashListener;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mPlacementIdToRewardedVideoSmashListener;
    private CopyOnWriteArraySet<String> mProgrammaticPlacements;
    private static EInitState mInitState = EInitState.NOT_INIT;
    private static Boolean mIsConsent = null;
    private static Boolean mCCPA = null;
    private static AtomicBoolean mInitCalled = new AtomicBoolean(false);
    private static String mAdOrientation = null;
    private static HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    private enum EInitState {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_SUCCESS,
        INIT_FAIL
    }

    public static String getAdapterSDKVersion() {
        return "6.9.1";
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.8";
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdStart(String str) {
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdStart(String str) {
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public boolean shouldBindBannerViewOnReload() {
        return true;
    }

    public static VungleAdapter startAdapter(String str) {
        return new VungleAdapter(str);
    }

    private VungleAdapter(String str) {
        super(str);
        this.mCurrentBannerSize = null;
        this.mPlacementIdToRewardedVideoSmashListener = new ConcurrentHashMap<>();
        this.mPlacementIdToInterstitialSmashListener = new ConcurrentHashMap<>();
        this.mPlacementIdToBannerSmashListener = new ConcurrentHashMap<>();
        this.mProgrammaticPlacements = new CopyOnWriteArraySet<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData(com.vungle.warren.omsdk.BuildConfig.PARTNER_NAME, "4.3.8");
        integrationData.validateWriteExternalStorage = true;
        return integrationData;
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return getAdapterSDKVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        if (getCurrentInitState() == EInitState.INIT_SUCCESS) {
            Vungle.updateConsentStatus(z ? Vungle.Consent.OPTED_IN : Vungle.Consent.OPTED_OUT, "1.0.0");
        } else {
            mIsConsent = Boolean.valueOf(z);
        }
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
        } else if (str.toLowerCase().equals(ORIENTATION_FLAG)) {
            mAdOrientation = str2;
        }
    }

    private void setCCPAValue(boolean z) {
        IronLog.ADAPTER_API.verbose("value = " + z);
        if (getCurrentInitState() == EInitState.INIT_SUCCESS) {
            Vungle.updateCCPAStatus(z ? Vungle.Consent.OPTED_IN : Vungle.Consent.OPTED_OUT);
        } else {
            mCCPA = Boolean.valueOf(z);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initRewardedVideoForBidding(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.error("Vungle listener is null");
            return;
        }
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("placement is empty");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing PlacementId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            IronLog.INTERNAL.error("appKey is empty");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing appKey", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        VungleSingletonAdapter.getInstance().addRewardedVideoListener(strOptString, new WeakReference<>(this));
        this.mPlacementIdToRewardedVideoSmashListener.put(strOptString, rewardedVideoSmashListener);
        this.mProgrammaticPlacements.add(strOptString);
        addInitiatedAdUnit(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
        int i = AnonymousClass3.$SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initVungleSdk(jSONObject.optString(APP_ID));
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
        } else if (i == 3) {
            rewardedVideoSmashListener.onRewardedVideoInitSuccess();
        } else {
            if (i != 4) {
                return;
            }
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Vungle Sdk failed to initiate", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adapters.vungle.VungleAdapter$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState;

        static {
            int[] iArr = new int[EInitState.values().length];
            $SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState = iArr;
            try {
                iArr[EInitState.NOT_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[EInitState.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[EInitState.INIT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[EInitState.INIT_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        String strOptString2 = jSONObject.optString(APP_ID);
        if (rewardedVideoSmashListener == null) {
            IronLog.ADAPTER_API.verbose("Vungle listener is null");
            return;
        }
        if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString)) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        VungleSingletonAdapter.getInstance().addRewardedVideoListener(strOptString, new WeakReference<>(this));
        this.mPlacementIdToRewardedVideoSmashListener.put(strOptString, rewardedVideoSmashListener);
        addInitiatedAdUnit(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
        int i = AnonymousClass3.$SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initVungleSdk(strOptString2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
            return;
        }
        if (i != 3) {
            if (i != 4) {
                return;
            }
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        } else {
            if (Vungle.canPlayAd(strOptString)) {
                IronLog.ADAPTER_API.verbose(": able to play placementId " + strOptString);
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
                return;
            }
            loadRewardedVideoAd(strOptString);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadRewardedVideoForBidding(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener, String str) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placement = " + strOptString);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        loadRewardedVideoAd(strOptString);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (!TextUtils.isEmpty(strOptString)) {
            if (Vungle.canPlayAd(strOptString)) {
                IronLog.ADAPTER_API.verbose("ad already cached for placement Id " + strOptString);
                this.mPlacementIdToRewardedVideoSmashListener.get(strOptString).onRewardedVideoAvailabilityChanged(true);
                return;
            }
            if (this.mPlacementIdToRewardedVideoSmashListener.containsKey(strOptString)) {
                loadRewardedVideoAd(strOptString);
                return;
            }
            return;
        }
        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
    }

    private void loadRewardedVideoAd(String str) {
        IronLog.ADAPTER_API.verbose("placementId " + str);
        Vungle.loadAd(str, VungleSingletonAdapter.getInstance().createRewardedVideoLoadListener());
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (Vungle.canPlayAd(strOptString)) {
            if (!TextUtils.isEmpty(getDynamicUserId())) {
                Vungle.setIncentivizedFields(getDynamicUserId(), null, null, null, null);
            }
            Vungle.playAd(strOptString, createAdConfig(), VungleSingletonAdapter.getInstance().createRewardedVideoPlayListener());
        } else {
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        return Vungle.isInitialized() && this.mPlacementIdToRewardedVideoSmashListener.containsKey(strOptString) && Vungle.canPlayAd(strOptString);
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoLoadListener.RewardedVideoListener
    public void onRewardedVideoLoadSuccess(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoLoadListener.RewardedVideoListener
    public void onRewardedVideoLoadError(String str, VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str + ", exception = " + vungleException);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            try {
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(vungleException.getExceptionCode(), vungleException.getLocalizedMessage()));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoShowError(String str, VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str + ", exception = " + vungleException);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdEnd(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdEnded();
            rewardedVideoSmashListener.onRewardedVideoAdClosed();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdClick(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdClicked();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdRewarded();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleRewardedVideoPlayListener.RewardedVideoListener
    public void onRewardedVideoAdViewed(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        RewardedVideoSmashListener rewardedVideoSmashListener = this.mPlacementIdToRewardedVideoSmashListener.get(str);
        if (rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAdOpened();
            rewardedVideoSmashListener.onRewardedVideoAdStarted();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        initInterstitial(str, str2, jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        String strOptString2 = jSONObject.optString(APP_ID);
        if (TextUtils.isEmpty(strOptString2)) {
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params appId", "Interstitial"));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(strOptString)) {
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params placementId", "Interstitial"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        VungleSingletonAdapter.getInstance().addInterstitialListener(strOptString, new WeakReference<>(this));
        this.mPlacementIdToInterstitialSmashListener.put(strOptString, interstitialSmashListener);
        addInitiatedAdUnit("Interstitial");
        int i = AnonymousClass3.$SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initVungleSdk(strOptString2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
        } else if (i == 3) {
            interstitialSmashListener.onInterstitialInitSuccess();
        } else {
            if (i != 4) {
                return;
            }
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Init Failed", "Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadInterstitialForBidding(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String str) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.INTERNAL.verbose("placementId = " + strOptString);
        loadInterstitialInternal(strOptString, interstitialSmashListener, true);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.INTERNAL.verbose("placementId = " + strOptString);
        loadInterstitialInternal(strOptString, interstitialSmashListener, false);
    }

    private void loadInterstitialInternal(String str, InterstitialSmashListener interstitialSmashListener, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            Vungle.loadAd(str, VungleSingletonAdapter.getInstance().createInterstitialLoadListener());
        } else {
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("placement is empty"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (Vungle.canPlayAd(strOptString)) {
            Vungle.playAd(strOptString, createAdConfig(), VungleSingletonAdapter.getInstance().createInterstitialPlayListener());
        } else {
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        return Vungle.isInitialized() && this.mPlacementIdToInterstitialSmashListener.containsKey(strOptString) && Vungle.canPlayAd(strOptString);
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialLoadListener.InterstitialListener
    public void onInterstitialLoadSuccess(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdReady();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialLoadListener.InterstitialListener
    public void onInterstitialLoadError(String str, VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str + ", exception = " + vungleException);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Error loading Ad - " + vungleException.getLocalizedMessage()));
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialPlayError(String str, VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str + ", exception = " + vungleException);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdEnd(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdClosed();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdClick(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdClicked();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleInterstitialPlayListener.InterstitialListener
    public void onInterstitialAdViewed(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        InterstitialSmashListener interstitialSmashListener = this.mPlacementIdToInterstitialSmashListener.get(str);
        if (interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialAdOpened();
            interstitialSmashListener.onInterstitialAdShowSucceeded();
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void initBanners(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        String strOptString2 = jSONObject.optString(APP_ID);
        if (TextUtils.isEmpty(strOptString2)) {
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params appId", "Interstitial"));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(strOptString)) {
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params placementId", "Interstitial"));
                return;
            }
            return;
        }
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        VungleSingletonAdapter.getInstance().addBannerListener(strOptString, new WeakReference<>(this));
        this.mPlacementIdToBannerSmashListener.put(strOptString, bannerSmashListener);
        addInitiatedAdUnit(IronSourceConstants.BANNER_AD_UNIT);
        int i = AnonymousClass3.$SwitchMap$com$ironsource$adapters$vungle$VungleAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initVungleSdk(strOptString2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
        } else if (i == 3) {
            bannerSmashListener.onBannerInitSuccess();
        } else {
            if (i != 4) {
                return;
            }
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Init Failed", IronSourceConstants.BANNER_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void loadBanner(final IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        final String strOptString = jSONObject.optString(PLACEMENT_ID);
        if (TextUtils.isEmpty(strOptString)) {
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildInitFailedError("Missing params placementId", "Interstitial"));
            return;
        }
        if (!isBannerSizeSupported(ironSourceBannerLayout.getSize())) {
            IronLog.ADAPTER_API.verbose("size not supported, size = " + ironSourceBannerLayout.getSize().getDescription());
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize(getProviderName()));
            return;
        }
        IronLog.ADAPTER_API.verbose("loadBanner - placementId = " + strOptString);
        this.mCurrentBannerSize = ironSourceBannerLayout.getSize();
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.vungle.VungleAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                AdConfig.AdSize bannerSize = VungleAdapter.this.getBannerSize(ironSourceBannerLayout.getSize());
                IronLog.ADAPTER_API.verbose("bannerSize = " + bannerSize);
                if (bannerSize == AdConfig.AdSize.VUNGLE_MREC) {
                    VungleNativeAd bannerRectangleAdView = VungleSingletonAdapter.getInstance().getBannerRectangleAdView(strOptString);
                    if (bannerRectangleAdView != null) {
                        bannerRectangleAdView.finishDisplayingAd();
                    }
                    Vungle.loadAd(strOptString, VungleSingletonAdapter.getInstance().createBannerListener());
                    return;
                }
                VungleBanner bannerAdView = VungleSingletonAdapter.getInstance().getBannerAdView(strOptString);
                if (bannerAdView != null) {
                    bannerAdView.destroyAd();
                }
                Banners.loadBanner(strOptString, bannerSize, VungleSingletonAdapter.getInstance().createBannerListener());
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        BannerSmashListener bannerSmashListener2 = this.mPlacementIdToBannerSmashListener.get(strOptString);
        if (bannerSmashListener2 != null) {
            if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
                loadBanner(ironSourceBannerLayout, jSONObject, bannerSmashListener2);
                return;
            }
            IronLog.ADAPTER_API.verbose("reload failed no banner layout");
            bannerSmashListener2.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " reload failed no banner layout"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(JSONObject jSONObject) {
        final String strOptString = jSONObject.optString(PLACEMENT_ID);
        IronLog.ADAPTER_API.verbose("placementId = " + strOptString);
        if (this.mCurrentBannerSize == null) {
            IronLog.ADAPTER_API.verbose("mCurrentBannerSize is null");
        } else {
            postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.vungle.VungleAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    VungleAdapter vungleAdapter = VungleAdapter.this;
                    if (vungleAdapter.getBannerSize(vungleAdapter.mCurrentBannerSize) == AdConfig.AdSize.VUNGLE_MREC) {
                        VungleNativeAd bannerRectangleAdView = VungleSingletonAdapter.getInstance().getBannerRectangleAdView(strOptString);
                        if (bannerRectangleAdView != null) {
                            bannerRectangleAdView.finishDisplayingAd();
                            VungleSingletonAdapter.getInstance().removeBannerRectangleAdView(strOptString);
                        }
                    } else {
                        VungleBanner bannerAdView = VungleSingletonAdapter.getInstance().getBannerAdView(strOptString);
                        if (bannerAdView != null) {
                            bannerAdView.destroyAd();
                            VungleSingletonAdapter.getInstance().removeBannerAdView(strOptString);
                        }
                    }
                    VungleAdapter.this.mCurrentBannerSize = null;
                }
            });
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerLoadSuccess(String str) {
        ISBannerSize iSBannerSize;
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        BannerSmashListener bannerSmashListener = this.mPlacementIdToBannerSmashListener.get(str);
        if (bannerSmashListener == null || (iSBannerSize = this.mCurrentBannerSize) == null) {
            return;
        }
        AdConfig.AdSize bannerSize = getBannerSize(iSBannerSize);
        IronLog.ADAPTER_CALLBACK.verbose("bannerSize = " + bannerSize);
        if (bannerSize != AdConfig.AdSize.VUNGLE_MREC) {
            if (Banners.canPlayAd(str, bannerSize)) {
                VungleBanner banner = Banners.getBanner(str, bannerSize, VungleSingletonAdapter.getInstance().createBannerListener());
                if (banner != null) {
                    VungleSingletonAdapter.getInstance().addBannerAdView(str, banner);
                    bannerSmashListener.onBannerAdLoaded(banner, getBannerLayoutParams(this.mCurrentBannerSize));
                    return;
                }
                IronLog.ADAPTER_CALLBACK.error("banner view is null");
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " loadBanner failed - banner view is null"));
                return;
            }
            IronLog.ADAPTER_CALLBACK.error("can't play ad");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSource.AD_UNIT.BANNER.toString(), getProviderName(), "can't play ad"));
            return;
        }
        if (Vungle.canPlayAd(str)) {
            AdConfig adConfig = new AdConfig();
            adConfig.setAdSize(AdConfig.AdSize.VUNGLE_MREC);
            adConfig.setMuted(true);
            VungleNativeAd nativeAd = Vungle.getNativeAd(str, adConfig, VungleSingletonAdapter.getInstance().createBannerListener());
            if (nativeAd != null) {
                VungleSingletonAdapter.getInstance().addBannerRectangleAdView(str, nativeAd);
                RelativeLayout relativeLayout = new RelativeLayout(ContextProvider.getInstance().getCurrentActiveActivity());
                relativeLayout.addView(nativeAd.renderNativeView());
                bannerSmashListener.onBannerAdLoaded(relativeLayout, getBannerLayoutParams(this.mCurrentBannerSize));
                return;
            }
            IronLog.ADAPTER_CALLBACK.error("banner rectangle view is null");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " loadBanner failed - banner rectangle view is null"));
            return;
        }
        IronLog.ADAPTER_CALLBACK.error("can't play ad");
        bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSource.AD_UNIT.BANNER.toString(), getProviderName(), "can't play ad"));
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerError(String str, VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str + ", exception = " + vungleException);
        BannerSmashListener bannerSmashListener = this.mPlacementIdToBannerSmashListener.get(str);
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(getProviderName() + " loadBanner - exception = " + vungleException.getLocalizedMessage()));
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerClick(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        BannerSmashListener bannerSmashListener = this.mPlacementIdToBannerSmashListener.get(str);
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerAdClicked();
        }
    }

    @Override // com.ironsource.adapters.vungle.VungleBannerListener.BannerListener
    public void onBannerLeftApplication(String str) {
        IronLog.ADAPTER_CALLBACK.verbose("placementId = " + str);
        BannerSmashListener bannerSmashListener = this.mPlacementIdToBannerSmashListener.get(str);
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerAdLeftApplication();
        }
    }

    private void setInitState(EInitState eInitState) {
        IronLog.ADAPTER_API.verbose(":init state changed from " + mInitState + " to " + eInitState + ")");
        mInitState = eInitState;
    }

    private AdConfig createAdConfig() {
        AdConfig adConfig = new AdConfig();
        String str = mAdOrientation;
        if (str != null) {
            byte b = -1;
            int iHashCode = str.hashCode();
            if (iHashCode != -784136725) {
                if (iHashCode != -77725029) {
                    if (iHashCode == 1511893915 && str.equals(ORIENTATION_PORTRAIT)) {
                        b = 0;
                    }
                } else if (str.equals(ORIENTATION_LANDSCAPE)) {
                    b = 1;
                }
            } else if (str.equals(ORIENTATION_AUTO_ROTATE)) {
                b = 2;
            }
            if (b == 0) {
                adConfig.setAdOrientation(0);
            } else if (b == 1) {
                adConfig.setAdOrientation(1);
            } else if (b == 2) {
                adConfig.setAdOrientation(2);
            }
            IronLog.INTERNAL.verbose("setAdOrientation to " + adConfig.getAdOrientation());
        }
        return adConfig;
    }

    private EInitState getCurrentInitState() {
        return mInitState;
    }

    private void addInitiatedAdUnit(String str) {
        if (mInitiatedAdUnits == null) {
            mInitiatedAdUnits = new HashSet();
        }
        mInitiatedAdUnits.add(str);
    }

    private void initVungleSdk(String str) {
        if (mInitCalled.compareAndSet(false, true)) {
            Plugin.addWrapperInfo(VungleApiClient.WrapperFramework.ironsource, getVersion());
            setInitState(EInitState.INIT_IN_PROGRESS);
            initCallbackListeners.add(this);
            VungleSingletonAdapter.getInstance().addFirstInitiator(new WeakReference<>(this));
            Vungle.init(str, ContextProvider.getInstance().getApplicationContext(), VungleSingletonAdapter.getInstance());
        }
    }

    @Override // com.vungle.warren.InitCallback
    public void onSuccess() {
        IronLog.ADAPTER_CALLBACK.verbose("Succeeded to initialize SDK ");
        setInitState(EInitState.INIT_SUCCESS);
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackSuccess();
        }
        initCallbackListeners.clear();
    }

    @Override // com.vungle.warren.InitCallback
    public void onError(VungleException vungleException) {
        IronLog.ADAPTER_CALLBACK.verbose("Failed to initialize SDK");
        setInitState(EInitState.INIT_FAIL);
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackFailed(vungleException.getLocalizedMessage());
        }
        initCallbackListeners.clear();
    }

    @Override // com.vungle.warren.InitCallback
    public void onAutoCacheAdAvailable(String str) {
        IronLog.ADAPTER_CALLBACK.verbose(": Cache ad is available for placementId " + str);
        Iterator<INetworkInitCallbackListener> it = initCallbackListeners.iterator();
        while (it.hasNext()) {
            it.next().onNetworkInitCallbackLoadSuccess(str);
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        Boolean bool = mIsConsent;
        if (bool != null) {
            setConsent(bool.booleanValue());
        }
        Boolean bool2 = mCCPA;
        if (bool2 != null) {
            setCCPAValue(bool2.booleanValue());
        }
        Set<String> set = mInitiatedAdUnits;
        if (set != null) {
            if (set.contains(IronSourceConstants.REWARDED_VIDEO_AD_UNIT)) {
                for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mPlacementIdToRewardedVideoSmashListener.entrySet()) {
                    if (this.mProgrammaticPlacements.contains(entry.getKey())) {
                        entry.getValue().onRewardedVideoInitSuccess();
                    } else {
                        loadRewardedVideoAd(entry.getKey());
                    }
                }
            }
            if (mInitiatedAdUnits.contains("Interstitial")) {
                for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mPlacementIdToInterstitialSmashListener.entrySet()) {
                    if (entry2.getValue() != null) {
                        entry2.getValue().onInterstitialInitSuccess();
                    }
                }
            }
            if (mInitiatedAdUnits.contains(IronSourceConstants.BANNER_AD_UNIT)) {
                for (Map.Entry<String, BannerSmashListener> entry3 : this.mPlacementIdToBannerSmashListener.entrySet()) {
                    if (entry3.getValue() != null) {
                        entry3.getValue().onBannerInitSuccess();
                    }
                }
            }
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        Set<String> set = mInitiatedAdUnits;
        if (set != null) {
            if (set.contains(IronSourceConstants.REWARDED_VIDEO_AD_UNIT)) {
                for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mPlacementIdToRewardedVideoSmashListener.entrySet()) {
                    if (entry.getValue() != null) {
                        if (this.mProgrammaticPlacements.contains(entry.getKey())) {
                            entry.getValue().onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError(str, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        } else {
                            entry.getValue().onRewardedVideoAvailabilityChanged(false);
                        }
                    }
                }
            }
            if (mInitiatedAdUnits.contains("Interstitial")) {
                for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mPlacementIdToInterstitialSmashListener.entrySet()) {
                    if (entry2.getValue() != null) {
                        entry2.getValue().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Vungle failed to init: " + str, "Interstitial"));
                    }
                }
            }
            if (mInitiatedAdUnits.contains(IronSourceConstants.BANNER_AD_UNIT)) {
                for (Map.Entry<String, BannerSmashListener> entry3 : this.mPlacementIdToBannerSmashListener.entrySet()) {
                    if (entry3.getValue() != null) {
                        entry3.getValue().onBannerInitFailed(ErrorBuilder.buildInitFailedError("Vungle failed to init: " + str, IronSourceConstants.BANNER_AD_UNIT));
                    }
                }
            }
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackLoadSuccess(String str) {
        if (mInitiatedAdUnits.contains(IronSourceConstants.REWARDED_VIDEO_AD_UNIT)) {
            for (Map.Entry<String, RewardedVideoSmashListener> entry : this.mPlacementIdToRewardedVideoSmashListener.entrySet()) {
                if (entry.getKey().equals(str) && entry.getValue() != null && !this.mProgrammaticPlacements.contains(entry.getKey())) {
                    entry.getValue().onRewardedVideoAvailabilityChanged(true);
                }
            }
        }
        if (mInitiatedAdUnits.contains("Interstitial")) {
            for (Map.Entry<String, InterstitialSmashListener> entry2 : this.mPlacementIdToInterstitialSmashListener.entrySet()) {
                if (entry2.getKey().equals(str) && entry2.getValue() != null) {
                    entry2.getValue().onInterstitialAdReady();
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    private boolean isBannerSizeSupported(ISBannerSize iSBannerSize) {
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
            default:
                b = -1;
                break;
        }
        return b == 0 || b == 1 || b == 2 || b == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public AdConfig.AdSize getBannerSize(ISBannerSize iSBannerSize) {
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
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            return AdConfig.AdSize.BANNER;
        }
        if (b == 2) {
            return AdConfig.AdSize.VUNGLE_MREC;
        }
        if (b != 3) {
            return null;
        }
        return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getCurrentActiveActivity()) ? AdConfig.AdSize.BANNER_LEADERBOARD : AdConfig.AdSize.BANNER;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private FrameLayout.LayoutParams getBannerLayoutParams(ISBannerSize iSBannerSize) {
        byte b = 0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        String description = iSBannerSize.getDescription();
        switch (description.hashCode()) {
            case -387072689:
                if (!description.equals("RECTANGLE")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case 72205083:
                if (!description.equals("LARGE")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case 79011241:
                if (!description.equals("SMART")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case 1951953708:
                if (!description.equals("BANNER")) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 320), AdapterUtils.dpToPixels(currentActiveActivity, 50));
        } else if (b == 2) {
            layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 300), AdapterUtils.dpToPixels(currentActiveActivity, 250));
        } else if (b == 3) {
            if (AdapterUtils.isLargeScreen(currentActiveActivity)) {
                layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 728), AdapterUtils.dpToPixels(currentActiveActivity, 90));
            } else {
                layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(currentActiveActivity, 320), AdapterUtils.dpToPixels(currentActiveActivity, 50));
            }
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }

    private Map<String, Object> getBiddingData() {
        if (mInitState == EInitState.INIT_FAIL) {
            IronLog.INTERNAL.error("Returning null as token since init failed");
            return null;
        }
        String availableBidTokens = Vungle.getAvailableBidTokens(ContextProvider.getInstance().getApplicationContext(), 10);
        if (TextUtils.isEmpty(availableBidTokens)) {
            availableBidTokens = "";
        }
        String coreSDKVersion = getCoreSDKVersion();
        IronLog.ADAPTER_API.verbose("sdkVersion = " + coreSDKVersion);
        IronLog.ADAPTER_API.verbose("token = " + availableBidTokens);
        HashMap map = new HashMap();
        map.put(GeneralPropertiesWorker.SDK_VERSION, coreSDKVersion);
        map.put(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY, availableBidTokens);
        return map;
    }
}
