package com.google.ads.mediation.fyber;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class FyberMediationAdapter extends Adapter implements MediationBannerAdapter, MediationInterstitialAdapter {
    public static final int ERROR_AD_NOT_READY = 106;
    public static final int ERROR_BANNER_SIZE_MISMATCH = 103;
    public static final String ERROR_DOMAIN = "com.google.ads.mediation.fyber";
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    public static final int ERROR_NETWORK_ERROR = 102;
    public static final int ERROR_NO_FILL = 104;
    public static final int ERROR_WRONG_CONTROLLER_TYPE = 105;
    private static final String KEY_APP_ID = "applicationId";
    static final String KEY_SPOT_ID = "spotId";
    private InneractiveAdSpot mBannerSpot;
    private ViewGroup mBannerWrapperView;
    private WeakReference<Context> mInterstitialContext;
    private InneractiveAdSpot mInterstitialSpot;
    private MediationBannerListener mMediationBannerListener;
    private MediationInterstitialListener mMediationInterstitialListener;
    private FyberRewardedVideoRenderer mRewardedRenderer;
    private AdSize requestedAdSize;
    static final String TAG = FyberMediationAdapter.class.getSimpleName();
    private static final InneractiveMediationName MEDIATOR_NAME = InneractiveMediationName.ADMOB;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(final MediationRewardedAdConfiguration configuration, final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback) {
        String string = configuration.getServerParameters().getString(KEY_APP_ID);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "App ID is null or empty.", "com.google.ads.mediation.fyber");
            Log.w(TAG, adError.getMessage());
            callback.onFailure(adError);
            return;
        }
        InneractiveAdManager.initialize(configuration.getContext(), string, new OnFyberMarketplaceInitializedListener() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.1
            @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
            public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                    AdError adError2 = FyberAdapterUtils.getAdError(fyberInitStatus);
                    Log.w(FyberMediationAdapter.TAG, adError2.getMessage());
                    callback.onFailure(adError2);
                } else {
                    FyberMediationAdapter.this.mRewardedRenderer = new FyberRewardedVideoRenderer(configuration, callback);
                    FyberMediationAdapter.this.mRewardedRenderer.render();
                }
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, final InitializationCompleteCallback completionCallback, List<MediationConfiguration> mediationConfigurations) {
        if (InneractiveAdManager.wasInitialized()) {
            completionCallback.onInitializationSucceeded();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MediationConfiguration> it = mediationConfigurations.iterator();
        while (it.hasNext()) {
            Bundle serverParameters = it.next().getServerParameters();
            if (serverParameters != null) {
                String string = serverParameters.getString(KEY_APP_ID);
                if (!TextUtils.isEmpty(string)) {
                    arrayList.add(string);
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (completionCallback != null) {
                AdError adError = new AdError(101, "Failed to initialize. Fyber SDK requires an appId to be configured on the AdMob UI.", "com.google.ads.mediation.fyber");
                Log.w(TAG, adError.getMessage());
                completionCallback.onInitializationFailed(adError.getMessage());
                return;
            }
            return;
        }
        String str = (String) arrayList.get(0);
        if (arrayList.size() <= 1) {
            InneractiveAdManager.initialize(context, str, new OnFyberMarketplaceInitializedListener(this) { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.2
                @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
                public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                    if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                        AdError adError2 = FyberAdapterUtils.getAdError(fyberInitStatus);
                        Log.w(FyberMediationAdapter.TAG, adError2.getMessage());
                        completionCallback.onInitializationFailed(adError2.getMessage());
                        return;
                    }
                    completionCallback.onInitializationSucceeded();
                }
            });
        } else if (completionCallback != null) {
            AdError adError2 = new AdError(101, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the Fyber Marketplace SDK.", KEY_APP_ID, arrayList.toString(), str), "com.google.ads.mediation.fyber");
            Log.w(TAG, adError2.getMessage());
            completionCallback.onInitializationFailed(adError2.getMessage());
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = BuildConfig.ADAPTER_VERSION.split("\\.");
        if (strArrSplit.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]));
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", BuildConfig.ADAPTER_VERSION));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        String version = InneractiveAdManager.getVersion();
        String[] strArrSplit = version.split("\\.");
        if (strArrSplit.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", version));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(final Context context, final MediationBannerListener mediationBannerListener, final Bundle serverParameters, final AdSize adSize, MediationAdRequest mediationAdRequest, final Bundle mediationExtras) {
        this.mMediationBannerListener = mediationBannerListener;
        String string = serverParameters.getString(KEY_APP_ID);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "App ID is null or empty.", "com.google.ads.mediation.fyber");
            Log.w(TAG, adError.getMessage());
            this.mMediationBannerListener.onAdFailedToLoad(this, adError);
            return;
        }
        InneractiveAdManager.initialize(context, string, new OnFyberMarketplaceInitializedListener() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.3
            @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
            public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                    AdError adError2 = FyberAdapterUtils.getAdError(fyberInitStatus);
                    Log.w(FyberMediationAdapter.TAG, adError2.getMessage());
                    FyberMediationAdapter.this.mMediationBannerListener.onAdFailedToLoad(FyberMediationAdapter.this, adError2);
                    return;
                }
                String string2 = serverParameters.getString("spotId");
                if (TextUtils.isEmpty(string2)) {
                    AdError adError3 = new AdError(101, "Cannot render banner ad. Please define a valid spot id on the AdMob UI.", "com.google.ads.mediation.fyber");
                    Log.w(FyberMediationAdapter.TAG, adError3.getMessage());
                    FyberMediationAdapter.this.mMediationBannerListener.onAdFailedToLoad(FyberMediationAdapter.this, adError3);
                    return;
                }
                FyberMediationAdapter.this.mBannerSpot = InneractiveAdSpotManager.get().createSpot();
                FyberMediationAdapter.this.mBannerSpot.setMediationName(FyberMediationAdapter.MEDIATOR_NAME);
                FyberMediationAdapter.this.mBannerSpot.addUnitController(new InneractiveAdViewUnitController());
                FyberMediationAdapter.this.mBannerWrapperView = new RelativeLayout(context);
                FyberMediationAdapter.this.mBannerSpot.setRequestListener(FyberMediationAdapter.this.createFyberBannerAdListener());
                FyberMediationAdapter.this.requestedAdSize = adSize;
                InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(string2);
                inneractiveAdRequest.setUserParams(FyberAdapterUtils.generateUserConfig(mediationExtras));
                FyberMediationAdapter.this.mBannerSpot.requestAd(inneractiveAdRequest);
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mBannerWrapperView;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        InneractiveAdSpot inneractiveAdSpot = this.mBannerSpot;
        if (inneractiveAdSpot != null) {
            inneractiveAdSpot.destroy();
            this.mBannerSpot = null;
        }
        InneractiveAdSpot inneractiveAdSpot2 = this.mInterstitialSpot;
        if (inneractiveAdSpot2 != null) {
            inneractiveAdSpot2.destroy();
            this.mInterstitialSpot = null;
        }
        WeakReference<Context> weakReference = this.mInterstitialContext;
        if (weakReference != null) {
            weakReference.clear();
            this.mInterstitialContext = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InneractiveAdSpot.RequestListener createFyberBannerAdListener() {
        return new InneractiveAdSpot.RequestListener() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.4
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot adSpot) {
                if (!(FyberMediationAdapter.this.mBannerSpot.getSelectedUnitController() instanceof InneractiveAdViewUnitController)) {
                    AdError adError = new AdError(105, String.format("Unexpected controller type. Expected: %s. Actual: %s", InneractiveUnitController.class.getName(), FyberMediationAdapter.this.mBannerSpot.getSelectedUnitController().getClass().getName()), "com.google.ads.mediation.fyber");
                    Log.w(FyberMediationAdapter.TAG, adError.getMessage());
                    FyberMediationAdapter.this.mMediationBannerListener.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                    FyberMediationAdapter.this.mBannerSpot.destroy();
                }
                InneractiveAdViewUnitController inneractiveAdViewUnitController = (InneractiveAdViewUnitController) FyberMediationAdapter.this.mBannerSpot.getSelectedUnitController();
                inneractiveAdViewUnitController.setEventsListener(FyberMediationAdapter.this.createFyberAdViewListener());
                inneractiveAdViewUnitController.bindView(FyberMediationAdapter.this.mBannerWrapperView);
                Context context = FyberMediationAdapter.this.mBannerWrapperView.getContext();
                float f = context.getResources().getDisplayMetrics().density;
                int iRound = Math.round(inneractiveAdViewUnitController.getAdContentWidth() / f);
                int iRound2 = Math.round(inneractiveAdViewUnitController.getAdContentHeight() / f);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new AdSize(iRound, iRound2));
                if (MediationUtils.findClosestSize(context, FyberMediationAdapter.this.requestedAdSize, arrayList) != null) {
                    FyberMediationAdapter.this.mMediationBannerListener.onAdLoaded(FyberMediationAdapter.this);
                    return;
                }
                AdError adError2 = new AdError(103, String.format("The loaded ad size did not match the requested ad size. Requested ad size: %dx%d. Loaded ad size: %dx%d.", Integer.valueOf(Math.round(FyberMediationAdapter.this.requestedAdSize.getWidthInPixels(context) / f)), Integer.valueOf(Math.round(FyberMediationAdapter.this.requestedAdSize.getHeightInPixels(context) / f)), Integer.valueOf(iRound), Integer.valueOf(iRound2)), "com.google.ads.mediation.fyber");
                Log.w(FyberMediationAdapter.TAG, adError2.getMessage());
                FyberMediationAdapter.this.mMediationBannerListener.onAdFailedToLoad(FyberMediationAdapter.this, adError2);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveFailedAdRequest(InneractiveAdSpot adSpot, InneractiveErrorCode inneractiveErrorCode) {
                AdError adError = FyberAdapterUtils.getAdError(inneractiveErrorCode);
                Log.w(FyberMediationAdapter.TAG, adError.getMessage());
                FyberMediationAdapter.this.mMediationBannerListener.onAdFailedToLoad(FyberMediationAdapter.this, adError);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InneractiveAdViewEventsListener createFyberAdViewListener() {
        return new InneractiveAdViewEventsListenerAdapter() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.5
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdImpression(InneractiveAdSpot adSpot) {
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdClicked(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationBannerListener.onAdClicked(FyberMediationAdapter.this);
                FyberMediationAdapter.this.mMediationBannerListener.onAdOpened(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdWillCloseInternalBrowser(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationBannerListener.onAdClosed(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdWillOpenExternalApp(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationBannerListener.onAdLeftApplication(FyberMediationAdapter.this);
            }
        };
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(final Context context, final MediationInterstitialListener mediationInterstitialListener, final Bundle serverParameters, MediationAdRequest mediationAdRequest, final Bundle mediationExtras) {
        this.mMediationInterstitialListener = mediationInterstitialListener;
        String string = serverParameters.getString(KEY_APP_ID);
        AdError adError = new AdError(101, "App ID is null or empty.", "com.google.ads.mediation.fyber");
        if (TextUtils.isEmpty(string)) {
            Log.w(TAG, adError.getMessage());
            this.mMediationInterstitialListener.onAdFailedToLoad(this, adError);
        } else {
            InneractiveAdManager.initialize(context, string, new OnFyberMarketplaceInitializedListener() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.6
                @Override // com.fyber.inneractive.sdk.external.OnFyberMarketplaceInitializedListener
                public void onFyberMarketplaceInitialized(OnFyberMarketplaceInitializedListener.FyberInitStatus fyberInitStatus) {
                    if (fyberInitStatus != OnFyberMarketplaceInitializedListener.FyberInitStatus.SUCCESSFULLY) {
                        AdError adError2 = FyberAdapterUtils.getAdError(fyberInitStatus);
                        Log.w(FyberMediationAdapter.TAG, adError2.getMessage());
                        FyberMediationAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(FyberMediationAdapter.this, adError2);
                        return;
                    }
                    String string2 = serverParameters.getString("spotId");
                    if (TextUtils.isEmpty(string2)) {
                        AdError adError3 = new AdError(101, "Cannot render interstitial ad. Please define a valid spot id on the AdMob UI.", "com.google.ads.mediation.fyber");
                        Log.w(FyberMediationAdapter.TAG, adError3.getMessage());
                        FyberMediationAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(FyberMediationAdapter.this, adError3);
                        return;
                    }
                    FyberMediationAdapter.this.mInterstitialContext = new WeakReference(context);
                    FyberMediationAdapter.this.mInterstitialSpot = InneractiveAdSpotManager.get().createSpot();
                    FyberMediationAdapter.this.mInterstitialSpot.setMediationName(FyberMediationAdapter.MEDIATOR_NAME);
                    FyberMediationAdapter.this.mInterstitialSpot.addUnitController(new InneractiveFullscreenUnitController());
                    FyberMediationAdapter.this.mInterstitialSpot.setRequestListener(FyberMediationAdapter.this.createFyberInterstitialAdListener());
                    InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(string2);
                    inneractiveAdRequest.setUserParams(FyberAdapterUtils.generateUserConfig(mediationExtras));
                    FyberMediationAdapter.this.mInterstitialSpot.requestAd(inneractiveAdRequest);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        WeakReference<Context> weakReference = this.mInterstitialContext;
        Context context = weakReference != null ? weakReference.get() : null;
        if (context == null) {
            Log.w(TAG, "showInterstitial called, but context reference was lost.");
            this.mMediationInterstitialListener.onAdOpened(this);
            this.mMediationInterstitialListener.onAdClosed(this);
        } else {
            if (!(this.mInterstitialSpot.getSelectedUnitController() instanceof InneractiveFullscreenUnitController)) {
                Log.w(TAG, "showInterstitial called, but wrong spot has been used (should not happen).");
                this.mMediationInterstitialListener.onAdOpened(this);
                this.mMediationInterstitialListener.onAdClosed(this);
                return;
            }
            InneractiveFullscreenUnitController inneractiveFullscreenUnitController = (InneractiveFullscreenUnitController) this.mInterstitialSpot.getSelectedUnitController();
            if (!this.mInterstitialSpot.isReady()) {
                Log.w(TAG, "showInterstitial called, but Ad has expired.");
                this.mMediationInterstitialListener.onAdOpened(this);
                this.mMediationInterstitialListener.onAdClosed(this);
                return;
            }
            inneractiveFullscreenUnitController.show(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InneractiveAdSpot.RequestListener createFyberInterstitialAdListener() {
        return new InneractiveAdSpot.RequestListener() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.7
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot adSpot) {
                if (!(FyberMediationAdapter.this.mInterstitialSpot.getSelectedUnitController() instanceof InneractiveFullscreenUnitController)) {
                    AdError adError = new AdError(105, String.format("Unexpected controller type. Expected: %s. Actual: %s", InneractiveUnitController.class.getName(), FyberMediationAdapter.this.mBannerSpot.getSelectedUnitController().getClass().getName()), "com.google.ads.mediation.fyber");
                    Log.w(FyberMediationAdapter.TAG, adError.getMessage());
                    FyberMediationAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(FyberMediationAdapter.this, adError);
                    FyberMediationAdapter.this.mInterstitialSpot.destroy();
                }
                ((InneractiveFullscreenUnitController) FyberMediationAdapter.this.mInterstitialSpot.getSelectedUnitController()).setEventsListener(FyberMediationAdapter.this.createFyberInterstitialListener());
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdLoaded(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveFailedAdRequest(InneractiveAdSpot adSpot, InneractiveErrorCode inneractiveErrorCode) {
                AdError adError = FyberAdapterUtils.getAdError(inneractiveErrorCode);
                Log.w(FyberMediationAdapter.TAG, adError.getMessage());
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(FyberMediationAdapter.this, adError);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InneractiveFullscreenAdEventsListener createFyberInterstitialListener() {
        return new InneractiveFullscreenAdEventsListenerAdapter() { // from class: com.google.ads.mediation.fyber.FyberMediationAdapter.8
            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdImpression(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdOpened(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdClicked(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdClicked(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener
            public void onAdDismissed(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdClosed(FyberMediationAdapter.this);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdWillOpenExternalApp(InneractiveAdSpot adSpot) {
                FyberMediationAdapter.this.mMediationInterstitialListener.onAdLeftApplication(FyberMediationAdapter.this);
            }
        };
    }
}
