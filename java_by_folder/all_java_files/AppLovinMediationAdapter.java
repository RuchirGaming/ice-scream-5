package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinIncentivizedAdListener;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.ApplovinAdapter;
import com.applovin.mediation.BuildConfig;
import com.applovin.mediation.rtb.AppLovinRtbBannerRenderer;
import com.applovin.mediation.rtb.AppLovinRtbInterstitialRenderer;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class AppLovinMediationAdapter extends RtbAdapter implements MediationRewardedAd, AppLovinAdLoadListener {
    public static final String APPLOVIN_SDK_ERROR_DOMAIN = "com.applovin.sdk";
    private static final String DEFAULT_ZONE = "";
    public static final int ERROR_AD_ALREADY_REQUESTED = 105;
    public static final int ERROR_AD_FORMAT_UNSUPPORTED = 108;
    public static final int ERROR_BANNER_SIZE_MISMATCH = 101;
    public static final String ERROR_DOMAIN = "com.google.ads.mediation.applovin";
    public static final int ERROR_EMPTY_BID_TOKEN = 104;
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 110;
    public static final int ERROR_NULL_CONTEXT = 103;
    public static final int ERROR_PRESENTATON_AD_NOT_READY = 106;
    private AppLovinAd ad;
    private MediationRewardedAdConfiguration adConfiguration;
    private AppLovinIncentivizedInterstitial mIncentivizedInterstitial;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mMediationAdLoadCallback;
    private Bundle mNetworkExtras;
    private MediationRewardedAdCallback mRewardedAdCallback;
    private AppLovinRtbBannerRenderer mRtbBannerRenderer;
    private AppLovinRtbInterstitialRenderer mRtbInterstitialRenderer;
    private AppLovinSdk mSdk;
    private String mZoneId;
    private static final String TAG = AppLovinMediationAdapter.class.getSimpleName();
    private static boolean isRtbAd = true;
    public static AppLovinSdkSettings appLovinSdkSettings = new AppLovinSdkSettings();
    public static final HashMap<String, AppLovinIncentivizedInterstitial> INCENTIVIZED_ADS = new HashMap<>();
    private static final Object INCENTIVIZED_ADS_LOCK = new Object();

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    public static String createAdapterError(int i, String str) {
        return String.format("%d: %s", Integer.valueOf(i), str);
    }

    public static String createSDKError(int i) {
        return String.format("%d: %s", Integer.valueOf(i), "AppLovin SDK returned a failure callback.");
    }

    public static AppLovinSdkSettings getSdkSettings() {
        return appLovinSdkSettings;
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, final InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        final HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        String strRetrieveSdkKey = AppLovinUtils.retrieveSdkKey(context, null);
        if (!TextUtils.isEmpty(strRetrieveSdkKey)) {
            hashSet.add(strRetrieveSdkKey);
        }
        if (hashSet.isEmpty()) {
            initializationCompleteCallback.onInitializationFailed("Missing or invalid SDK Key.");
            return;
        }
        final HashSet hashSet2 = new HashSet();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            AppLovinInitializer.getInstance().initialize(context, (String) it2.next(), new AppLovinInitializer.OnInitializeSuccessListener(this) { // from class: com.google.ads.mediation.applovin.AppLovinMediationAdapter.1
                @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                public void onInitializeSuccess(String str) {
                    hashSet2.add(str);
                    if (hashSet2.equals(hashSet)) {
                        initializationCompleteCallback.onInitializationSucceeded();
                    }
                }
            });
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
        String str = AppLovinSdk.VERSION;
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", str));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.adConfiguration = mediationRewardedAdConfiguration;
        final Context context = mediationRewardedAdConfiguration.getContext();
        if (mediationRewardedAdConfiguration.getBidResponse().equals("")) {
            isRtbAd = false;
        }
        if (!isRtbAd) {
            synchronized (INCENTIVIZED_ADS_LOCK) {
                final Bundle serverParameters = this.adConfiguration.getServerParameters();
                String strRetrieveSdkKey = AppLovinUtils.retrieveSdkKey(context, serverParameters);
                if (TextUtils.isEmpty(strRetrieveSdkKey)) {
                    AdError adError = new AdError(110, "Missing or invalid SDK Key.", ERROR_DOMAIN);
                    ApplovinAdapter.log(6, adError.getMessage());
                    mediationAdLoadCallback.onFailure(adError);
                    return;
                } else {
                    AppLovinInitializer.getInstance().initialize(context, strRetrieveSdkKey, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.google.ads.mediation.applovin.AppLovinMediationAdapter.2
                        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
                        public void onInitializeSuccess(String str) {
                            AppLovinMediationAdapter.this.mZoneId = AppLovinUtils.retrieveZoneId(serverParameters);
                            AppLovinMediationAdapter.this.mSdk = AppLovinUtils.retrieveSdk(serverParameters, context);
                            AppLovinMediationAdapter appLovinMediationAdapter = AppLovinMediationAdapter.this;
                            appLovinMediationAdapter.mNetworkExtras = appLovinMediationAdapter.adConfiguration.getMediationExtras();
                            AppLovinMediationAdapter.this.mMediationAdLoadCallback = mediationAdLoadCallback;
                            ApplovinAdapter.log(3, String.format("Requesting rewarded video for zone '%s'", AppLovinMediationAdapter.this.mZoneId));
                            if (AppLovinMediationAdapter.INCENTIVIZED_ADS.containsKey(AppLovinMediationAdapter.this.mZoneId)) {
                                AppLovinMediationAdapter.this.mIncentivizedInterstitial = AppLovinMediationAdapter.INCENTIVIZED_ADS.get(AppLovinMediationAdapter.this.mZoneId);
                                String strCreateAdapterError = AppLovinMediationAdapter.createAdapterError(105, "Cannot load multiple rewarded ads with the same Zone ID. Display one ad before attempting to load another.");
                                ApplovinAdapter.log(6, strCreateAdapterError);
                                AppLovinMediationAdapter.this.mMediationAdLoadCallback.onFailure(strCreateAdapterError);
                                return;
                            }
                            if ("".equals(AppLovinMediationAdapter.this.mZoneId)) {
                                AppLovinMediationAdapter appLovinMediationAdapter2 = AppLovinMediationAdapter.this;
                                appLovinMediationAdapter2.mIncentivizedInterstitial = AppLovinIncentivizedInterstitial.create(appLovinMediationAdapter2.mSdk);
                            } else {
                                AppLovinMediationAdapter appLovinMediationAdapter3 = AppLovinMediationAdapter.this;
                                appLovinMediationAdapter3.mIncentivizedInterstitial = AppLovinIncentivizedInterstitial.create(appLovinMediationAdapter3.mZoneId, AppLovinMediationAdapter.this.mSdk);
                            }
                            AppLovinMediationAdapter.INCENTIVIZED_ADS.put(AppLovinMediationAdapter.this.mZoneId, AppLovinMediationAdapter.this.mIncentivizedInterstitial);
                        }
                    });
                    this.mIncentivizedInterstitial.preload(this);
                    return;
                }
            }
        }
        this.mMediationAdLoadCallback = mediationAdLoadCallback;
        this.mNetworkExtras = this.adConfiguration.getMediationExtras();
        AppLovinSdk appLovinSdkRetrieveSdk = AppLovinUtils.retrieveSdk(this.adConfiguration.getServerParameters(), context);
        this.mSdk = appLovinSdkRetrieveSdk;
        this.mIncentivizedInterstitial = AppLovinIncentivizedInterstitial.create(appLovinSdkRetrieveSdk);
        this.mSdk.getAdService().loadNextAdForAdToken(this.adConfiguration.getBidResponse(), this);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        this.mSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.mNetworkExtras));
        AppLovinIncentivizedAdListener appLovinIncentivizedAdListener = new AppLovinIncentivizedAdListener(this.adConfiguration, this.mRewardedAdCallback);
        if (!isRtbAd) {
            String str = this.mZoneId;
            if (str != null) {
                ApplovinAdapter.log(3, String.format("Showing rewarded video for zone '%s'", str));
            }
            if (!this.mIncentivizedInterstitial.isAdReadyToDisplay()) {
                this.mRewardedAdCallback.onAdFailedToShow(createAdapterError(106, "Ad Failed to show."));
                return;
            } else {
                this.mIncentivizedInterstitial.show(context, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener);
                return;
            }
        }
        this.mIncentivizedInterstitial.show(this.ad, context, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener, appLovinIncentivizedAdListener);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(RtbSignalData rtbSignalData, SignalCallbacks signalCallbacks) {
        MediationConfiguration configuration = rtbSignalData.getConfiguration();
        if (configuration.getFormat() == AdFormat.NATIVE) {
            handleCollectSignalsFailure(createAdapterError(108, "Requested to collect signal for unsupported native ad format. Ignoring..."), signalCallbacks);
            return;
        }
        if (rtbSignalData.getNetworkExtras() != null) {
            String str = TAG;
            String strValueOf = String.valueOf(rtbSignalData.getNetworkExtras());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 30);
            sb.append("Extras for signal collection: ");
            sb.append(strValueOf);
            Log.i(str, sb.toString());
        }
        String bidToken = AppLovinUtils.retrieveSdk(configuration.getServerParameters(), rtbSignalData.getContext()).getAdService().getBidToken();
        if (!TextUtils.isEmpty(bidToken)) {
            String str2 = TAG;
            String strValueOf2 = String.valueOf(bidToken);
            Log.i(str2, strValueOf2.length() != 0 ? "Generated bid token: ".concat(strValueOf2) : new String("Generated bid token: "));
            signalCallbacks.onSuccess(bidToken);
            return;
        }
        handleCollectSignalsFailure(createAdapterError(104, "Failed to generate bid token."), signalCallbacks);
    }

    private void handleCollectSignalsFailure(String str, SignalCallbacks signalCallbacks) {
        Log.e(TAG, str);
        signalCallbacks.onFailure(str);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        AppLovinRtbBannerRenderer appLovinRtbBannerRenderer = new AppLovinRtbBannerRenderer(mediationBannerAdConfiguration, mediationAdLoadCallback);
        this.mRtbBannerRenderer = appLovinRtbBannerRenderer;
        appLovinRtbBannerRenderer.loadAd();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        AppLovinRtbInterstitialRenderer appLovinRtbInterstitialRenderer = new AppLovinRtbInterstitialRenderer(mediationInterstitialAdConfiguration, mediationAdLoadCallback);
        this.mRtbInterstitialRenderer = appLovinRtbInterstitialRenderer;
        appLovinRtbInterstitialRenderer.loadAd();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        this.ad = appLovinAd;
        long adIdNumber = appLovinAd.getAdIdNumber();
        StringBuilder sb = new StringBuilder(48);
        sb.append("Rewarded video did load ad: ");
        sb.append(adIdNumber);
        Log.d("INFO", sb.toString());
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.google.ads.mediation.applovin.AppLovinMediationAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                AppLovinMediationAdapter appLovinMediationAdapter = AppLovinMediationAdapter.this;
                appLovinMediationAdapter.mRewardedAdCallback = (MediationRewardedAdCallback) appLovinMediationAdapter.mMediationAdLoadCallback.onSuccess(AppLovinMediationAdapter.this);
            }
        });
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        final String strCreateSDKError = createSDKError(i);
        ApplovinAdapter.log(6, strCreateSDKError);
        if (!isRtbAd) {
            INCENTIVIZED_ADS.remove(this.mZoneId);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.google.ads.mediation.applovin.AppLovinMediationAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                AppLovinMediationAdapter.this.mMediationAdLoadCallback.onFailure(strCreateSDKError);
            }
        });
    }
}
