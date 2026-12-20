package com.jirbo.adcolony;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyAdSize;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyInterstitial;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import com.google.ads.mediation.adcolony.AdColonyMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class AdColonyAdapter extends AdColonyMediationAdapter implements MediationInterstitialAdapter, MediationBannerAdapter {
    private AdColonyAdView adColonyAdView;
    private AdColonyBannerAdListener adColonyBannerAdListener;
    private AdColonyInterstitial adColonyInterstitial;
    private AdColonyAdListener adColonyInterstitialListener;

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        AdColonyInterstitial adColonyInterstitial = this.adColonyInterstitial;
        if (adColonyInterstitial != null) {
            adColonyInterstitial.cancel();
            this.adColonyInterstitial.destroy();
        }
        AdColonyAdListener adColonyAdListener = this.adColonyInterstitialListener;
        if (adColonyAdListener != null) {
            adColonyAdListener.destroy();
        }
        AdColonyAdView adColonyAdView = this.adColonyAdView;
        if (adColonyAdView != null) {
            adColonyAdView.destroy();
        }
        AdColonyBannerAdListener adColonyBannerAdListener = this.adColonyBannerAdListener;
        if (adColonyBannerAdListener != null) {
            adColonyBannerAdListener.destroy();
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, final MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        final String zoneFromRequest = AdColonyManager.getInstance().getZoneFromRequest(AdColonyManager.getInstance().parseZoneList(bundle), bundle2);
        if (TextUtils.isEmpty(zoneFromRequest)) {
            AdError adErrorCreateAdapterError = createAdapterError(101, "Missing or invalid Zone ID.");
            Log.e(TAG, adErrorCreateAdapterError.getMessage());
            mediationInterstitialListener.onAdFailedToLoad(this, adErrorCreateAdapterError);
        } else {
            this.adColonyInterstitialListener = new AdColonyAdListener(this, mediationInterstitialListener);
            AdColonyManager.getInstance().configureAdColony(context, bundle, mediationAdRequest, new AdColonyManager.InitializationListener() { // from class: com.jirbo.adcolony.AdColonyAdapter.1
                @Override // com.jirbo.adcolony.AdColonyManager.InitializationListener
                public void onInitializeSuccess() {
                    AdColony.requestInterstitial(zoneFromRequest, AdColonyAdapter.this.adColonyInterstitialListener);
                }

                @Override // com.jirbo.adcolony.AdColonyManager.InitializationListener
                public void onInitializeFailed(AdError adError) {
                    Log.w(AdColonyMediationAdapter.TAG, adError.getMessage());
                    mediationInterstitialListener.onAdFailedToLoad(AdColonyAdapter.this, adError);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        showAdColonyInterstitial();
    }

    private void showAdColonyInterstitial() {
        AdColonyInterstitial adColonyInterstitial = this.adColonyInterstitial;
        if (adColonyInterstitial != null) {
            adColonyInterstitial.show();
        }
    }

    void setAd(AdColonyInterstitial adColonyInterstitial) {
        this.adColonyInterstitial = adColonyInterstitial;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, final MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        final AdColonyAdSize adColonyAdSizeAdColonyAdSizeFromAdMobAdSize = AdColonyAdapterUtils.adColonyAdSizeFromAdMobAdSize(context, adSize);
        if (adColonyAdSizeAdColonyAdSizeFromAdMobAdSize == null) {
            String strValueOf = String.valueOf(adSize.toString());
            AdError adErrorCreateAdapterError = createAdapterError(104, strValueOf.length() != 0 ? "Failed to request banner with unsupported size: ".concat(strValueOf) : new String("Failed to request banner with unsupported size: "));
            Log.e(TAG, adErrorCreateAdapterError.getMessage());
            mediationBannerListener.onAdFailedToLoad(this, adErrorCreateAdapterError);
            return;
        }
        final String zoneFromRequest = AdColonyManager.getInstance().getZoneFromRequest(AdColonyManager.getInstance().parseZoneList(bundle), bundle2);
        if (TextUtils.isEmpty(zoneFromRequest)) {
            AdError adErrorCreateAdapterError2 = createAdapterError(101, "Failed to request ad: zone ID is null or empty");
            Log.e(TAG, adErrorCreateAdapterError2.getMessage());
            mediationBannerListener.onAdFailedToLoad(this, adErrorCreateAdapterError2);
        } else {
            this.adColonyBannerAdListener = new AdColonyBannerAdListener(this, mediationBannerListener);
            AdColonyManager.getInstance().configureAdColony(context, bundle, mediationAdRequest, new AdColonyManager.InitializationListener() { // from class: com.jirbo.adcolony.AdColonyAdapter.2
                @Override // com.jirbo.adcolony.AdColonyManager.InitializationListener
                public void onInitializeSuccess() {
                    Log.d(AdColonyMediationAdapter.TAG, String.format(Locale.US, "Requesting banner with ad size: %dx%d", Integer.valueOf(adColonyAdSizeAdColonyAdSizeFromAdMobAdSize.getWidth()), Integer.valueOf(adColonyAdSizeAdColonyAdSizeFromAdMobAdSize.getHeight())));
                    AdColony.requestAdView(zoneFromRequest, AdColonyAdapter.this.adColonyBannerAdListener, adColonyAdSizeAdColonyAdSizeFromAdMobAdSize);
                }

                @Override // com.jirbo.adcolony.AdColonyManager.InitializationListener
                public void onInitializeFailed(AdError adError) {
                    Log.w(AdColonyMediationAdapter.TAG, adError.getMessage());
                    mediationBannerListener.onAdFailedToLoad(AdColonyAdapter.this, adError);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.adColonyAdView;
    }

    void setAdView(AdColonyAdView adColonyAdView) {
        this.adColonyAdView = adColonyAdView;
    }
}
