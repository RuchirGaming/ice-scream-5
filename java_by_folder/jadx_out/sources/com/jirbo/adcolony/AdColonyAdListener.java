package com.jirbo.adcolony;

import android.util.Log;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyZone;
import com.google.ads.mediation.adcolony.AdColonyMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class AdColonyAdListener extends AdColonyInterstitialListener {
    private AdColonyAdapter adapter;
    private MediationInterstitialListener mediationInterstitialListener;

    AdColonyAdListener(AdColonyAdapter adColonyAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.mediationInterstitialListener = mediationInterstitialListener;
        this.adapter = adColonyAdapter;
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(adColonyInterstitial);
        this.mediationInterstitialListener.onAdLoaded(this.adapter);
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onClicked(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(adColonyInterstitial);
        this.mediationInterstitialListener.onAdClicked(this.adapter);
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onClosed(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(adColonyInterstitial);
        this.mediationInterstitialListener.onAdClosed(this.adapter);
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onExpiring(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter != null) {
            adColonyAdapter.setAd(adColonyInterstitial);
            AdColony.requestInterstitial(adColonyInterstitial.getZoneID(), this);
        }
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onIAPEvent(AdColonyInterstitial adColonyInterstitial, String str, int i) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter != null) {
            adColonyAdapter.setAd(adColonyInterstitial);
        }
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onLeftApplication(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(adColonyInterstitial);
        this.mediationInterstitialListener.onAdLeftApplication(this.adapter);
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onOpened(AdColonyInterstitial adColonyInterstitial) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(adColonyInterstitial);
        this.mediationInterstitialListener.onAdOpened(this.adapter);
    }

    @Override // com.adcolony.sdk.AdColonyInterstitialListener
    public void onRequestNotFilled(AdColonyZone adColonyZone) {
        AdColonyAdapter adColonyAdapter = this.adapter;
        if (adColonyAdapter == null || this.mediationInterstitialListener == null) {
            return;
        }
        adColonyAdapter.setAd(null);
        AdError adErrorCreateSdkError = AdColonyMediationAdapter.createSdkError();
        Log.w(AdColonyMediationAdapter.TAG, adErrorCreateSdkError.getMessage());
        this.mediationInterstitialListener.onAdFailedToLoad(this.adapter, adErrorCreateSdkError);
    }

    void destroy() {
        this.adapter = null;
        this.mediationInterstitialListener = null;
    }
}
