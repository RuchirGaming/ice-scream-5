package com.ironsource.adapters.inmobi;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import com.android.billingclient.api.BillingFlowParams;
import com.google.android.exoplayer2.C;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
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
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InMobiAdapter extends AbstractAdapter implements INetworkInitCallbackListener {
    public static int BN_FAILED_TO_RELOAD_ERROR_CODE = 103;
    private static final String GitHash = "9a898e189";
    private static final String VERSION = "4.3.9";
    private static String mConsentCollectingUserData;
    private final String ACCOUNT_ID;
    private final String PLACEMENT_ID;
    private ConcurrentHashMap<String, BannerSmashListener> mBannerPlacementToListenerMap;
    private ConcurrentHashMap<String, InterstitialSmashListener> mInterstitialPlacementToListenerMap;
    private ConcurrentHashMap<String, InMobiBanner> mPlacementToBannerAd;
    private ConcurrentHashMap<String, InMobiInterstitial> mPlacementToInterstitialAd;
    private ConcurrentHashMap<String, InMobiInterstitial> mPlacementToRewardedVideoAd;
    private CopyOnWriteArraySet<String> mProgrammaticPlacements;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mRewardedVideoPlacementToListenerMap;
    private static AtomicBoolean mAlreadyInitiated = new AtomicBoolean(false);
    private static InitState mInitState = InitState.INIT_STATE_NONE;
    private static HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    private enum InitState {
        INIT_STATE_NONE,
        INIT_STATE_IN_PROGRESS,
        INIT_STATE_SUCCESS,
        INIT_STATE_ERROR
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.9";
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackLoadSuccess(String str) {
    }

    public static InMobiAdapter startAdapter(String str) {
        return new InMobiAdapter(str);
    }

    private InMobiAdapter(String str) {
        super(str);
        this.ACCOUNT_ID = BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID;
        this.PLACEMENT_ID = "placementId";
        this.mPlacementToRewardedVideoAd = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementToListenerMap = new ConcurrentHashMap<>();
        this.mPlacementToInterstitialAd = new ConcurrentHashMap<>();
        this.mInterstitialPlacementToListenerMap = new ConcurrentHashMap<>();
        this.mPlacementToBannerAd = new ConcurrentHashMap<>();
        this.mBannerPlacementToListenerMap = new ConcurrentHashMap<>();
        this.mProgrammaticPlacements = new CopyOnWriteArraySet<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData("InMobi", "4.3.9");
        integrationData.activities = new String[]{"com.inmobi.ads.rendering.InMobiAdActivity"};
        integrationData.externalLibs = new ArrayList<>();
        integrationData.externalLibs.add(new Pair<>("com.squareup.picasso.Picasso", "picasso:2.71828"));
        return integrationData;
    }

    public static String getAdapterSDKVersion() {
        try {
            return InMobiSdk.getVersion();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return InMobiSdk.getVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        mConsentCollectingUserData = Boolean.toString(z);
        if (mAlreadyInitiated.get()) {
            IronLog.ADAPTER_API.info(getProviderName() + " consent = " + z);
            InMobiSdk.updateGDPRConsent(getConsentObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getExtrasMap() {
        HashMap map = new HashMap();
        map.put("tp", "c_supersonic");
        map.put("tp-ver", getVersion());
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init(Activity activity, String str, JSONObject jSONObject) {
        boolean zIsAdaptersDebugEnabled = false;
        if (mAlreadyInitiated.compareAndSet(false, true)) {
            IronLog.ADAPTER_API.verbose(getProviderName() + " initSDK");
            mInitState = InitState.INIT_STATE_IN_PROGRESS;
            try {
                zIsAdaptersDebugEnabled = isAdaptersDebugEnabled();
            } catch (NoSuchMethodError unused) {
            }
            InMobiSdk.setLogLevel(zIsAdaptersDebugEnabled ? InMobiSdk.LogLevel.DEBUG : InMobiSdk.LogLevel.NONE);
            initCallbackListeners.add(this);
            InMobiSdk.init(ContextProvider.getInstance().getCurrentActiveActivity(), str, getConsentObject(), new InMobiInitListener(jSONObject));
            return;
        }
        if (mInitState == InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
    }

    private class InMobiInitListener implements SdkInitializationListener {
        final JSONObject mConfig;

        public InMobiInitListener(JSONObject jSONObject) {
            this.mConfig = jSONObject;
        }

        @Override // com.inmobi.sdk.SdkInitializationListener
        public void onInitializationComplete(Error error) {
            if (error == null) {
                InitState unused = InMobiAdapter.mInitState = InitState.INIT_STATE_SUCCESS;
                Iterator it = InMobiAdapter.initCallbackListeners.iterator();
                while (it.hasNext()) {
                    ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackSuccess();
                }
                InMobiAdapter.initCallbackListeners.clear();
                return;
            }
            InitState unused2 = InMobiAdapter.mInitState = InitState.INIT_STATE_ERROR;
            Iterator it2 = InMobiAdapter.initCallbackListeners.iterator();
            while (it2.hasNext()) {
                ((INetworkInitCallbackListener) it2.next()).onNetworkInitCallbackFailed(error.getMessage());
            }
            InMobiAdapter.initCallbackListeners.clear();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, final JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        String strOptString = jSONObject.optString("placementId");
        final String strOptString2 = jSONObject.optString(BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID);
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + jSONObject.optString("placementId") + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + jSONObject.optString("placementId") + ">");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: empty account ID <" + jSONObject.optString("placementId") + ">");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        this.mRewardedVideoPlacementToListenerMap.put(strOptString, rewardedVideoSmashListener);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                InMobiAdapter.this.init(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString2, jSONObject);
            }
        });
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.ADAPTER_API.verbose("initRewardedVideo: " + getProviderName() + " load rv " + strOptString);
            loadRewardedVideo(strOptString, null);
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.ADAPTER_API.verbose("initRewardedVideo - onRewardedVideoAvailabilityChanged(false)");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initRewardedVideoForBidding(String str, String str2, final JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        String strOptString = jSONObject.optString("placementId");
        final String strOptString2 = jSONObject.optString(BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID);
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + jSONObject.optString("placementId") + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("invalid placement ID - " + jSONObject.optString("placementId"), IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("empty accountId for placementID" + jSONObject.optString("placementId"), IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        this.mRewardedVideoPlacementToListenerMap.put(strOptString, rewardedVideoSmashListener);
        this.mProgrammaticPlacements.add(strOptString);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                InMobiAdapter.this.init(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString2, jSONObject);
            }
        });
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.ADAPTER_API.verbose("initRewardedVideo: " + getProviderName() + " load rv " + strOptString);
            rewardedVideoSmashListener.onRewardedVideoInitSuccess();
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.ADAPTER_API.verbose("initRewardedVideo - onRewardedVideoInitFailed");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("inmobi Sdk failed to initiate", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadRewardedVideo(jSONObject.optString("placementId"), null);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadRewardedVideoForBidding(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener, String str) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadRewardedVideo(jSONObject.optString("placementId"), str);
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        InMobiInterstitial inMobiInterstitial = this.mPlacementToRewardedVideoAd.get(jSONObject.optString("placementId"));
        return inMobiInterstitial != null && inMobiInterstitial.isReady();
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        final String strOptString = jSONObject.optString("placementId");
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + jSONObject.optString("placementId") + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null placementId <" + jSONObject.optString("placementId") + ">");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        final InMobiInterstitial inMobiInterstitial = this.mPlacementToRewardedVideoAd.get(strOptString);
        if (inMobiInterstitial == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null inMobiRewardedVideo <" + jSONObject.optString("placementId") + ">");
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildGenericError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        if (!inMobiInterstitial.isReady()) {
            IronLog.INTERNAL.error(getProviderName() + " failed: InMobi ad isn't ready <" + jSONObject.optString("placementId") + ">");
            rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildGenericError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                IronLog.ADAPTER_API.verbose("show InMobi ad with placementId: " + strOptString);
                inMobiInterstitial.show();
            }
        });
    }

    private void loadRewardedVideo(final String str, final String str2) {
        IronLog.ADAPTER_API.verbose("loadRewardedVideo with placement id: " + str);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                IronLog.ADAPTER_API.verbose("create InMobi ad with placementId: " + str);
                InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(ContextProvider.getInstance().getCurrentActiveActivity(), Long.valueOf(Long.parseLong(str)).longValue(), new InMobiRewardedVideoListener(str));
                InMobiAdapter.this.mPlacementToRewardedVideoAd.put(str, inMobiInterstitial);
                IronLog.ADAPTER_API.verbose("loadRewardedVideo InMobi ad with placementId: " + str);
                String str3 = str2;
                if (str3 == null) {
                    inMobiInterstitial.setExtras(InMobiAdapter.this.getExtrasMap());
                    inMobiInterstitial.load();
                    return;
                }
                try {
                    inMobiInterstitial.load(str3.getBytes(C.UTF8_NAME));
                } catch (UnsupportedEncodingException unused) {
                    IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, InMobiAdapter.this.getProviderName(), "Couldn't parse server data for placementId = " + str);
                    if (InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.containsKey(str)) {
                        ((RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(str)).onRewardedVideoLoadFailed(ironSourceErrorBuildLoadFailedError);
                    }
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    private class InMobiRewardedVideoListener extends InterstitialAdEventListener {
        private String mPlacementId;

        @Override // com.inmobi.media.bg
        public /* bridge */ /* synthetic */ void onAdClicked(InMobiInterstitial inMobiInterstitial, Map map) {
            onAdClicked2(inMobiInterstitial, (Map<Object, Object>) map);
        }

        private InMobiRewardedVideoListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onRewardsUnlocked(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdRewarded();
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDisplayed(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdOpened();
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdClosed();
            }
        }

        /* JADX INFO: renamed from: onAdClicked, reason: avoid collision after fix types in other method */
        public void onAdClicked2(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAdClicked();
            }
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
            }
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
            String str;
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
            RewardedVideoSmashListener rewardedVideoSmashListener = (RewardedVideoSmashListener) InMobiAdapter.this.mRewardedVideoPlacementToListenerMap.get(this.mPlacementId);
            if (inMobiAdRequestStatus != null) {
                str = inMobiAdRequestStatus.getMessage() + "( " + inMobiAdRequestStatus.getStatusCode().toString() + " )";
            } else {
                str = "Rewarded video failed to load (InMobiAdRequestStatus is null)";
            }
            IronLog.ADAPTER_CALLBACK.error("adapterError = " + str);
            if (rewardedVideoSmashListener != null) {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(ErrorBuilder.buildLoadFailedError(str));
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " rewarded video, placementID <" + this.mPlacementId + ">");
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        initInterstitialInternal(jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        initInterstitialInternal(jSONObject, interstitialSmashListener);
    }

    private void initInterstitialInternal(final JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString("placementId");
        final String strOptString2 = jSONObject.optString(BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID);
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + jSONObject.optString("placementId") + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + jSONObject.optString("placementId") + ">");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Invalid placement Id", "Interstitial"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: empty account ID <" + jSONObject.optString("placementId") + ">");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError(" Empty account ID", "Interstitial"));
            return;
        }
        this.mInterstitialPlacementToListenerMap.put(strOptString, interstitialSmashListener);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                InMobiAdapter.this.init(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString2, jSONObject);
            }
        });
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.ADAPTER_API.info(getProviderName() + "onInterstitialInitSuccess with placementId:" + strOptString);
            interstitialSmashListener.onInterstitialInitSuccess();
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.ADAPTER_API.info(getProviderName() + "onInterstitialInitFailed with placementId:" + strOptString);
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Init Failed", "Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadInterstitialInternal(jSONObject, interstitialSmashListener, null);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadInterstitialForBidding(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, String str) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadInterstitialInternal(jSONObject, interstitialSmashListener, str);
    }

    private void loadInterstitialInternal(final JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener, final String str) {
        final String strOptString = jSONObject.optString("placementId");
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + strOptString + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + strOptString + ">");
            interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError("Interstitial"));
            return;
        }
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                IronLog.ADAPTER_API.verbose(InMobiAdapter.this.getProviderName() + " create InMobi ad with placement:<" + strOptString + ">");
                InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(ContextProvider.getInstance().getCurrentActiveActivity(), Long.valueOf(jSONObject.optLong("placementId")).longValue(), new InMobiInterstitialListener(strOptString));
                InMobiAdapter.this.mPlacementToInterstitialAd.put(strOptString, inMobiInterstitial);
                IronLog.ADAPTER_API.verbose(InMobiAdapter.this.getProviderName() + "loadInterstitial InMobi ad with placement:<" + strOptString + ">");
                String str2 = str;
                if (str2 == null) {
                    inMobiInterstitial.setExtras(InMobiAdapter.this.getExtrasMap());
                    inMobiInterstitial.load();
                    return;
                }
                try {
                    inMobiInterstitial.load(str2.getBytes(C.UTF8_NAME));
                } catch (UnsupportedEncodingException unused) {
                    IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("Interstitial", InMobiAdapter.this.getProviderName(), "Couldn't parse server data for placementId = " + strOptString);
                    if (InMobiAdapter.this.mInterstitialPlacementToListenerMap.containsKey(strOptString)) {
                        ((InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(strOptString)).onInterstitialAdLoadFailed(ironSourceErrorBuildLoadFailedError);
                    }
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        final String strOptString = jSONObject.optString("placementId");
        if (interstitialSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null listener <" + jSONObject.optString("placementId") + ">");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + jSONObject.optString("placementId") + ">");
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildGenericError("Interstitial"));
            return;
        }
        final InMobiInterstitial inMobiInterstitial = this.mPlacementToInterstitialAd.get(strOptString);
        if (inMobiInterstitial == null) {
            IronLog.INTERNAL.error(getProviderName() + " failed: null inMobiInterstitial <" + jSONObject.optString("placementId") + ">");
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildGenericError("Interstitial"));
            return;
        }
        if (!inMobiInterstitial.isReady()) {
            IronLog.INTERNAL.error(getProviderName() + " failed: inMobiInterstitial isn't ready <" + jSONObject.optString("placementId") + ">");
            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildGenericError("Interstitial"));
            return;
        }
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                IronLog.ADAPTER_API.verbose(InMobiAdapter.this.getProviderName() + "showInterstitial InMobi ad <" + strOptString + ">");
                inMobiInterstitial.show();
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        InMobiInterstitial inMobiInterstitial = this.mPlacementToInterstitialAd.get(jSONObject.optString("placementId"));
        return inMobiInterstitial != null && inMobiInterstitial.isReady();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    private class InMobiInterstitialListener extends InterstitialAdEventListener {
        private final String mPlacementId;

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onRewardsUnlocked(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
        }

        @Override // com.inmobi.media.bg
        public /* bridge */ /* synthetic */ void onAdClicked(InMobiInterstitial inMobiInterstitial, Map map) {
            onAdClicked2(inMobiInterstitial, (Map<Object, Object>) map);
        }

        private InMobiInterstitialListener(String str) {
            this.mPlacementId = str;
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDisplayed(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdOpened();
                interstitialSmashListener.onInterstitialAdShowSucceeded();
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdClosed();
            }
        }

        /* JADX INFO: renamed from: onAdClicked, reason: avoid collision after fix types in other method */
        public void onAdClicked2(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdClicked();
            }
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdReady();
            }
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
            String str;
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
            InterstitialSmashListener interstitialSmashListener = (InterstitialSmashListener) InMobiAdapter.this.mInterstitialPlacementToListenerMap.get(this.mPlacementId);
            if (inMobiAdRequestStatus != null) {
                str = inMobiAdRequestStatus.getMessage() + "( " + inMobiAdRequestStatus.getStatusCode().toString() + " )";
            } else {
                str = "interstitial failed to load (InMobiAdRequestStatus is null)";
            }
            IronLog.ADAPTER_CALLBACK.error("adapterError = " + str);
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialAdLoadFailed(ErrorBuilder.buildLoadFailedError(str));
            }
        }

        @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
        public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " interstitial, placementID <" + this.mPlacementId + ">");
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void initBanners(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        initBannersInternal(jSONObject, bannerSmashListener);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initBannerForBidding(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        initBannersInternal(jSONObject, bannerSmashListener);
    }

    private void initBannersInternal(final JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString("placementId");
        final String strOptString2 = jSONObject.optString(BillingFlowParams.EXTRA_PARAM_KEY_ACCOUNT_ID);
        if (bannerSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " listener == null");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + jSONObject.optString("placementId") + ">");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Invalid placement Id", IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid account ID <" + jSONObject.optString("placementId") + ">");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Empty account ID", IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        this.mBannerPlacementToListenerMap.put(strOptString, bannerSmashListener);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                InMobiAdapter.this.init(ContextProvider.getInstance().getCurrentActiveActivity(), strOptString2, jSONObject);
            }
        });
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.ADAPTER_API.verbose("initBanners: succeeded with placementId - " + strOptString);
            bannerSmashListener.onBannerInitSuccess();
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.ADAPTER_API.verbose("initBanners: failed with placementId - " + strOptString);
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Init Failed", IronSourceConstants.BANNER_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void loadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadBannerInternal(ironSourceBannerLayout, jSONObject, bannerSmashListener, null);
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadBannerForBidding(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener, String str) {
        IronLog.ADAPTER_API.info(getProviderName() + " <" + jSONObject.optString("placementId") + ">");
        loadBannerInternal(ironSourceBannerLayout, jSONObject, bannerSmashListener, str);
    }

    private void loadBannerInternal(IronSourceBannerLayout ironSourceBannerLayout, final JSONObject jSONObject, final BannerSmashListener bannerSmashListener, final String str) {
        final String strOptString = jSONObject.optString("placementId");
        if (bannerSmashListener == null) {
            IronLog.INTERNAL.error(getProviderName() + " listener == null");
            return;
        }
        if (!isValidPlacementId(strOptString)) {
            IronLog.INTERNAL.error(getProviderName() + " failed: invalid placement ID <" + jSONObject.optString("placementId") + ">");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        if (ironSourceBannerLayout == null) {
            IronLog.INTERNAL.error(getProviderName() + " banner == null");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        final Size dPSize = getDPSize(ironSourceBannerLayout.getSize(), AdapterUtils.isLargeScreen(ContextProvider.getInstance().getCurrentActiveActivity()));
        if (dPSize == null) {
            IronLog.INTERNAL.error(getProviderName() + " dpSize == null");
            bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize("InMobi"));
            return;
        }
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(ContextProvider.getInstance().getCurrentActiveActivity(), dPSize.getWidth()), AdapterUtils.dpToPixels(ContextProvider.getInstance().getCurrentActiveActivity(), dPSize.getHeight()));
                    layoutParams.gravity = 17;
                    InMobiBanner inMobiBanner = new InMobiBanner(ContextProvider.getInstance().getCurrentActiveActivity(), Long.valueOf(jSONObject.optLong("placementId")).longValue());
                    inMobiBanner.setListener(new InMobiBannerListener(strOptString, layoutParams));
                    inMobiBanner.setBannerSize(dPSize.getWidth(), dPSize.getHeight());
                    InMobiAdapter.this.mPlacementToBannerAd.put(strOptString, inMobiBanner);
                    IronLog.ADAPTER_API.verbose("loadBanner InMobi ad");
                    if (str == null) {
                        inMobiBanner.setExtras(InMobiAdapter.this.getExtrasMap());
                        inMobiBanner.load();
                    } else {
                        try {
                            inMobiBanner.load(str.getBytes(C.UTF8_NAME));
                        } catch (UnsupportedEncodingException unused) {
                            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(IronSourceConstants.BANNER_AD_UNIT, InMobiAdapter.this.getProviderName(), "Couldn't parse server data for placementId = " + strOptString);
                            if (InMobiAdapter.this.mBannerPlacementToListenerMap.containsKey(strOptString)) {
                                ((BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(strOptString)).onBannerAdLoadFailed(ironSourceErrorBuildLoadFailedError);
                            }
                        }
                    }
                } catch (Exception e) {
                    bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("InMobiAdapter loadBanner exception " + e.getMessage()));
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getBannerBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        final String strOptString = jSONObject.optString("placementId");
        IronLog.ADAPTER_API.info(getProviderName() + " <" + strOptString + ">");
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.inmobi.InMobiAdapter.10
            @Override // java.lang.Runnable
            public void run() {
                InMobiBanner inMobiBanner = (InMobiBanner) InMobiAdapter.this.mPlacementToBannerAd.get(strOptString);
                if (inMobiBanner != null) {
                    IronLog.ADAPTER_API.verbose("reloadBanner: " + InMobiAdapter.this.getProviderName() + " reload bn " + strOptString.toString());
                    inMobiBanner.load();
                    return;
                }
                IronLog.INTERNAL.error("reloadBanner: " + InMobiAdapter.this.getProviderName() + " failed - banner is null for placement <" + strOptString.toString() + ">");
                BannerSmashListener bannerSmashListener2 = (BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(strOptString);
                if (bannerSmashListener2 != null) {
                    String str = InMobiAdapter.this.getProviderName() + " banner, reloadBanner failed placementID <" + strOptString + ">";
                    IronLog.INTERNAL.info(str);
                    bannerSmashListener2.onBannerAdLoadFailed(new IronSourceError(InMobiAdapter.BN_FAILED_TO_RELOAD_ERROR_CODE, str));
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("placementId");
        IronLog.ADAPTER_API.info(getProviderName() + " <" + strOptString + ">");
        InMobiBanner inMobiBanner = this.mPlacementToBannerAd.get(strOptString);
        if (inMobiBanner != null) {
            IronLog.ADAPTER_API.verbose(getProviderName() + " < destroyBanner InMobi ad, with placementId - " + strOptString + ">");
            inMobiBanner.destroy();
            this.mPlacementToBannerAd.remove(strOptString);
        }
    }

    private class InMobiBannerListener extends BannerAdEventListener {
        private final FrameLayout.LayoutParams mLayoutParams;
        private final String mPlacementId;

        private InMobiBannerListener(String str, FrameLayout.LayoutParams layoutParams) {
            this.mLayoutParams = layoutParams;
            this.mPlacementId = str;
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadSucceeded(InMobiBanner inMobiBanner, AdMetaInfo adMetaInfo) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " banner, placementID <" + this.mPlacementId.toString() + ">");
            BannerSmashListener bannerSmashListener = (BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(this.mPlacementId);
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLoaded(inMobiBanner, this.mLayoutParams);
            }
        }

        @Override // com.inmobi.media.bg
        public void onAdLoadFailed(InMobiBanner inMobiBanner, InMobiAdRequestStatus inMobiAdRequestStatus) {
            IronSourceError ironSourceErrorBuildLoadFailedError;
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " banner, onAdLoadFailed placementID <" + this.mPlacementId + "> with error: " + inMobiAdRequestStatus.getMessage());
            if (inMobiAdRequestStatus != null) {
                String str = inMobiAdRequestStatus.getMessage() + "( " + inMobiAdRequestStatus.getStatusCode().toString() + " )";
                if (inMobiAdRequestStatus.getStatusCode() == InMobiAdRequestStatus.StatusCode.NO_FILL) {
                    ironSourceErrorBuildLoadFailedError = new IronSourceError(606, str);
                } else {
                    ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(str);
                }
            } else {
                ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("Banner failed to load (InMobiAdRequestStatus is null)");
            }
            IronLog.ADAPTER_CALLBACK.error("adapterError = " + ironSourceErrorBuildLoadFailedError);
            BannerSmashListener bannerSmashListener = (BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(this.mPlacementId);
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLoadFailed(ironSourceErrorBuildLoadFailedError);
            }
        }

        @Override // com.inmobi.ads.listeners.BannerAdEventListener
        public void onAdDisplayed(InMobiBanner inMobiBanner) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " banner, placementID <" + this.mPlacementId.toString() + ">");
        }

        @Override // com.inmobi.media.bg
        public void onAdClicked(InMobiBanner inMobiBanner, Map map) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " banner, placementID <" + this.mPlacementId.toString() + ">");
            BannerSmashListener bannerSmashListener = (BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(this.mPlacementId);
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdClicked();
            }
        }

        @Override // com.inmobi.ads.listeners.BannerAdEventListener
        public void onUserLeftApplication(InMobiBanner inMobiBanner) {
            IronLog.ADAPTER_CALLBACK.info(InMobiAdapter.this.getProviderName() + " banner, placementID <" + this.mPlacementId.toString() + ">");
            BannerSmashListener bannerSmashListener = (BannerSmashListener) InMobiAdapter.this.mBannerPlacementToListenerMap.get(this.mPlacementId);
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerAdLeftApplication();
            }
        }
    }

    private boolean isValidPlacementId(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private JSONObject getConsentObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(mConsentCollectingUserData)) {
                jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, mConsentCollectingUserData);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    private Size getDPSize(ISBannerSize iSBannerSize, boolean z) {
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
        int i = 50;
        int i2 = 320;
        if (b == 0 || b == 1) {
            return new Size(i2, i);
        }
        if (b == 2) {
            return new Size(300, 250);
        }
        if (b != 3) {
            if (b != 4) {
                return null;
            }
            return new Size(iSBannerSize.getWidth(), iSBannerSize.getHeight());
        }
        if (z) {
            return new Size(728, 90);
        }
        return new Size(i2, i);
    }

    private class Size {
        private int mHeight;
        private int mWidth;

        private Size(int i, int i2) {
            this.mWidth = i;
            this.mHeight = i2;
        }

        int getWidth() {
            return this.mWidth;
        }

        int getHeight() {
            return this.mHeight;
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        for (String str : this.mRewardedVideoPlacementToListenerMap.keySet()) {
            if (this.mProgrammaticPlacements.contains(str)) {
                this.mRewardedVideoPlacementToListenerMap.get(str).onRewardedVideoInitSuccess();
            } else {
                loadRewardedVideo(str, null);
            }
        }
        Iterator<InterstitialSmashListener> it = this.mInterstitialPlacementToListenerMap.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitSuccess();
        }
        Iterator<BannerSmashListener> it2 = this.mBannerPlacementToListenerMap.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitSuccess();
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        String str2 = "init failed:" + str;
        for (String str3 : this.mRewardedVideoPlacementToListenerMap.keySet()) {
            if (this.mProgrammaticPlacements.contains(str3)) {
                this.mRewardedVideoPlacementToListenerMap.get(str3).onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError(str, IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                this.mRewardedVideoPlacementToListenerMap.get(str3).onRewardedVideoAvailabilityChanged(false);
            }
        }
        Iterator<InterstitialSmashListener> it = this.mInterstitialPlacementToListenerMap.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, str2));
        }
        Iterator<BannerSmashListener> it2 = this.mBannerPlacementToListenerMap.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, str2));
        }
    }

    private Map<String, Object> getBiddingData() {
        if (mInitState != InitState.INIT_STATE_SUCCESS) {
            IronLog.INTERNAL.verbose("returning null as token since init did not finish");
            return null;
        }
        String token = InMobiSdk.getToken(getExtrasMap(), "");
        String str = TextUtils.isEmpty(token) ? "" : token;
        IronLog.ADAPTER_API.verbose("token = " + str);
        HashMap map = new HashMap();
        map.put(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY, str);
        return map;
    }
}
