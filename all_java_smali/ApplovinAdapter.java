package com.applovin.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.ads.mediation.applovin.AppLovinInitializer;
import com.google.ads.mediation.applovin.AppLovinMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.OnContextChangedListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class ApplovinAdapter extends AppLovinMediationAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, OnContextChangedListener, MediationRewardedAd {
    private static final boolean LOGGING_ENABLED = true;
    private static final HashMap<String, WeakReference<ApplovinAdapter>> appLovinInterstitialAds = new HashMap<>();
    private AppLovinAd appLovinInterstitialAd;
    private AppLovinAdView mAdView;
    private Context mContext;
    private MediationInterstitialListener mMediationInterstitialListener;
    private Bundle mNetworkExtras;
    private AppLovinSdk mSdk;
    private String mZoneId;

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        String strRetrieveSdkKey = AppLovinUtils.retrieveSdkKey(context, bundle);
        if (TextUtils.isEmpty(strRetrieveSdkKey)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            log(6, adError.getMessage());
            mediationInterstitialListener.onAdFailedToLoad(this, adError);
            return;
        }
        AppLovinInitializer.getInstance().initialize(context, strRetrieveSdkKey, new AnonymousClass1(bundle, mediationInterstitialListener, context, bundle2));
    }

    /* JADX INFO: renamed from: com.applovin.mediation.ApplovinAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements AppLovinInitializer.OnInitializeSuccessListener {
        final /* synthetic */ Context val$context;
        final /* synthetic */ MediationInterstitialListener val$interstitialListener;
        final /* synthetic */ Bundle val$networkExtras;
        final /* synthetic */ Bundle val$serverParameters;

        AnonymousClass1(Bundle bundle, MediationInterstitialListener mediationInterstitialListener, Context context, Bundle bundle2) {
            this.val$serverParameters = bundle;
            this.val$interstitialListener = mediationInterstitialListener;
            this.val$context = context;
            this.val$networkExtras = bundle2;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
        public void onInitializeSuccess(String str) {
            ApplovinAdapter.this.mZoneId = AppLovinUtils.retrieveZoneId(this.val$serverParameters);
            if (!ApplovinAdapter.appLovinInterstitialAds.containsKey(ApplovinAdapter.this.mZoneId) || ((WeakReference) ApplovinAdapter.appLovinInterstitialAds.get(ApplovinAdapter.this.mZoneId)).get() == null) {
                ApplovinAdapter.appLovinInterstitialAds.put(ApplovinAdapter.this.mZoneId, new WeakReference(ApplovinAdapter.this));
                ApplovinAdapter.this.mSdk = AppLovinUtils.retrieveSdk(this.val$serverParameters, this.val$context);
                ApplovinAdapter.this.mContext = this.val$context;
                ApplovinAdapter.this.mNetworkExtras = this.val$networkExtras;
                ApplovinAdapter.this.mMediationInterstitialListener = this.val$interstitialListener;
                String strValueOf = String.valueOf(ApplovinAdapter.this.mZoneId);
                ApplovinAdapter.log(3, strValueOf.length() != 0 ? "Requesting interstitial for zone: ".concat(strValueOf) : new String("Requesting interstitial for zone: "));
                AppLovinAdLoadListener appLovinAdLoadListener = new AppLovinAdLoadListener() { // from class: com.applovin.mediation.ApplovinAdapter.1.1
                    @Override // com.applovin.sdk.AppLovinAdLoadListener
                    public void adReceived(AppLovinAd appLovinAd) {
                        long adIdNumber = appLovinAd.getAdIdNumber();
                        String str2 = ApplovinAdapter.this.mZoneId;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 57);
                        sb.append("Interstitial did load ad: ");
                        sb.append(adIdNumber);
                        sb.append(" for zone: ");
                        sb.append(str2);
                        ApplovinAdapter.log(3, sb.toString());
                        ApplovinAdapter.this.appLovinInterstitialAd = appLovinAd;
                        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.mediation.ApplovinAdapter.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ApplovinAdapter.this.mMediationInterstitialListener.onAdLoaded(ApplovinAdapter.this);
                            }
                        });
                    }

                    @Override // com.applovin.sdk.AppLovinAdLoadListener
                    public void failedToReceiveAd(final int i) {
                        ApplovinAdapter.log(6, AppLovinMediationAdapter.createSDKError(i));
                        ApplovinAdapter.this.unregister();
                        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.mediation.ApplovinAdapter.1.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ApplovinAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(ApplovinAdapter.this, i);
                            }
                        });
                    }
                };
                if (!TextUtils.isEmpty(ApplovinAdapter.this.mZoneId)) {
                    ApplovinAdapter.this.mSdk.getAdService().loadNextAdForZoneId(ApplovinAdapter.this.mZoneId, appLovinAdLoadListener);
                    return;
                } else {
                    ApplovinAdapter.this.mSdk.getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
                    return;
                }
            }
            ApplovinAdapter.log(6, AppLovinMediationAdapter.createAdapterError(105, "Cannot load multiple interstitial ads with the same Zone ID. Display one ad before attempting to load another."));
            this.val$interstitialListener.onAdFailedToLoad(ApplovinAdapter.this, 105);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        this.mSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.mNetworkExtras));
        AppLovinInterstitialAdDialog appLovinInterstitialAdDialogCreate = AppLovinInterstitialAd.create(this.mSdk, this.mContext);
        AppLovinInterstitialAdListener appLovinInterstitialAdListener = new AppLovinInterstitialAdListener(this, this.mMediationInterstitialListener);
        appLovinInterstitialAdDialogCreate.setAdDisplayListener(appLovinInterstitialAdListener);
        appLovinInterstitialAdDialogCreate.setAdClickListener(appLovinInterstitialAdListener);
        appLovinInterstitialAdDialogCreate.setAdVideoPlaybackListener(appLovinInterstitialAdListener);
        if (this.appLovinInterstitialAd == null) {
            log(3, "Attempting to show interstitial before one was loaded.");
            if (TextUtils.isEmpty(this.mZoneId) && appLovinInterstitialAdDialogCreate.isAdReadyToDisplay()) {
                log(3, "Showing interstitial preloaded by SDK.");
                appLovinInterstitialAdDialogCreate.show();
                return;
            } else {
                this.mMediationInterstitialListener.onAdOpened(this);
                this.mMediationInterstitialListener.onAdClosed(this);
                return;
            }
        }
        String strValueOf = String.valueOf(this.mZoneId);
        log(3, strValueOf.length() != 0 ? "Showing interstitial for zone: ".concat(strValueOf) : new String("Showing interstitial for zone: "));
        appLovinInterstitialAdDialogCreate.showAndRender(this.appLovinInterstitialAd);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(final Context context, final MediationBannerListener mediationBannerListener, final Bundle bundle, final AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        String strRetrieveSdkKey = AppLovinUtils.retrieveSdkKey(context, bundle);
        if (TextUtils.isEmpty(strRetrieveSdkKey)) {
            AdError adError = new AdError(110, "Missing or invalid SDK Key.", AppLovinMediationAdapter.ERROR_DOMAIN);
            log(6, adError.getMessage());
            mediationBannerListener.onAdFailedToLoad(this, adError);
            return;
        }
        AppLovinInitializer.getInstance().initialize(context, strRetrieveSdkKey, new AppLovinInitializer.OnInitializeSuccessListener() { // from class: com.applovin.mediation.ApplovinAdapter.2
            @Override // com.google.ads.mediation.applovin.AppLovinInitializer.OnInitializeSuccessListener
            public void onInitializeSuccess(String str) {
                ApplovinAdapter.this.mSdk = AppLovinUtils.retrieveSdk(bundle, context);
                ApplovinAdapter.this.mZoneId = AppLovinUtils.retrieveZoneId(bundle);
                AppLovinAdSize appLovinAdSizeAppLovinAdSizeFromAdMobAdSize = AppLovinUtils.appLovinAdSizeFromAdMobAdSize(context, adSize);
                if (appLovinAdSizeAppLovinAdSizeFromAdMobAdSize == null) {
                    String strValueOf = String.valueOf(adSize.toString());
                    ApplovinAdapter.log(6, AppLovinMediationAdapter.createAdapterError(101, strValueOf.length() != 0 ? "Failed to request banner with unsupported size: ".concat(strValueOf) : new String("Failed to request banner with unsupported size: ")));
                    mediationBannerListener.onAdFailedToLoad(ApplovinAdapter.this, 101);
                }
                String strValueOf2 = String.valueOf(appLovinAdSizeAppLovinAdSizeFromAdMobAdSize);
                String str2 = ApplovinAdapter.this.mZoneId;
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 37 + String.valueOf(str2).length());
                sb.append("Requesting banner of size ");
                sb.append(strValueOf2);
                sb.append(" for zone: ");
                sb.append(str2);
                ApplovinAdapter.log(3, sb.toString());
                ApplovinAdapter.this.mAdView = new AppLovinAdView(ApplovinAdapter.this.mSdk, appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, context);
                AppLovinBannerAdListener appLovinBannerAdListener = new AppLovinBannerAdListener(ApplovinAdapter.this.mZoneId, ApplovinAdapter.this.mAdView, ApplovinAdapter.this, mediationBannerListener);
                ApplovinAdapter.this.mAdView.setAdDisplayListener(appLovinBannerAdListener);
                ApplovinAdapter.this.mAdView.setAdClickListener(appLovinBannerAdListener);
                ApplovinAdapter.this.mAdView.setAdViewEventListener(appLovinBannerAdListener);
                if (!TextUtils.isEmpty(ApplovinAdapter.this.mZoneId)) {
                    ApplovinAdapter.this.mSdk.getAdService().loadNextAdForZoneId(ApplovinAdapter.this.mZoneId, appLovinBannerAdListener);
                } else {
                    ApplovinAdapter.this.mSdk.getAdService().loadNextAd(appLovinAdSizeAppLovinAdSizeFromAdMobAdSize, appLovinBannerAdListener);
                }
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    @Override // com.google.android.gms.ads.mediation.OnContextChangedListener
    public void onContextChanged(Context context) {
        if (context != null) {
            String strValueOf = String.valueOf(context);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 17);
            sb.append("Context changed: ");
            sb.append(strValueOf);
            log(3, sb.toString());
            this.mContext = context;
        }
    }

    public static void log(int i, String str) {
        Log.println(i, "AppLovinAdapter", str);
    }

    void unregister() {
        if (!TextUtils.isEmpty(this.mZoneId) && appLovinInterstitialAds.containsKey(this.mZoneId) && equals(appLovinInterstitialAds.get(this.mZoneId).get())) {
            appLovinInterstitialAds.remove(this.mZoneId);
        }
    }
}
