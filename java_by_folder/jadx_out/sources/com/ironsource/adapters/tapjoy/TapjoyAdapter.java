package com.ironsource.adapters.tapjoy;

import android.app.Activity;
import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyAuctionFlags;
import com.tapjoy.TapjoyConnectFlag;
import com.tapjoy.TapjoyLog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TapjoyAdapter extends AbstractAdapter implements TJPlacementListener, TJPlacementVideoListener, INetworkInitCallbackListener {
    private static final String GitHash = "6b2aa9391";
    private static final String VERSION = "4.1.16";
    private final int LOAD_ERROR_NOT_AVAILABLE;
    private final String PLACEMENT_NAME;
    private final int PROG_LOAD_ERROR_GET_PLACEMENT;
    private final String SDK_KEY;
    private ConcurrentHashMap<String, TJPlacement> mInterstitialPlacementToAd;
    private ConcurrentHashMap<String, Boolean> mInterstitialPlacementToIsReady;
    private ConcurrentHashMap<String, InterstitialSmashListener> mInterstitialPlacementToListener;
    private CopyOnWriteArraySet<String> mProgrammaticPlacements;
    private ConcurrentHashMap<String, TJPlacement> mRewardedVideoPlacementToAd;
    private ConcurrentHashMap<String, Boolean> mRewardedVideoPlacementToIsReady;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> mRewardedVideoPlacementToListener;
    private String userId;
    private static TJPrivacyPolicy tjPrivacyPolicy = Tapjoy.getPrivacyPolicy();
    private static ExecutorService mThreadPool = Executors.newSingleThreadExecutor();
    private static AtomicBoolean mWasInitCalled = new AtomicBoolean(false);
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
        return "4.1.16";
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackLoadSuccess(String str) {
    }

    public static TapjoyAdapter startAdapter(String str) {
        return new TapjoyAdapter(str);
    }

    private TapjoyAdapter(String str) {
        super(str);
        this.SDK_KEY = AppLovinUtils.ServerParameterKeys.SDK_KEY;
        this.PLACEMENT_NAME = "placementName";
        this.PROG_LOAD_ERROR_GET_PLACEMENT = 5000;
        this.LOAD_ERROR_NOT_AVAILABLE = IronSourceConstants.errorCode_biddingDataException;
        IronLog.INTERNAL.verbose("");
        this.mInterstitialPlacementToAd = new ConcurrentHashMap<>();
        this.mInterstitialPlacementToListener = new ConcurrentHashMap<>();
        this.mInterstitialPlacementToIsReady = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementToListener = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementToAd = new ConcurrentHashMap<>();
        this.mRewardedVideoPlacementToIsReady = new ConcurrentHashMap<>();
        this.mProgrammaticPlacements = new CopyOnWriteArraySet<>();
        this.mLWSSupportState = LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_INSTANCE;
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData("Tapjoy", "4.1.16");
        integrationData.activities = new String[]{"com.tapjoy.TJAdUnitActivity", "com.tapjoy.TJContentActivity"};
        return integrationData;
    }

    public static String getAdapterSDKVersion() {
        try {
            return Tapjoy.getVersion();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return Tapjoy.getVersion();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(boolean z) {
        IronLog.ADAPTER_API.verbose("setUserConsent = " + z);
        tjPrivacyPolicy.setUserConsent(z ? "1" : "0");
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setMetaData(String str, String str2) {
        IronLog.ADAPTER_API.verbose("key = " + str + ", value = " + str2);
        if (MetaDataUtils.isValidCCPAMetaData(str, str2)) {
            setCCPAValue(MetaDataUtils.getMetaDataBooleanValue(str2));
        }
    }

    private void setCCPAValue(boolean z) {
        IronLog.ADAPTER_API.verbose("value = " + z);
        tjPrivacyPolicy.setUSPrivacy(z ? "1YY-" : "1YN-");
    }

    private void initSDK(String str, String str2) {
        this.userId = str;
        if (mWasInitCalled.compareAndSet(false, true)) {
            mInitState = InitState.INIT_STATE_IN_PROGRESS;
            IronLog.ADAPTER_API.verbose("initSDK - sdkKey = " + str2);
            Hashtable hashtable = new Hashtable();
            if (isAdaptersDebugEnabled()) {
                hashtable.put(TapjoyConnectFlag.ENABLE_LOGGING, "true");
                Tapjoy.setDebugEnabled(true);
                TapjoyLog.setDebugEnabled(true);
            } else {
                hashtable.put(TapjoyConnectFlag.ENABLE_LOGGING, "false");
                Tapjoy.setDebugEnabled(false);
                TapjoyLog.setDebugEnabled(false);
            }
            initCallbackListeners.add(this);
            Tapjoy.connect(ContextProvider.getInstance().getApplicationContext(), str2, hashtable, new TJConnectListener() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.1
                @Override // com.tapjoy.TJConnectListener
                public void onConnectSuccess() {
                    IronLog.ADAPTER_CALLBACK.verbose("onConnectSuccess");
                    InitState unused = TapjoyAdapter.mInitState = InitState.INIT_STATE_SUCCESS;
                    Iterator it = TapjoyAdapter.initCallbackListeners.iterator();
                    while (it.hasNext()) {
                        ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackSuccess();
                    }
                    TapjoyAdapter.initCallbackListeners.clear();
                }

                @Override // com.tapjoy.TJConnectListener
                public void onConnectFailure() {
                    IronLog.ADAPTER_CALLBACK.verbose("onConnectFailure");
                    InitState unused = TapjoyAdapter.mInitState = InitState.INIT_STATE_ERROR;
                    Iterator it = TapjoyAdapter.initCallbackListeners.iterator();
                    while (it.hasNext()) {
                        ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackFailed(null);
                    }
                    TapjoyAdapter.initCallbackListeners.clear();
                }
            });
            return;
        }
        if (mInitState == InitState.INIT_STATE_IN_PROGRESS) {
            initCallbackListeners.add(this);
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        if (!TextUtils.isEmpty(this.userId)) {
            IronLog.ADAPTER_API.verbose("setUserID to " + this.userId);
            Tapjoy.setUserID(this.userId);
        }
        Tapjoy.setActivity(ContextProvider.getInstance().getCurrentActiveActivity());
        Iterator<InterstitialSmashListener> it = this.mInterstitialPlacementToListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitSuccess();
        }
        for (String str : this.mRewardedVideoPlacementToListener.keySet()) {
            RewardedVideoSmashListener rewardedVideoSmashListener = this.mRewardedVideoPlacementToListener.get(str);
            if (this.mProgrammaticPlacements.contains(str)) {
                rewardedVideoSmashListener.onRewardedVideoInitSuccess();
            } else {
                loadVideo(str, rewardedVideoSmashListener);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        Iterator<InterstitialSmashListener> it = this.mInterstitialPlacementToListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Tapjoy sdk init failed", "Interstitial"));
        }
        for (String str2 : this.mRewardedVideoPlacementToListener.keySet()) {
            RewardedVideoSmashListener rewardedVideoSmashListener = this.mRewardedVideoPlacementToListener.get(str2);
            if (this.mProgrammaticPlacements.contains(str2)) {
                rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Tapjoy sdk init failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            }
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getRewardedVideoBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadRewardedVideoForBidding(JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener, final String str) {
        final String strOptString = jSONObject.optString("placementName");
        mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                TJPlacement auctionPlacement = TapjoyAdapter.this.getAuctionPlacement(strOptString, str);
                auctionPlacement.setVideoListener(TapjoyAdapter.this);
                if (auctionPlacement != null) {
                    TapjoyAdapter.this.mRewardedVideoPlacementToAd.put(strOptString, auctionPlacement);
                    IronLog.ADAPTER_API.verbose("loadRewardedVideoForBidding - requestContent - requestContent = " + strOptString);
                    auctionPlacement.requestContent();
                    return;
                }
                IronLog.ADAPTER_API.verbose("loadRewardedVideoForBidding - onRewardedVideoAvailabilityChanged(false) - TJPlacement is null");
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(5000, "Load error"));
            }
        });
    }

    private void loadVideo(final String str, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                TJPlacement placement = TapjoyAdapter.this.getPlacement(str);
                placement.setVideoListener(TapjoyAdapter.this);
                if (placement != null) {
                    TapjoyAdapter.this.mRewardedVideoPlacementToAd.put(str, placement);
                    IronLog.ADAPTER_API.verbose("loadVideo - requestContent - placementName = " + str);
                    placement.requestContent();
                    return;
                }
                IronLog.ADAPTER_API.verbose("loadVideo - onRewardedVideoAvailabilityChanged(false) - TJPlacement is null");
                rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                try {
                    rewardedVideoSmashListener.onRewardedVideoLoadFailed(new IronSourceError(5000, "Load error"));
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initRewardedVideoForBidding(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        if (rewardedVideoSmashListener == null) {
            IronLog.INTERNAL.error("listener == null");
            return;
        }
        String strOptString = jSONObject.optString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        String strOptString2 = jSONObject.optString("placementName");
        if (TextUtils.isEmpty(strOptString)) {
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing sdkKey", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("Missing placementId", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        this.mRewardedVideoPlacementToListener.put(strOptString2, rewardedVideoSmashListener);
        this.mProgrammaticPlacements.add(strOptString2);
        initSDK(str2, strOptString);
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.INTERNAL.verbose("onRewardedVideoInitSuccess");
            rewardedVideoSmashListener.onRewardedVideoInitSuccess();
        } else if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.INTERNAL.verbose("onRewardedVideoInitFailed - SDK not connected");
            rewardedVideoSmashListener.onRewardedVideoInitFailed(ErrorBuilder.buildInitFailedError("sdk not connected", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        String strOptString2 = jSONObject.optString("placementName");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("empty sdkKey");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error("empty placementName");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        this.mRewardedVideoPlacementToListener.put(strOptString2, rewardedVideoSmashListener);
        this.mRewardedVideoPlacementToIsReady.put(strOptString2, false);
        initSDK(str2, strOptString);
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.INTERNAL.verbose("loadVideo - placementName = " + strOptString2);
            loadVideo(strOptString2, rewardedVideoSmashListener);
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.INTERNAL.verbose("onRewardedVideoAvailabilityChanged(false)");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        final String strOptString = jSONObject.optString("placementName");
        this.mRewardedVideoPlacementToIsReady.put(strOptString, false);
        mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                if (!TapjoyAdapter.this.mRewardedVideoPlacementToAd.containsKey(strOptString)) {
                    if (TapjoyAdapter.this.mRewardedVideoPlacementToListener.containsKey(strOptString)) {
                        IronLog.ADAPTER_API.verbose("fetchRewardedVideoForAutomaticLoad - onRewardedVideoAvailabilityChanged(false) - placementName = " + strOptString);
                        ((RewardedVideoSmashListener) TapjoyAdapter.this.mRewardedVideoPlacementToListener.get(strOptString)).onRewardedVideoAvailabilityChanged(false);
                        return;
                    }
                    return;
                }
                IronLog.ADAPTER_API.verbose("fetchRewardedVideoForAutomaticLoad - requestContent - placementName = " + strOptString);
                ((TJPlacement) TapjoyAdapter.this.mRewardedVideoPlacementToAd.get(strOptString)).requestContent();
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        this.mRewardedVideoPlacementToIsReady.put(jSONObject.optString("placementName"), false);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("placementName");
                if (TapjoyAdapter.this.mRewardedVideoPlacementToAd.containsKey(strOptString) && ((TJPlacement) TapjoyAdapter.this.mRewardedVideoPlacementToAd.get(strOptString)).isContentReady()) {
                    IronLog.ADAPTER_API.verbose("showRewardedVideo - showContent - placementName = " + strOptString);
                    ((TJPlacement) TapjoyAdapter.this.mRewardedVideoPlacementToAd.get(strOptString)).showContent();
                    return;
                }
                if (rewardedVideoSmashListener != null) {
                    IronLog.ADAPTER_API.verbose("showRewardedVideo - onRewardedVideoAdShowFailed - placementName = " + strOptString);
                    rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                    rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                }
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("placementName");
        return this.mRewardedVideoPlacementToIsReady.containsKey(strOptString) && this.mRewardedVideoPlacementToIsReady.get(strOptString).booleanValue();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public Map<String, Object> getInterstitialBiddingData(JSONObject jSONObject) {
        return getBiddingData();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void initInterstitialForBidding(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        initInterstitial(str, str2, jSONObject, interstitialSmashListener);
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        String strOptString = jSONObject.optString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        String strOptString2 = jSONObject.optString("placementName");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.INTERNAL.error("onInterstitialInitFailed - missing params: sdkKey is empty");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params", "Interstitial"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            IronLog.INTERNAL.error("onInterstitialInitFailed - missing params: placementName is empty");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params", "Interstitial"));
            return;
        }
        this.mInterstitialPlacementToListener.put(strOptString2, interstitialSmashListener);
        initSDK(str2, strOptString);
        if (mInitState == InitState.INIT_STATE_SUCCESS) {
            IronLog.INTERNAL.verbose("onInterstitialInitSuccess - placementName = " + strOptString2);
            interstitialSmashListener.onInterstitialInitSuccess();
            return;
        }
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.INTERNAL.verbose("onInterstitialInitFailed - placementName = " + strOptString2);
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Init Failed", "Interstitial"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public void loadInterstitialForBidding(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener, final String str) {
        this.mInterstitialPlacementToIsReady.put(jSONObject.optString("placementName"), false);
        mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("placementName");
                TJPlacement auctionPlacement = TapjoyAdapter.this.getAuctionPlacement(strOptString, str);
                auctionPlacement.setVideoListener(TapjoyAdapter.this);
                if (auctionPlacement != null) {
                    TapjoyAdapter.this.mInterstitialPlacementToAd.put(strOptString, auctionPlacement);
                    IronLog.ADAPTER_API.verbose("loadInterstitialForBidding - requestContent - placementName = " + strOptString);
                    auctionPlacement.requestContent();
                    return;
                }
                IronLog.ADAPTER_API.verbose("loadInterstitialForBidding - onInterstitialAdLoadFailed - TJPlacement is null for placementName = " + strOptString);
                interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(5000, "Load error"));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        this.mInterstitialPlacementToIsReady.put(jSONObject.optString("placementName"), false);
        mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("placementName");
                TJPlacement placement = TapjoyAdapter.this.getPlacement(strOptString);
                placement.setVideoListener(TapjoyAdapter.this);
                if (placement != null) {
                    TapjoyAdapter.this.mInterstitialPlacementToAd.put(strOptString, placement);
                    IronLog.ADAPTER_API.verbose("loadInterstitial - requestContent - placementName = " + strOptString);
                    placement.requestContent();
                    return;
                }
                IronLog.ADAPTER_API.verbose("loadInterstitial - onInterstitialAdLoadFailed - TJPlacement is null for placementName = " + strOptString);
                interstitialSmashListener.onInterstitialAdLoadFailed(new IronSourceError(IronSourceError.ERROR_CODE_GENERIC, "Load error"));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        this.mInterstitialPlacementToIsReady.put(jSONObject.optString("placementName"), false);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("placementName");
                if (TapjoyAdapter.this.mInterstitialPlacementToAd.containsKey(strOptString) && ((TJPlacement) TapjoyAdapter.this.mInterstitialPlacementToAd.get(strOptString)).isContentReady()) {
                    IronLog.ADAPTER_API.verbose("showInterstitial - showContent - placementName = " + strOptString);
                    ((TJPlacement) TapjoyAdapter.this.mInterstitialPlacementToAd.get(strOptString)).showContent();
                    return;
                }
                IronLog.ADAPTER_API.verbose("showInterstitial - onInterstitialAdShowFailed - placementName = " + strOptString);
                interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("placementName");
        return this.mInterstitialPlacementToIsReady.containsKey(strOptString) && this.mInterstitialPlacementToIsReady.get(strOptString).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TJPlacement getAuctionPlacement(String str, String str2) {
        try {
            TJPlacement placement = Tapjoy.getPlacement(str, this);
            placement.setMediationName("ironsource");
            placement.setAdapterVersion("4.1.16");
            HashMap<String, String> map = new HashMap<>();
            JSONObject jSONObject = new JSONObject(str2);
            map.put("id", jSONObject.getString("id"));
            map.put(TapjoyAuctionFlags.AUCTION_DATA, jSONObject.getString(TapjoyAuctionFlags.AUCTION_DATA));
            placement.setAuctionData(map);
            return placement;
        } catch (Exception e) {
            IronLog.INTERNAL.error("error - generateAuctionPlacement " + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TJPlacement getPlacement(String str) {
        TJPlacement placement = Tapjoy.getPlacement(str, this);
        if (placement != null) {
            placement.setMediationName("ironsource");
            placement.setAdapterVersion("4.1.16");
            return placement;
        }
        IronLog.INTERNAL.error("error - getPlacement - TJPlacement is null");
        return null;
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestSuccess(final TJPlacement tJPlacement) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.9
            @Override // java.lang.Runnable
            public void run() {
                if (tJPlacement.isContentAvailable()) {
                    return;
                }
                TapjoyAdapter.mThreadPool.execute(new Runnable() { // from class: com.ironsource.adapters.tapjoy.TapjoyAdapter.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TapjoyAdapter.this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
                            ((RewardedVideoSmashListener) TapjoyAdapter.this.mRewardedVideoPlacementToListener.get(tJPlacement.getName())).onRewardedVideoAvailabilityChanged(false);
                            try {
                                ((RewardedVideoSmashListener) TapjoyAdapter.this.mRewardedVideoPlacementToListener.get(tJPlacement.getName())).onRewardedVideoLoadFailed(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "No content available"));
                            } catch (Throwable unused) {
                            }
                        }
                        if (TapjoyAdapter.this.mInterstitialPlacementToListener.containsKey(tJPlacement.getName())) {
                            ((InterstitialSmashListener) TapjoyAdapter.this.mInterstitialPlacementToListener.get(tJPlacement.getName())).onInterstitialAdLoadFailed(new IronSourceError(IronSourceConstants.errorCode_biddingDataException, "No content available"));
                        }
                    }
                });
            }
        });
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName() + " " + tJError.message);
        if (this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAvailabilityChanged(false);
            try {
                this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoLoadFailed(new IronSourceError(tJError.code, tJError.message + "( " + tJError + " )"));
            } catch (Throwable unused) {
            }
        }
        if (this.mInterstitialPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mInterstitialPlacementToListener.get(tJPlacement.getName()).onInterstitialAdLoadFailed(new IronSourceError(tJError.code, tJError.message));
        }
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentReady(TJPlacement tJPlacement) {
        String name = tJPlacement.getName();
        IronLog.ADAPTER_CALLBACK.verbose(name);
        if (this.mRewardedVideoPlacementToListener.containsKey(name)) {
            this.mRewardedVideoPlacementToListener.get(name).onRewardedVideoAvailabilityChanged(true);
            this.mRewardedVideoPlacementToIsReady.put(name, true);
        }
        if (this.mInterstitialPlacementToListener.containsKey(name)) {
            this.mInterstitialPlacementToListener.get(name).onInterstitialAdReady();
            this.mInterstitialPlacementToIsReady.put(name, true);
        }
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentShow(TJPlacement tJPlacement) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onContentDismiss(TJPlacement tJPlacement) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
        if (this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAdClosed();
        }
        if (this.mInterstitialPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mInterstitialPlacementToListener.get(tJPlacement.getName()).onInterstitialAdClosed();
        }
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public void onClick(TJPlacement tJPlacement) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
        if (this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAdClicked();
        }
        if (this.mInterstitialPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mInterstitialPlacementToListener.get(tJPlacement.getName()).onInterstitialAdClicked();
        }
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoStart(TJPlacement tJPlacement) {
        String name = tJPlacement.getName();
        IronLog.ADAPTER_CALLBACK.verbose(name);
        if (this.mRewardedVideoPlacementToListener.containsKey(name)) {
            this.mRewardedVideoPlacementToListener.get(name).onRewardedVideoAdOpened();
        }
        if (this.mInterstitialPlacementToListener.containsKey(name)) {
            this.mInterstitialPlacementToListener.get(name).onInterstitialAdOpened();
            this.mInterstitialPlacementToListener.get(name).onInterstitialAdShowSucceeded();
        }
        if (this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAdStarted();
        }
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoError(TJPlacement tJPlacement, String str) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName() + " " + str);
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoComplete(TJPlacement tJPlacement) {
        IronLog.ADAPTER_CALLBACK.verbose(tJPlacement.getName());
        if (this.mRewardedVideoPlacementToListener.containsKey(tJPlacement.getName())) {
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAdEnded();
            this.mRewardedVideoPlacementToListener.get(tJPlacement.getName()).onRewardedVideoAdRewarded();
        }
    }

    private Map<String, Object> getBiddingData() {
        if (mInitState == InitState.INIT_STATE_ERROR) {
            IronLog.INTERNAL.error("returning null as token since init failed");
            return null;
        }
        String userToken = Tapjoy.getUserToken();
        if (TextUtils.isEmpty(userToken)) {
            userToken = "";
        }
        IronLog.ADAPTER_API.verbose("token = " + userToken);
        HashMap map = new HashMap();
        map.put(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY, userToken);
        return map;
    }
}
