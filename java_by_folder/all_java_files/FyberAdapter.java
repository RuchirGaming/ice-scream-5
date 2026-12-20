package com.ironsource.adapters.fyber;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.adcolony.sdk.AdColonyAppOptions;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.INetworkInitCallbackListener;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IntegrationData;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.sdk.InterstitialSmashListener;
import com.ironsource.mediationsdk.sdk.RewardedVideoSmashListener;
import com.ironsource.mediationsdk.utils.ContextProvider;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class FyberAdapter extends AbstractAdapter implements INetworkInitCallbackListener {
    private static final String GitHash = "f894c34d3";
    private static final String VERSION = "4.3.13";
    private static String mUserId;
    private static Boolean setCCPA;
    private static Boolean setConsent;
    private final String APP_ID;
    private final String SPOT_ID;
    private ConcurrentHashMap<String, InneractiveAdSpot> bannerAdUnitIdToAd;
    private ConcurrentHashMap<String, IronSourceBannerLayout> bannerAdUnitIdToBannerLayout;
    private ConcurrentHashMap<String, BannerSmashListener> bannerAdUnitIdToSmashListener;
    private ConcurrentHashMap<String, InneractiveAdSpot> interstitialAdUnitIdToAd;
    private ConcurrentHashMap<String, InterstitialSmashListener> interstitialAdUnitIdToSmashListener;
    private ConcurrentHashMap<String, Boolean> interstitialAdsAvailability;
    private ConcurrentHashMap<String, InneractiveAdSpot> rewardedVideoAdUnitIdToAd;
    private ConcurrentHashMap<String, RewardedVideoSmashListener> rewardedVideoAdUnitIdToSmashListener;
    private ConcurrentHashMap<String, Boolean> rewardedVideoAdsAvailability;
    private static AtomicBoolean mDidInitFyberSDK = new AtomicBoolean(false);
    private static EInitState mInitState = EInitState.NOT_INIT;
    private static HashSet<INetworkInitCallbackListener> initCallbackListeners = new HashSet<>();

    private enum EInitState {
        NOT_INIT,
        INIT_IN_PROGRESS,
        INIT_SUCCESS,
        INIT_FAIL
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getVersion() {
        return "4.3.13";
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackLoadSuccess(String str) {
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public boolean shouldBindBannerViewOnReload() {
        return true;
    }

    public static FyberAdapter startAdapter(String str) {
        return new FyberAdapter(str);
    }

    private FyberAdapter(String str) {
        super(str);
        this.APP_ID = "appId";
        this.SPOT_ID = "adSpotId";
        IronLog.INTERNAL.verbose("");
        this.rewardedVideoAdUnitIdToAd = new ConcurrentHashMap<>();
        this.rewardedVideoAdUnitIdToSmashListener = new ConcurrentHashMap<>();
        this.interstitialAdUnitIdToAd = new ConcurrentHashMap<>();
        this.interstitialAdUnitIdToSmashListener = new ConcurrentHashMap<>();
        this.bannerAdUnitIdToAd = new ConcurrentHashMap<>();
        this.bannerAdUnitIdToSmashListener = new ConcurrentHashMap<>();
        this.bannerAdUnitIdToBannerLayout = new ConcurrentHashMap<>();
        this.rewardedVideoAdsAvailability = new ConcurrentHashMap<>();
        this.interstitialAdsAvailability = new ConcurrentHashMap<>();
    }

    public static IntegrationData getIntegrationData(Activity activity) {
        IntegrationData integrationData = new IntegrationData(AdColonyAppOptions.FYBER, "4.3.13");
        integrationData.activities = new String[]{"com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity", "com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity", "com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore"};
        return integrationData;
    }

    public static String getAdapterSDKVersion() {
        try {
            return InneractiveAdManager.getVersion();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    public String getCoreSDKVersion() {
        return InneractiveAdManager.getVersion();
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void initRewardedVideo(String str, String str2, JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        if (TextUtils.isEmpty(jSONObject.optString("appId")) || TextUtils.isEmpty(jSONObject.optString("adSpotId"))) {
            IronLog.ADAPTER_API.error("missing credentials");
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
            return;
        }
        String strOptString = jSONObject.optString("adSpotId");
        IronLog.ADAPTER_API.verbose("spotId = " + strOptString);
        this.rewardedVideoAdUnitIdToSmashListener.put(strOptString, rewardedVideoSmashListener);
        int i = AnonymousClass10.$SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initiateFyberSDK(jSONObject.optString("appId"), str2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
            return;
        }
        if (i == 3) {
            loadRewardedVideo(strOptString, rewardedVideoSmashListener);
        } else if (i == 4 && rewardedVideoSmashListener != null) {
            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adapters.fyber.FyberAdapter$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState;

        static {
            int[] iArr = new int[EInitState.values().length];
            $SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState = iArr;
            try {
                iArr[EInitState.NOT_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[EInitState.INIT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[EInitState.INIT_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[EInitState.INIT_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void fetchRewardedVideoForAutomaticLoad(JSONObject jSONObject, RewardedVideoSmashListener rewardedVideoSmashListener) {
        String strOptString = jSONObject.optString("adSpotId");
        IronLog.ADAPTER_API.verbose("spotId = " + strOptString);
        RewardedVideoSmashListener rewardedVideoSmashListener2 = this.rewardedVideoAdUnitIdToSmashListener.get(strOptString);
        if (rewardedVideoSmashListener2 != null) {
            if (TextUtils.isEmpty(strOptString)) {
                IronLog.ADAPTER_API.error("missing credentials");
                rewardedVideoSmashListener2.onRewardedVideoAvailabilityChanged(false);
            } else {
                loadRewardedVideo(strOptString, rewardedVideoSmashListener2);
            }
        }
    }

    private void loadRewardedVideo(final String str, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.verbose("spotId = " + str);
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                IronLog.ADAPTER_API.verbose("loadRewardedVideo");
                InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) FyberAdapter.this.rewardedVideoAdUnitIdToAd.get(str);
                if (inneractiveAdSpot != null) {
                    inneractiveAdSpot.destroy();
                    FyberAdapter.this.rewardedVideoAdUnitIdToAd.remove(inneractiveAdSpot);
                }
                InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
                inneractiveAdSpotCreateSpot.addUnitController(new InneractiveFullscreenUnitController());
                InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(str);
                FyberAdapter.this.setMediationData(inneractiveAdSpotCreateSpot);
                inneractiveAdSpotCreateSpot.setRequestListener(new InneractiveAdSpot.RequestListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.1.1
                    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
                    public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot2) {
                        String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                        IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                        if (rewardedVideoSmashListener != null) {
                            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(true);
                            FyberAdapter.this.rewardedVideoAdsAvailability.put(spotIDForInneractiveAdSpot, true);
                            try {
                                rewardedVideoSmashListener.onRewardedVideoLoadSuccess();
                            } catch (Throwable unused) {
                            }
                        }
                    }

                    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
                    public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot2, InneractiveErrorCode inneractiveErrorCode) {
                        IronSourceError ironSourceErrorBuildLoadFailedError;
                        String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                        IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                        if (rewardedVideoSmashListener != null) {
                            rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                            FyberAdapter.this.rewardedVideoAdsAvailability.put(spotIDForInneractiveAdSpot, false);
                            if (inneractiveErrorCode != null) {
                                IronLog.ADAPTER_CALLBACK.verbose("inneractiveErrorCode = " + inneractiveErrorCode);
                                if (inneractiveErrorCode == InneractiveErrorCode.NO_FILL) {
                                    ironSourceErrorBuildLoadFailedError = new IronSourceError(IronSourceError.ERROR_RV_LOAD_NO_FILL, inneractiveErrorCode.toString());
                                } else {
                                    ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(inneractiveErrorCode.toString());
                                }
                                rewardedVideoSmashListener.onRewardedVideoLoadFailed(ironSourceErrorBuildLoadFailedError);
                            }
                        }
                    }
                });
                FyberAdapter.this.rewardedVideoAdUnitIdToAd.put(str, inneractiveAdSpotCreateSpot);
                inneractiveAdSpotCreateSpot.requestAd(inneractiveAdRequest);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public boolean isRewardedVideoAvailable(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("adSpotId");
        return this.rewardedVideoAdsAvailability.containsKey(strOptString) && this.rewardedVideoAdsAvailability.get(strOptString).booleanValue();
    }

    @Override // com.ironsource.mediationsdk.sdk.RewardedVideoAdapterApi
    public void showRewardedVideo(final JSONObject jSONObject, final RewardedVideoSmashListener rewardedVideoSmashListener) {
        IronLog.ADAPTER_API.verbose("");
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adSpotId");
                IronLog.ADAPTER_API.verbose("showRewardedVideo - spotId = " + strOptString);
                if (!TextUtils.isEmpty(FyberAdapter.this.getDynamicUserId())) {
                    IronLog.INTERNAL.verbose("setUserID to " + FyberAdapter.this.getDynamicUserId());
                    InneractiveAdManager.setUserId(FyberAdapter.this.getDynamicUserId());
                }
                InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) FyberAdapter.this.rewardedVideoAdUnitIdToAd.get(strOptString);
                if (inneractiveAdSpot != null && FyberAdapter.this.isRewardedVideoAvailable(jSONObject) && inneractiveAdSpot.isReady()) {
                    rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                    InneractiveFullscreenUnitController inneractiveFullscreenUnitController = (InneractiveFullscreenUnitController) inneractiveAdSpot.getSelectedUnitController();
                    inneractiveFullscreenUnitController.setRewardedListener(new InneractiveFullScreenAdRewardedListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.2.1
                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener
                        public void onAdRewarded(InneractiveAdSpot inneractiveAdSpot2) {
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + jSONObject.optString("adSpotId"));
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdRewarded();
                            }
                        }
                    });
                    inneractiveFullscreenUnitController.setEventsListener(new InneractiveFullscreenAdEventsListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.2.2
                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot2) {
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot2) {
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener
                        public void onAdDismissed(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdEnded();
                                rewardedVideoSmashListener.onRewardedVideoAdClosed();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdImpression(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdOpened();
                                rewardedVideoSmashListener.onRewardedVideoAdStarted();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdClicked(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdClicked();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot2, InneractiveUnitController.AdDisplayError adDisplayError) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.error("spotId " + spotIDForInneractiveAdSpot + " and error " + adDisplayError);
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, adDisplayError != null ? adDisplayError.getMessage() : null));
                            }
                        }
                    });
                    InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = new InneractiveFullscreenVideoContentController();
                    inneractiveFullscreenVideoContentController.setEventsListener(new VideoContentListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.2.3
                        @Override // com.fyber.inneractive.sdk.external.VideoContentListener
                        public void onCompleted() {
                        }

                        @Override // com.fyber.inneractive.sdk.external.VideoContentListener
                        public void onProgress(int i, int i2) {
                        }

                        @Override // com.fyber.inneractive.sdk.external.VideoContentListener
                        public void onPlayerError() {
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + jSONObject.optString("adSpotId"));
                            if (rewardedVideoSmashListener != null) {
                                rewardedVideoSmashListener.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                            }
                        }
                    });
                    inneractiveFullscreenUnitController.addContentController(inneractiveFullscreenVideoContentController);
                    IronLog.ADAPTER_API.verbose("spotId = " + strOptString);
                    inneractiveFullscreenUnitController.show(ContextProvider.getInstance().getApplicationContext());
                } else {
                    RewardedVideoSmashListener rewardedVideoSmashListener2 = rewardedVideoSmashListener;
                    if (rewardedVideoSmashListener2 != null) {
                        rewardedVideoSmashListener2.onRewardedVideoAdShowFailed(ErrorBuilder.buildNoAdsToShowError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        rewardedVideoSmashListener.onRewardedVideoAvailabilityChanged(false);
                    }
                }
                FyberAdapter.this.rewardedVideoAdsAvailability.put(strOptString, false);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void initInterstitial(String str, String str2, JSONObject jSONObject, InterstitialSmashListener interstitialSmashListener) {
        if (TextUtils.isEmpty(jSONObject.optString("appId"))) {
            IronLog.ADAPTER_API.error("'appId' param is missing");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params", "Interstitial"));
            return;
        }
        if (TextUtils.isEmpty(jSONObject.optString("adSpotId"))) {
            IronLog.ADAPTER_API.error("'adSpotId' param is missing");
            interstitialSmashListener.onInterstitialInitFailed(ErrorBuilder.buildInitFailedError("Missing params", "Interstitial"));
            return;
        }
        this.interstitialAdUnitIdToSmashListener.put(jSONObject.optString("adSpotId"), interstitialSmashListener);
        int i = AnonymousClass10.$SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initiateFyberSDK(jSONObject.optString("appId"), str2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
            return;
        }
        if (i == 3) {
            if (interstitialSmashListener != null) {
                interstitialSmashListener.onInterstitialInitSuccess();
            }
        } else if (i == 4 && interstitialSmashListener != null) {
            interstitialSmashListener.onInterstitialInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "init failed"));
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void loadInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adSpotId");
                IronLog.ADAPTER_API.verbose("loadInterstitial - spotId = " + strOptString);
                InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) FyberAdapter.this.interstitialAdUnitIdToAd.get(strOptString);
                if (inneractiveAdSpot != null) {
                    inneractiveAdSpot.destroy();
                    FyberAdapter.this.interstitialAdUnitIdToAd.remove(inneractiveAdSpot);
                }
                InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
                inneractiveAdSpotCreateSpot.addUnitController(new InneractiveFullscreenUnitController());
                InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(strOptString);
                FyberAdapter.this.setMediationData(inneractiveAdSpotCreateSpot);
                inneractiveAdSpotCreateSpot.setRequestListener(new InneractiveAdSpot.RequestListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.3.1
                    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
                    public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot2) {
                        String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                        IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                        FyberAdapter.this.interstitialAdsAvailability.put(spotIDForInneractiveAdSpot, true);
                        if (interstitialSmashListener != null) {
                            interstitialSmashListener.onInterstitialAdReady();
                        }
                    }

                    @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
                    public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot2, InneractiveErrorCode inneractiveErrorCode) {
                        IronSourceError ironSourceErrorBuildLoadFailedError;
                        String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                        IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                        FyberAdapter.this.interstitialAdsAvailability.put(spotIDForInneractiveAdSpot, false);
                        if (interstitialSmashListener != null) {
                            if (inneractiveErrorCode == null) {
                                ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("Interstitial failed to load (inneractiveErrorCode is null)");
                            } else {
                                IronLog.ADAPTER_CALLBACK.verbose("inneractiveErrorCode = " + inneractiveErrorCode);
                                if (inneractiveErrorCode == InneractiveErrorCode.NO_FILL) {
                                    ironSourceErrorBuildLoadFailedError = new IronSourceError(IronSourceError.ERROR_IS_LOAD_NO_FILL, inneractiveErrorCode.toString());
                                } else {
                                    ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(inneractiveErrorCode.toString());
                                }
                            }
                            interstitialSmashListener.onInterstitialAdLoadFailed(ironSourceErrorBuildLoadFailedError);
                        }
                    }
                });
                FyberAdapter.this.interstitialAdUnitIdToAd.put(strOptString, inneractiveAdSpotCreateSpot);
                inneractiveAdSpotCreateSpot.requestAd(inneractiveAdRequest);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public void showInterstitial(final JSONObject jSONObject, final InterstitialSmashListener interstitialSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adSpotId");
                IronLog.ADAPTER_API.verbose("showInterstitial - spotId = " + strOptString);
                InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) FyberAdapter.this.interstitialAdUnitIdToAd.get(strOptString);
                if (inneractiveAdSpot.isReady()) {
                    InneractiveFullscreenUnitController inneractiveFullscreenUnitController = (InneractiveFullscreenUnitController) inneractiveAdSpot.getSelectedUnitController();
                    inneractiveFullscreenUnitController.setEventsListener(new InneractiveFullscreenAdEventsListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.4.1
                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot2) {
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot2) {
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener
                        public void onAdDismissed(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose(InneractiveFullscreenAdActivity.EXTRA_KEY_SPOT_ID + spotIDForInneractiveAdSpot);
                            if (interstitialSmashListener != null) {
                                interstitialSmashListener.onInterstitialAdClosed();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdImpression(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            if (interstitialSmashListener != null) {
                                interstitialSmashListener.onInterstitialAdOpened();
                                interstitialSmashListener.onInterstitialAdShowSucceeded();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdClicked(InneractiveAdSpot inneractiveAdSpot2) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            if (interstitialSmashListener != null) {
                                interstitialSmashListener.onInterstitialAdClicked();
                            }
                        }

                        @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                        public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot2, InneractiveUnitController.AdDisplayError adDisplayError) {
                            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
                            IronLog.ADAPTER_CALLBACK.verbose("adDisplayError = " + adDisplayError);
                            interstitialSmashListener.onInterstitialAdShowFailed(ErrorBuilder.buildShowFailedError("Interstitial", adDisplayError != null ? adDisplayError.getMessage() : null));
                        }
                    });
                    inneractiveFullscreenUnitController.addContentController(new InneractiveFullscreenVideoContentController());
                    IronLog.ADAPTER_API.verbose("showInterstitial - show");
                    inneractiveFullscreenUnitController.show(ContextProvider.getInstance().getApplicationContext());
                } else {
                    InterstitialSmashListener interstitialSmashListener2 = interstitialSmashListener;
                    if (interstitialSmashListener2 != null) {
                        interstitialSmashListener2.onInterstitialAdShowFailed(ErrorBuilder.buildNoAdsToShowError("Interstitial"));
                    }
                }
                FyberAdapter.this.interstitialAdsAvailability.put(strOptString, false);
            }
        });
    }

    @Override // com.ironsource.mediationsdk.sdk.InterstitialAdapterApi
    public boolean isInterstitialReady(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("adSpotId");
        return this.interstitialAdsAvailability.containsKey(strOptString) && this.interstitialAdsAvailability.get(strOptString).booleanValue();
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void initBanners(String str, String str2, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        if (TextUtils.isEmpty(jSONObject.optString("appId"))) {
            IronLog.ADAPTER_API.error("'appId' param is missing");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params appId", IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        String strOptString = jSONObject.optString("adSpotId");
        if (TextUtils.isEmpty(strOptString)) {
            IronLog.ADAPTER_API.error("'adSpotId' param is missing");
            bannerSmashListener.onBannerInitFailed(ErrorBuilder.buildInitFailedError("Missing params adSpotId", IronSourceConstants.BANNER_AD_UNIT));
            return;
        }
        this.bannerAdUnitIdToSmashListener.put(strOptString, bannerSmashListener);
        int i = AnonymousClass10.$SwitchMap$com$ironsource$adapters$fyber$FyberAdapter$EInitState[getCurrentInitState().ordinal()];
        if (i == 1) {
            initiateFyberSDK(jSONObject.optString("appId"), str2);
            return;
        }
        if (i == 2) {
            initCallbackListeners.add(this);
            return;
        }
        if (i == 3) {
            if (bannerSmashListener != null) {
                bannerSmashListener.onBannerInitSuccess();
            }
        } else if (i == 4 && bannerSmashListener != null) {
            bannerSmashListener.onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "init failed"));
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void loadBanner(final IronSourceBannerLayout ironSourceBannerLayout, final JSONObject jSONObject, final BannerSmashListener bannerSmashListener) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adSpotId");
                IronLog.ADAPTER_API.verbose("loadBanner - adSpotId = " + strOptString);
                if (TextUtils.isEmpty(strOptString)) {
                    bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("Fyber loadBanner adSpotId is empty"));
                    return;
                }
                IronSourceBannerLayout ironSourceBannerLayout2 = ironSourceBannerLayout;
                if (ironSourceBannerLayout2 != null && !ironSourceBannerLayout2.isDestroyed()) {
                    FyberAdapter.this.bannerAdUnitIdToBannerLayout.put(strOptString, ironSourceBannerLayout);
                    InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
                    FyberAdapter.this.setMediationData(inneractiveAdSpotCreateSpot);
                    inneractiveAdSpotCreateSpot.addUnitController(new InneractiveAdViewUnitController());
                    inneractiveAdSpotCreateSpot.setRequestListener(FyberAdapter.this.new BannerRequestListener(strOptString, bannerSmashListener));
                    InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(strOptString);
                    FyberAdapter.this.bannerAdUnitIdToAd.put(strOptString, inneractiveAdSpotCreateSpot);
                    inneractiveAdSpotCreateSpot.requestAd(inneractiveAdRequest);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Fyber loadBanner - banner ");
                sb.append(ironSourceBannerLayout == null ? "layout is null" : "is destroyed");
                bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(sb.toString()));
            }
        });
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void reloadBanner(IronSourceBannerLayout ironSourceBannerLayout, JSONObject jSONObject, BannerSmashListener bannerSmashListener) {
        String strOptString = jSONObject.optString("adSpotId");
        IronLog.ADAPTER_API.verbose("spotId = " + strOptString);
        loadBanner(this.bannerAdUnitIdToBannerLayout.get(strOptString), jSONObject, this.bannerAdUnitIdToSmashListener.get(strOptString));
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter, com.ironsource.mediationsdk.sdk.BannerAdapterApi
    public void destroyBanner(final JSONObject jSONObject) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                String strOptString = jSONObject.optString("adSpotId");
                IronLog.ADAPTER_API.verbose("destroyBanner - spotId = " + strOptString);
                InneractiveAdSpot inneractiveAdSpot = (InneractiveAdSpot) FyberAdapter.this.bannerAdUnitIdToAd.get(strOptString);
                if (inneractiveAdSpot != null) {
                    inneractiveAdSpot.destroy();
                    FyberAdapter.this.bannerAdUnitIdToAd.remove(strOptString);
                }
            }
        });
    }

    private class BannerRequestListener implements InneractiveAdSpot.RequestListener {
        private String adSpotId;
        private BannerSmashListener smashListener;

        public BannerRequestListener(String str, BannerSmashListener bannerSmashListener) {
            this.adSpotId = str;
            this.smashListener = bannerSmashListener;
        }

        @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
        public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot inneractiveAdSpot) {
            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot);
            if (!spotIDForInneractiveAdSpot.equals(this.adSpotId)) {
                this.smashListener.onBannerAdLoadFailed(ErrorBuilder.buildInitFailedError(FyberAdapter.this.getProviderName() + " banner failed to load, Received Wrong Banner Spot - " + spotIDForInneractiveAdSpot + ", expected - " + this.adSpotId, IronSourceConstants.BANNER_AD_UNIT));
                return;
            }
            if (!inneractiveAdSpot.isReady()) {
                this.smashListener.onBannerAdLoadFailed(ErrorBuilder.buildInitFailedError(FyberAdapter.this.getProviderName() + " banner failed to load, Spot not ready - " + this.adSpotId, IronSourceConstants.BANNER_AD_UNIT));
                return;
            }
            InneractiveAdViewUnitController inneractiveAdViewUnitController = (InneractiveAdViewUnitController) inneractiveAdSpot.getSelectedUnitController();
            inneractiveAdViewUnitController.setEventsListener(new InneractiveAdViewEventsListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.BannerRequestListener.1
                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
                public void onAdCollapsed(InneractiveAdSpot inneractiveAdSpot2) {
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
                public void onAdExpanded(InneractiveAdSpot inneractiveAdSpot2) {
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener
                public void onAdResized(InneractiveAdSpot inneractiveAdSpot2) {
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                public void onAdImpression(InneractiveAdSpot inneractiveAdSpot2) {
                    String spotIDForInneractiveAdSpot2 = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                    IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot2);
                    try {
                        BannerRequestListener.this.smashListener.onBannerAdShown();
                    } catch (Exception unused) {
                        IronLog.ADAPTER_CALLBACK.error("onBannerAdShown: method isn't supported on current mediation version");
                    }
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                public void onAdClicked(InneractiveAdSpot inneractiveAdSpot2) {
                    String spotIDForInneractiveAdSpot2 = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                    IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot2);
                    BannerRequestListener.this.smashListener.onBannerAdClicked();
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                public void onAdWillCloseInternalBrowser(InneractiveAdSpot inneractiveAdSpot2) {
                    String spotIDForInneractiveAdSpot2 = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                    IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot2);
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                public void onAdWillOpenExternalApp(InneractiveAdSpot inneractiveAdSpot2) {
                    String spotIDForInneractiveAdSpot2 = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                    IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot2);
                    BannerRequestListener.this.smashListener.onBannerAdLeftApplication();
                }

                @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
                public void onAdEnteredErrorState(InneractiveAdSpot inneractiveAdSpot2, InneractiveUnitController.AdDisplayError adDisplayError) {
                    String spotIDForInneractiveAdSpot2 = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot2);
                    IronLog.ADAPTER_CALLBACK.error("spotId " + spotIDForInneractiveAdSpot2 + " and error " + adDisplayError);
                }
            });
            IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout) FyberAdapter.this.bannerAdUnitIdToBannerLayout.get(this.adSpotId);
            if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
                FrameLayout.LayoutParams layoutParamsCalculateLayoutParams = FyberAdapter.this.calculateLayoutParams(ironSourceBannerLayout.getSize(), ironSourceBannerLayout.getActivity());
                if (layoutParamsCalculateLayoutParams == null) {
                    this.smashListener.onBannerAdLoadFailed(ErrorBuilder.unsupportedBannerSize("Fyber - size = " + ironSourceBannerLayout.getSize()));
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(ContextProvider.getInstance().getCurrentActiveActivity());
                inneractiveAdViewUnitController.bindView(frameLayout);
                this.smashListener.onBannerAdLoaded(frameLayout, layoutParamsCalculateLayoutParams);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Fyber loadBanner - banner ");
            sb.append(ironSourceBannerLayout == null ? "layout is null" : "is destroyed");
            this.smashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError(sb.toString()));
        }

        @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
        public void onInneractiveFailedAdRequest(InneractiveAdSpot inneractiveAdSpot, InneractiveErrorCode inneractiveErrorCode) {
            IronSourceError ironSourceErrorBuildLoadFailedError;
            String spotIDForInneractiveAdSpot = FyberAdapter.this.getSpotIDForInneractiveAdSpot(inneractiveAdSpot);
            IronLog.ADAPTER_CALLBACK.verbose("spotId = " + spotIDForInneractiveAdSpot);
            if (inneractiveErrorCode == null) {
                ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("Banner failed to load (inneractiveErrorCode is null)");
            } else {
                IronLog.ADAPTER_CALLBACK.verbose("inneractiveErrorCode = " + inneractiveErrorCode);
                if (inneractiveErrorCode == InneractiveErrorCode.NO_FILL) {
                    ironSourceErrorBuildLoadFailedError = new IronSourceError(606, inneractiveErrorCode.toString());
                } else {
                    ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError(inneractiveErrorCode.toString());
                }
            }
            this.smashListener.onBannerAdLoadFailed(ironSourceErrorBuildLoadFailedError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getSpotIDForInneractiveAdSpot(InneractiveAdSpot inneractiveAdSpot) {
        return (inneractiveAdSpot == null || inneractiveAdSpot.getCurrentProcessedRequest() == null || inneractiveAdSpot.getCurrentProcessedRequest().getSpotId() == null) ? "null" : inneractiveAdSpot.getCurrentProcessedRequest().getSpotId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FrameLayout.LayoutParams calculateLayoutParams(ISBannerSize iSBannerSize, Activity activity) {
        if (iSBannerSize == null) {
            IronLog.ADAPTER_API.error("bannerSize is null");
            return null;
        }
        if (iSBannerSize.getDescription().equals("CUSTOM") && (iSBannerSize.getHeight() < 40 || iSBannerSize.getHeight() > 60)) {
            return null;
        }
        int i = 320;
        int i2 = 50;
        if (iSBannerSize.getDescription().equals("RECTANGLE")) {
            i = 300;
            i2 = 250;
        } else if (iSBannerSize.getDescription().equals("SMART") && AdapterUtils.isLargeScreen(activity)) {
            i = 728;
            i2 = 90;
        }
        return new FrameLayout.LayoutParams(AdapterUtils.dpToPixels(activity, i), AdapterUtils.dpToPixels(activity, i2), 17);
    }

    private void initiateFyberSDK(final String str, final String str2) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                if (FyberAdapter.mDidInitFyberSDK.compareAndSet(false, true)) {
                    IronLog.ADAPTER_API.verbose("initiateFyberSDK - appKey = " + str);
                    String unused = FyberAdapter.mUserId = str2;
                    FyberAdapter.this.setInitState(EInitState.INIT_IN_PROGRESS);
                    FyberAdapter.initCallbackListeners.add(FyberAdapter.this);
                    InneractiveAdManager.initialize(ContextProvider.getInstance().getApplicationContext(), str, new OnFyberMarketplaceInitializedListener() { // from class: com.ironsource.adapters.fyber.FyberAdapter.7.1
                        @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
                        public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                            if (fyberInitStatus == OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                                FyberAdapter.this.setInitState(EInitState.INIT_SUCCESS);
                                IronLog.ADAPTER_CALLBACK.verbose("SUCCESSFULLY - Fyber SDK has been successfully initialized.");
                                Iterator it = FyberAdapter.initCallbackListeners.iterator();
                                while (it.hasNext()) {
                                    ((INetworkInitCallbackListener) it.next()).onNetworkInitCallbackSuccess();
                                }
                            } else {
                                String string = fyberInitStatus == null ? "FAILED - Fyber SDK failed to init." : fyberInitStatus.toString();
                                FyberAdapter.this.setInitState(EInitState.INIT_FAIL);
                                IronLog.ADAPTER_CALLBACK.error(string);
                                Iterator it2 = FyberAdapter.initCallbackListeners.iterator();
                                while (it2.hasNext()) {
                                    ((INetworkInitCallbackListener) it2.next()).onNetworkInitCallbackFailed(string);
                                }
                            }
                            FyberAdapter.initCallbackListeners.clear();
                        }
                    });
                }
            }
        });
        Boolean bool = setConsent;
        if (bool != null) {
            setConsent(bool.booleanValue());
        }
        Boolean bool2 = setCCPA;
        if (bool2 != null) {
            setCCPAValue(bool2.booleanValue());
        }
    }

    @Override // com.ironsource.mediationsdk.AbstractAdapter
    protected void setConsent(final boolean z) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                Boolean unused = FyberAdapter.setConsent = Boolean.valueOf(z);
                if (FyberAdapter.mDidInitFyberSDK.get()) {
                    IronLog.ADAPTER_API.verbose("setConsent - consent = " + z);
                    InneractiveAdManager.setGdprConsent(z);
                }
            }
        });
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
        }
    }

    private void setCCPAValue(final boolean z) {
        postOnUIThread(new Runnable() { // from class: com.ironsource.adapters.fyber.FyberAdapter.9
            @Override // java.lang.Runnable
            public void run() {
                Boolean unused = FyberAdapter.setCCPA = Boolean.valueOf(z);
                if (FyberAdapter.mDidInitFyberSDK.get()) {
                    IronLog.ADAPTER_API.verbose("setCCPAValue - value = " + z);
                    InneractiveAdManager.setUSPrivacyString(z ? "1YY-" : "1YN-");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediationData(InneractiveAdSpot inneractiveAdSpot) {
        inneractiveAdSpot.setMediationName(IronSourceConstants.IRONSOURCE_CONFIG_NAME);
        inneractiveAdSpot.setMediationVersion("4.3.13");
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackSuccess() {
        if (!TextUtils.isEmpty(mUserId)) {
            IronLog.INTERNAL.verbose("setUserID to " + mUserId);
            InneractiveAdManager.setUserId(mUserId);
        }
        Iterator<InterstitialSmashListener> it = this.interstitialAdUnitIdToSmashListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitSuccess();
        }
        Iterator<BannerSmashListener> it2 = this.bannerAdUnitIdToSmashListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitSuccess();
        }
        for (String str : this.rewardedVideoAdUnitIdToSmashListener.keySet()) {
            loadRewardedVideo(str, this.rewardedVideoAdUnitIdToSmashListener.get(str));
        }
    }

    @Override // com.ironsource.mediationsdk.INetworkInitCallbackListener
    public void onNetworkInitCallbackFailed(String str) {
        Iterator<InterstitialSmashListener> it = this.interstitialAdUnitIdToSmashListener.values().iterator();
        while (it.hasNext()) {
            it.next().onInterstitialInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, str));
        }
        Iterator<BannerSmashListener> it2 = this.bannerAdUnitIdToSmashListener.values().iterator();
        while (it2.hasNext()) {
            it2.next().onBannerInitFailed(new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, str));
        }
        Iterator<RewardedVideoSmashListener> it3 = this.rewardedVideoAdUnitIdToSmashListener.values().iterator();
        while (it3.hasNext()) {
            it3.next().onRewardedVideoAvailabilityChanged(false);
        }
    }

    private EInitState getCurrentInitState() {
        return mInitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInitState(EInitState eInitState) {
        IronLog.INTERNAL.verbose(":init state changed from " + mInitState + " to " + eInitState + ")");
        mInitState = eInitState;
    }
}
