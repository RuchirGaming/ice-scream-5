package com.applovin.mediation.adapters;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Banners;
import com.vungle.warren.BuildConfig;
import com.vungle.warren.InitCallback;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Plugin;
import com.vungle.warren.Vungle;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.VungleBanner;
import com.vungle.warren.VungleNativeAd;
import com.vungle.warren.VungleSettings;
import com.vungle.warren.error.VungleException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class VungleMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private static final int BID_TOKEN_SIZE_LIMIT = 10;
    private static final AtomicBoolean INITIALIZED = new AtomicBoolean();
    private static MaxAdapter.InitializationStatus sStatus;
    private VungleBanner bannerAd;
    private VungleNativeAd mrecAd;
    private View mrecAdView;

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return "6.9.1.0";
    }

    public VungleMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        checkExistence(Vungle.class);
        updateUserPrivacySettings(maxAdapterInitializationParameters);
        if (INITIALIZED.compareAndSet(false, true)) {
            String string = maxAdapterInitializationParameters.getServerParameters().getString("app_id", null);
            log("Initializing Vungle SDK with app id: " + string + "...");
            sStatus = MaxAdapter.InitializationStatus.INITIALIZING;
            Plugin.addWrapperInfo(VungleApiClient.WrapperFramework.max, getAdapterVersion());
            Vungle.init(string, activity.getApplicationContext(), new InitCallback() { // from class: com.applovin.mediation.adapters.VungleMediationAdapter.1
                @Override // com.vungle.warren.InitCallback
                public void onSuccess() {
                    VungleMediationAdapter.this.log("Vungle SDK initialized");
                    MaxAdapter.InitializationStatus unused = VungleMediationAdapter.sStatus = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    onCompletionListener.onCompletion(VungleMediationAdapter.sStatus, null);
                }

                @Override // com.vungle.warren.InitCallback
                public void onError(VungleException vungleException) {
                    VungleMediationAdapter.this.log("Vungle SDK failed to initialize with error", vungleException);
                    MaxAdapter.InitializationStatus unused = VungleMediationAdapter.sStatus = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                    onCompletionListener.onCompletion(VungleMediationAdapter.sStatus, vungleException.getLocalizedMessage());
                }

                @Override // com.vungle.warren.InitCallback
                public void onAutoCacheAdAvailable(String str) {
                    VungleMediationAdapter.this.log("Auto-cached ad " + str);
                }
            }, new VungleSettings.Builder().disableBannerRefresh().build());
            return;
        }
        log("Vungle SDK already initialized");
        onCompletionListener.onCompletion(sStatus, null);
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return getVersionString(BuildConfig.class, "VERSION_NAME");
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        VungleNativeAd vungleNativeAd;
        VungleBanner vungleBanner = this.bannerAd;
        if (vungleBanner != null) {
            vungleBanner.destroyAd();
            this.bannerAd = null;
        }
        if (this.mrecAdView == null || (vungleNativeAd = this.mrecAd) == null) {
            return;
        }
        vungleNativeAd.finishDisplayingAd();
        this.mrecAd = null;
        this.mrecAdView = null;
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        log("Collecting signal...");
        if (!Vungle.isInitialized()) {
            maxSignalCollectionListener.onSignalCollectionFailed("Vungle SDK not successfully initialized");
        } else {
            maxSignalCollectionListener.onSignalCollected(Vungle.getAvailableBidTokens(activity.getApplicationContext(), 10));
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Loading interstitial ad for placement: " + thirdPartyAdPlacementId + "...");
        if (!Vungle.isInitialized()) {
            log("Vungle SDK not successfully initialized: failing interstitial ad load...");
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        if (Vungle.canPlayAd(thirdPartyAdPlacementId)) {
            log("Interstitial ad loaded");
            maxInterstitialAdapterListener.onInterstitialAdLoaded();
        } else {
            if (isValidPlacement(maxAdapterResponseParameters)) {
                updateUserPrivacySettings(maxAdapterResponseParameters);
                Vungle.loadAd(thirdPartyAdPlacementId, new LoadAdCallback() { // from class: com.applovin.mediation.adapters.VungleMediationAdapter.2
                    @Override // com.vungle.warren.LoadAdCallback
                    public void onAdLoad(String str) {
                        VungleMediationAdapter.this.log("Interstitial ad loaded");
                        maxInterstitialAdapterListener.onInterstitialAdLoaded();
                    }

                    @Override // com.vungle.warren.LoadAdCallback
                    public void onError(String str, VungleException vungleException) {
                        MaxAdapterError maxError = VungleMediationAdapter.toMaxError(vungleException);
                        VungleMediationAdapter.this.log("Interstitial ad for placement " + str + " failed to load with error: " + maxError);
                        maxInterstitialAdapterListener.onInterstitialAdLoadFailed(maxError);
                    }
                });
                return;
            }
            log("Interstitial ad failed to load due to an invalid placement id: " + thirdPartyAdPlacementId);
            maxInterstitialAdapterListener.onInterstitialAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing interstitial ad for placement: " + thirdPartyAdPlacementId + "...");
        if (Vungle.canPlayAd(thirdPartyAdPlacementId)) {
            Vungle.playAd(thirdPartyAdPlacementId, retrieveAdConfig(maxAdapterResponseParameters.getServerParameters()), new InterstitialAdListener(maxInterstitialAdapterListener));
        } else {
            log("Interstitial ad not ready");
            maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(MaxAdapterError.AD_NOT_READY);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Loading rewarded ad for placement: " + thirdPartyAdPlacementId + "...");
        if (!Vungle.isInitialized()) {
            log("Vungle SDK not successfully initialized: failing rewarded ad load...");
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        if (Vungle.canPlayAd(thirdPartyAdPlacementId)) {
            log("Rewarded ad loaded");
            maxRewardedAdapterListener.onRewardedAdLoaded();
        } else {
            if (isValidPlacement(maxAdapterResponseParameters)) {
                updateUserPrivacySettings(maxAdapterResponseParameters);
                Vungle.loadAd(thirdPartyAdPlacementId, new LoadAdCallback() { // from class: com.applovin.mediation.adapters.VungleMediationAdapter.3
                    @Override // com.vungle.warren.LoadAdCallback
                    public void onAdLoad(String str) {
                        VungleMediationAdapter.this.log("Rewarded ad loaded");
                        maxRewardedAdapterListener.onRewardedAdLoaded();
                    }

                    @Override // com.vungle.warren.LoadAdCallback
                    public void onError(String str, VungleException vungleException) {
                        MaxAdapterError maxError = VungleMediationAdapter.toMaxError(vungleException);
                        VungleMediationAdapter.this.log("Rewarded ad for placement " + str + " failed to load with error: " + maxError);
                        maxRewardedAdapterListener.onRewardedAdLoadFailed(maxError);
                    }
                });
                return;
            }
            log("Rewarded ad failed to load due to an invalid placement id: " + thirdPartyAdPlacementId);
            maxRewardedAdapterListener.onRewardedAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing rewarded ad for placement: " + thirdPartyAdPlacementId + "...");
        if (Vungle.canPlayAd(thirdPartyAdPlacementId)) {
            configureReward(maxAdapterResponseParameters);
            Vungle.playAd(thirdPartyAdPlacementId, retrieveAdConfig(maxAdapterResponseParameters.getServerParameters()), new RewardedAdListener(maxRewardedAdapterListener));
        } else {
            log("Rewarded ad not ready");
            maxRewardedAdapterListener.onRewardedAdDisplayFailed(MaxAdapterError.AD_NOT_READY);
        }
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        String label = maxAdFormat.getLabel();
        log("Loading " + label + " adView ad for placement: " + maxAdapterResponseParameters.getThirdPartyAdPlacementId() + "...");
        if (!Vungle.isInitialized()) {
            log("Vungle SDK not successfully initialized: failing rewarded ad load...");
            maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.NOT_INITIALIZED);
            return;
        }
        AdViewAdListener adViewAdListener = new AdViewAdListener(label, maxAdViewAdapterListener);
        if (MaxAdFormat.BANNER == maxAdFormat || MaxAdFormat.LEADER == maxAdFormat) {
            loadBannerAd(maxAdapterResponseParameters, maxAdFormat, maxAdViewAdapterListener, adViewAdListener);
        } else {
            loadMRecAd(maxAdapterResponseParameters, maxAdViewAdapterListener, adViewAdListener);
        }
    }

    private void loadBannerAd(MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdFormat maxAdFormat, final MaxAdViewAdapterListener maxAdViewAdapterListener, final PlayAdCallback playAdCallback) {
        final AdConfig.AdSize adSizeVungleBannerAdSize = vungleBannerAdSize(maxAdFormat);
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        if (Banners.canPlayAd(thirdPartyAdPlacementId, adSizeVungleBannerAdSize)) {
            showBannerAd(thirdPartyAdPlacementId, maxAdFormat, adSizeVungleBannerAdSize, maxAdViewAdapterListener, playAdCallback);
            return;
        }
        if (isValidPlacement(maxAdapterResponseParameters)) {
            updateUserPrivacySettings(maxAdapterResponseParameters);
            Banners.loadBanner(thirdPartyAdPlacementId, adSizeVungleBannerAdSize, new LoadAdCallback() { // from class: com.applovin.mediation.adapters.VungleMediationAdapter.4
                @Override // com.vungle.warren.LoadAdCallback
                public void onAdLoad(String str) {
                    VungleMediationAdapter.this.showBannerAd(thirdPartyAdPlacementId, maxAdFormat, adSizeVungleBannerAdSize, maxAdViewAdapterListener, playAdCallback);
                }

                @Override // com.vungle.warren.LoadAdCallback
                public void onError(String str, VungleException vungleException) {
                    MaxAdapterError maxError = VungleMediationAdapter.toMaxError(vungleException);
                    VungleMediationAdapter.this.log(maxAdFormat.getLabel() + " ad for placement " + str + " failed to load with error: " + maxError);
                    maxAdViewAdapterListener.onAdViewAdLoadFailed(maxError);
                }
            });
            return;
        }
        log(maxAdFormat.getLabel() + " ad failed to load due to an invalid placement id: " + thirdPartyAdPlacementId);
        maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBannerAd(String str, MaxAdFormat maxAdFormat, AdConfig.AdSize adSize, MaxAdViewAdapterListener maxAdViewAdapterListener, PlayAdCallback playAdCallback) {
        String label = maxAdFormat.getLabel();
        log("Showing " + label + " ad for placement: " + str + "...");
        VungleBanner banner = Banners.getBanner(str, adSize, playAdCallback);
        this.bannerAd = banner;
        if (banner != null) {
            log(label + " ad loaded");
            maxAdViewAdapterListener.onAdViewAdLoaded(this.bannerAd);
            return;
        }
        MaxAdapterError maxAdapterError = MaxAdapterError.INVALID_LOAD_STATE;
        log(label + " ad failed to load: " + maxAdapterError);
        maxAdViewAdapterListener.onAdViewAdLoadFailed(maxAdapterError);
    }

    private void loadMRecAd(final MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdViewAdapterListener maxAdViewAdapterListener, final PlayAdCallback playAdCallback) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        if (Vungle.canPlayAd(thirdPartyAdPlacementId)) {
            showMRecAd(maxAdapterResponseParameters, maxAdViewAdapterListener, playAdCallback);
            return;
        }
        if (isValidPlacement(maxAdapterResponseParameters)) {
            updateUserPrivacySettings(maxAdapterResponseParameters);
            Vungle.loadAd(thirdPartyAdPlacementId, new LoadAdCallback() { // from class: com.applovin.mediation.adapters.VungleMediationAdapter.5
                @Override // com.vungle.warren.LoadAdCallback
                public void onAdLoad(String str) {
                    VungleMediationAdapter.this.showMRecAd(maxAdapterResponseParameters, maxAdViewAdapterListener, playAdCallback);
                }

                @Override // com.vungle.warren.LoadAdCallback
                public void onError(String str, VungleException vungleException) {
                    MaxAdapterError maxError = VungleMediationAdapter.toMaxError(vungleException);
                    VungleMediationAdapter.this.log("MREC ad for placement " + str + " failed to load with error: " + maxError);
                    maxAdViewAdapterListener.onAdViewAdLoadFailed(maxError);
                }
            });
            return;
        }
        log("MREC ad failed to load due to an invalid placement id: " + thirdPartyAdPlacementId);
        maxAdViewAdapterListener.onAdViewAdLoadFailed(MaxAdapterError.INVALID_CONFIGURATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMRecAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdViewAdapterListener maxAdViewAdapterListener, PlayAdCallback playAdCallback) {
        String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing MREC ad for placement: " + thirdPartyAdPlacementId + "...");
        AdConfig adConfigRetrieveAdConfig = retrieveAdConfig(maxAdapterResponseParameters.getServerParameters());
        adConfigRetrieveAdConfig.setAdSize(AdConfig.AdSize.VUNGLE_MREC);
        VungleNativeAd nativeAd = Vungle.getNativeAd(thirdPartyAdPlacementId, adConfigRetrieveAdConfig, playAdCallback);
        this.mrecAd = nativeAd;
        if (nativeAd != null) {
            View viewRenderNativeView = nativeAd.renderNativeView();
            this.mrecAdView = viewRenderNativeView;
            if (viewRenderNativeView != null) {
                log("MREC ad loaded");
                maxAdViewAdapterListener.onAdViewAdLoaded(this.mrecAdView);
                return;
            }
            MaxAdapterError maxAdapterError = MaxAdapterError.NO_FILL;
            log("MREC ad failed to load: " + maxAdapterError);
            maxAdViewAdapterListener.onAdViewAdLoadFailed(maxAdapterError);
            return;
        }
        MaxAdapterError maxAdapterError2 = MaxAdapterError.INVALID_LOAD_STATE;
        log("MREC ad failed to load: " + maxAdapterError2);
        maxAdViewAdapterListener.onAdViewAdLoadFailed(maxAdapterError2);
    }

    private boolean isValidPlacement(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        return Vungle.getValidPlacements().contains(maxAdapterResponseParameters.getThirdPartyAdPlacementId()) || maxAdapterResponseParameters.isTesting();
    }

    private void updateUserPrivacySettings(MaxAdapterParameters maxAdapterParameters) {
        Boolean privacySetting;
        Boolean privacySetting2;
        if (getWrappingSdk().getConfiguration().getConsentDialogState() == AppLovinSdkConfiguration.ConsentDialogState.APPLIES && (privacySetting2 = getPrivacySetting("hasUserConsent", maxAdapterParameters)) != null) {
            Vungle.updateConsentStatus(privacySetting2.booleanValue() ? Vungle.Consent.OPTED_IN : Vungle.Consent.OPTED_OUT, "");
        }
        if (AppLovinSdk.VERSION_CODE < 91100 || (privacySetting = getPrivacySetting("isDoNotSell", maxAdapterParameters)) == null) {
            return;
        }
        Vungle.updateCCPAStatus(privacySetting.booleanValue() ? Vungle.Consent.OPTED_OUT : Vungle.Consent.OPTED_IN);
    }

    private Boolean getPrivacySetting(String str, MaxAdapterParameters maxAdapterParameters) {
        try {
            return (Boolean) maxAdapterParameters.getClass().getMethod(str, new Class[0]).invoke(maxAdapterParameters, new Object[0]);
        } catch (Exception e) {
            log("Error getting privacy setting " + str + " with exception: ", e);
            return AppLovinSdk.VERSION_CODE >= 9140000 ? null : false;
        }
    }

    private AdConfig retrieveAdConfig(Bundle bundle) {
        AdConfig adConfig = new AdConfig();
        if (bundle.containsKey("ordinal")) {
            adConfig.setOrdinal(bundle.getInt("ordinal"));
        }
        if (bundle.containsKey("immersive_mode")) {
            adConfig.setImmersiveMode(bundle.getBoolean("immersive_mode"));
        }
        if (bundle.containsKey("is_muted")) {
            adConfig.setMuted(bundle.getBoolean("is_muted"));
        }
        return adConfig;
    }

    private AdConfig.AdSize vungleBannerAdSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return AdConfig.AdSize.BANNER;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return AdConfig.AdSize.BANNER_LEADERBOARD;
        }
        throw new IllegalArgumentException("Unsupported banner ad format: " + maxAdFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MaxAdapterError toMaxError(VungleException vungleException) {
        MaxAdapterError maxAdapterError;
        int exceptionCode = vungleException.getExceptionCode();
        if (exceptionCode == 1) {
            maxAdapterError = MaxAdapterError.NO_FILL;
        } else if (exceptionCode == 2) {
            maxAdapterError = MaxAdapterError.UNSPECIFIED;
        } else if (exceptionCode == 3) {
            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
        } else if (exceptionCode == 4) {
            maxAdapterError = MaxAdapterError.INVALID_LOAD_STATE;
        } else if (exceptionCode == 6 || exceptionCode == 7 || exceptionCode == 9) {
            maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
        } else if (exceptionCode == 10) {
            maxAdapterError = MaxAdapterError.INTERNAL_ERROR;
        } else if (exceptionCode == 11) {
            maxAdapterError = MaxAdapterError.NO_CONNECTION;
        } else if (exceptionCode == 13) {
            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
        } else if (exceptionCode == 14) {
            maxAdapterError = MaxAdapterError.SERVER_ERROR;
        } else {
            maxAdapterError = MaxAdapterError.UNSPECIFIED;
        }
        return new MaxAdapterError(maxAdapterError.getErrorCode(), maxAdapterError.getErrorMessage(), exceptionCode, vungleException.getLocalizedMessage());
    }

    private class InterstitialAdListener implements PlayAdCallback {
        private final MaxInterstitialAdapterListener listener;

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str, boolean z, boolean z2) {
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdRewarded(String str) {
        }

        InterstitialAdListener(MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
            this.listener = maxInterstitialAdapterListener;
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdStart(String str) {
            VungleMediationAdapter.this.log("Interstitial ad started");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdViewed(String str) {
            VungleMediationAdapter.this.log("Interstitial ad displayed");
            this.listener.onInterstitialAdDisplayed();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdClick(String str) {
            VungleMediationAdapter.this.log("Interstitial ad clicked");
            this.listener.onInterstitialAdClicked();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdLeftApplication(String str) {
            VungleMediationAdapter.this.log("Interstitial ad left application");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str) {
            VungleMediationAdapter.this.log("Interstitial ad hidden");
            this.listener.onInterstitialAdHidden();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onError(String str, VungleException vungleException) {
            VungleMediationAdapter.this.log("Interstitial ad failed to display");
            this.listener.onInterstitialAdDisplayFailed(VungleMediationAdapter.toMaxError(vungleException));
        }
    }

    private class RewardedAdListener implements PlayAdCallback {
        private boolean hasGrantedReward;
        private final MaxRewardedAdapterListener listener;

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str, boolean z, boolean z2) {
        }

        RewardedAdListener(MaxRewardedAdapterListener maxRewardedAdapterListener) {
            this.listener = maxRewardedAdapterListener;
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdStart(String str) {
            VungleMediationAdapter.this.log("Rewarded ad started");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdViewed(String str) {
            VungleMediationAdapter.this.log("Rewarded ad displayed");
            this.listener.onRewardedAdDisplayed();
            this.listener.onRewardedAdVideoStarted();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdClick(String str) {
            VungleMediationAdapter.this.log("Rewarded ad clicked");
            this.listener.onRewardedAdClicked();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdRewarded(String str) {
            VungleMediationAdapter.this.log("Rewarded ad user did earn reward");
            this.hasGrantedReward = true;
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdLeftApplication(String str) {
            VungleMediationAdapter.this.log("Rewarded ad left application");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str) {
            VungleMediationAdapter.this.log("Rewarded ad video completed");
            this.listener.onRewardedAdVideoCompleted();
            if (this.hasGrantedReward || VungleMediationAdapter.this.shouldAlwaysRewardUser()) {
                MaxReward reward = VungleMediationAdapter.this.getReward();
                VungleMediationAdapter.this.log("Rewarded user with reward: " + reward);
                this.listener.onUserRewarded(reward);
            }
            VungleMediationAdapter.this.log("Rewarded ad hidden");
            this.listener.onRewardedAdHidden();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onError(String str, VungleException vungleException) {
            VungleMediationAdapter.this.log("Rewarded ad failed to display");
            this.listener.onRewardedAdDisplayFailed(VungleMediationAdapter.toMaxError(vungleException));
        }
    }

    private class AdViewAdListener implements PlayAdCallback {
        private final String adFormatLabel;
        private final MaxAdViewAdapterListener listener;

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str, boolean z, boolean z2) {
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdRewarded(String str) {
        }

        AdViewAdListener(String str, MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.adFormatLabel = str;
            this.listener = maxAdViewAdapterListener;
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdStart(String str) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad started");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdViewed(String str) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad displayed");
            this.listener.onAdViewAdDisplayed();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdClick(String str) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad clicked");
            this.listener.onAdViewAdClicked();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdLeftApplication(String str) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad left application");
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onAdEnd(String str) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad hidden");
            this.listener.onAdViewAdHidden();
        }

        @Override // com.vungle.warren.PlayAdCallback
        public void onError(String str, VungleException vungleException) {
            VungleMediationAdapter.this.log(this.adFormatLabel + " ad display failed");
            this.listener.onAdViewAdDisplayFailed(VungleMediationAdapter.toMaxError(vungleException));
        }
    }
}
