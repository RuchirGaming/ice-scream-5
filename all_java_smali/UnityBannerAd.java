package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.banners.BannerErrorInfo;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class UnityBannerAd extends UnityMediationAdapter implements MediationBannerAdapter {
    private String bannerPlacementId;
    private String gameId;
    private BannerView mBannerView;
    private MediationBannerListener mMediationBannerListener;
    private BannerView.IListener mUnityBannerListener = new BannerView.Listener() { // from class: com.google.ads.mediation.unity.UnityBannerAd.1
        @Override // com.unity3d.services.banners.BannerView.Listener, com.unity3d.services.banners.BannerView.IListener
        public void onBannerLoaded(BannerView bannerView) {
            String str = UnityMediationAdapter.TAG;
            String placementId = UnityBannerAd.this.mBannerView.getPlacementId();
            StringBuilder sb = new StringBuilder(String.valueOf(placementId).length() + 57);
            sb.append("Unity Ads finished loading banner ad for placement ID '");
            sb.append(placementId);
            sb.append("'.");
            Log.v(str, sb.toString());
            if (UnityBannerAd.this.mMediationBannerListener == null) {
                return;
            }
            UnityBannerAd.this.mMediationBannerListener.onAdLoaded(UnityBannerAd.this);
        }

        @Override // com.unity3d.services.banners.BannerView.Listener, com.unity3d.services.banners.BannerView.IListener
        public void onBannerClick(BannerView bannerView) {
            String str = UnityMediationAdapter.TAG;
            String placementId = UnityBannerAd.this.mBannerView.getPlacementId();
            StringBuilder sb = new StringBuilder(String.valueOf(placementId).length() + 49);
            sb.append("Unity Ads banner for placement ID '");
            sb.append(placementId);
            sb.append("' was clicked.");
            Log.v(str, sb.toString());
            if (UnityBannerAd.this.mMediationBannerListener == null) {
                return;
            }
            UnityBannerAd.this.mMediationBannerListener.onAdClicked(UnityBannerAd.this);
            UnityBannerAd.this.mMediationBannerListener.onAdOpened(UnityBannerAd.this);
        }

        @Override // com.unity3d.services.banners.BannerView.Listener, com.unity3d.services.banners.BannerView.IListener
        public void onBannerFailedToLoad(BannerView bannerView, BannerErrorInfo bannerErrorInfo) {
            String strCreateSDKError = UnityAdsAdapterUtils.createSDKError(bannerErrorInfo);
            String str = UnityMediationAdapter.TAG;
            String strValueOf = String.valueOf(strCreateSDKError);
            Log.w(str, strValueOf.length() != 0 ? "Unity Ads banner failed to load: ".concat(strValueOf) : new String("Unity Ads banner failed to load: "));
            if (UnityBannerAd.this.mMediationBannerListener != null) {
                UnityBannerAd.this.mMediationBannerListener.onAdFailedToLoad(UnityBannerAd.this, UnityAdsAdapterUtils.getMediationErrorCode(bannerErrorInfo));
            }
        }

        @Override // com.unity3d.services.banners.BannerView.Listener, com.unity3d.services.banners.BannerView.IListener
        public void onBannerLeftApplication(BannerView bannerView) {
            String str = UnityMediationAdapter.TAG;
            String placementId = UnityBannerAd.this.mBannerView.getPlacementId();
            StringBuilder sb = new StringBuilder(String.valueOf(placementId).length() + 62);
            sb.append("Unity Ads banner for placement ID '");
            sb.append(placementId);
            sb.append("' has left the application.");
            Log.v(str, sb.toString());
            UnityBannerAd.this.mMediationBannerListener.onAdLeftApplication(UnityBannerAd.this);
        }
    };

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        BannerView bannerView = this.mBannerView;
        if (bannerView != null) {
            bannerView.destroy();
        }
        this.mBannerView = null;
        this.mMediationBannerListener = null;
        this.mUnityBannerListener = null;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(final Context context, MediationBannerListener listener, Bundle serverParameters, final AdSize adSize, MediationAdRequest adRequest, Bundle mediationExtras) {
        this.mMediationBannerListener = listener;
        this.gameId = serverParameters.getString("gameId");
        String string = serverParameters.getString("zoneId");
        this.bannerPlacementId = string;
        if (!UnityAdapter.isValidIds(this.gameId, string)) {
            if (this.mMediationBannerListener == null) {
                return;
            }
            String strCreateAdapterError = UnityAdsAdapterUtils.createAdapterError(101, "Missing or Invalid server parameters.");
            String str = TAG;
            String strValueOf = String.valueOf(strCreateAdapterError);
            Log.e(str, strValueOf.length() != 0 ? "Failed to load ad: ".concat(strValueOf) : new String("Failed to load ad: "));
            this.mMediationBannerListener.onAdFailedToLoad(this, 101);
            return;
        }
        if (context == null || !(context instanceof Activity)) {
            String strCreateAdapterError2 = UnityAdsAdapterUtils.createAdapterError(105, "Unity Ads requires an Activity context to load ads.");
            String str2 = TAG;
            String strValueOf2 = String.valueOf(strCreateAdapterError2);
            Log.e(str2, strValueOf2.length() != 0 ? "Failed to load ad: ".concat(strValueOf2) : new String("Failed to load ad: "));
            MediationBannerListener mediationBannerListener = this.mMediationBannerListener;
            if (mediationBannerListener != null) {
                mediationBannerListener.onAdFailedToLoad(this, 105);
                return;
            }
            return;
        }
        if (adSize == null) {
            Log.e(TAG, UnityAdsAdapterUtils.createAdapterError(110, "Unity banner ad failed to load : banner size is invalid."));
            MediationBannerListener mediationBannerListener2 = this.mMediationBannerListener;
            if (mediationBannerListener2 != null) {
                mediationBannerListener2.onAdFailedToLoad(this, 110);
                return;
            }
            return;
        }
        final UnityBannerSize unityBannerSize = UnityAdsAdapterUtils.getUnityBannerSize(context, adSize);
        if (unityBannerSize == null) {
            String strValueOf3 = String.valueOf(adSize);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 58);
            sb.append("There is no matching UnityAds ad size for Google ad size: ");
            sb.append(strValueOf3);
            Log.w(TAG, UnityAdsAdapterUtils.createAdapterError(110, sb.toString()));
            MediationBannerListener mediationBannerListener3 = this.mMediationBannerListener;
            if (mediationBannerListener3 != null) {
                mediationBannerListener3.onAdFailedToLoad(this, 110);
                return;
            }
            return;
        }
        UnityInitializer.getInstance().initializeUnityAds(context, this.gameId, new IUnityAdsInitializationListener() { // from class: com.google.ads.mediation.unity.UnityBannerAd.2
            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationComplete() {
                String str3 = UnityMediationAdapter.TAG;
                String str4 = UnityBannerAd.this.bannerPlacementId;
                String str5 = UnityBannerAd.this.gameId;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 90 + String.valueOf(str5).length());
                sb2.append("Unity Ads successfully initialized, can now load banner ad for placement ID '");
                sb2.append(str4);
                sb2.append("' in game '");
                sb2.append(str5);
                sb2.append("'.");
                Log.d(str3, sb2.toString());
                if (UnityBannerAd.this.mBannerView == null) {
                    UnityBannerAd.this.mBannerView = new BannerView((Activity) context, UnityBannerAd.this.bannerPlacementId, unityBannerSize);
                }
                UnityBannerAd.this.mBannerView.setListener(UnityBannerAd.this.mUnityBannerListener);
                UnityBannerAd.this.mBannerView.load();
            }

            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String errorMessage) {
                String strValueOf4 = String.valueOf(unityAdsInitializationError);
                String str3 = UnityBannerAd.this.bannerPlacementId;
                String str4 = UnityBannerAd.this.gameId;
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf4).length() + 90 + String.valueOf(errorMessage).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
                sb2.append("Unity Ads initialization failed: [");
                sb2.append(strValueOf4);
                sb2.append("] ");
                sb2.append(errorMessage);
                sb2.append(", cannot load banner ad for placement ID '");
                sb2.append(str3);
                sb2.append("' in game '");
                sb2.append(str4);
                sb2.append("'");
                AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(unityAdsInitializationError, sb2.toString());
                Log.e(UnityMediationAdapter.TAG, adErrorCreateSDKError.toString());
                if (UnityBannerAd.this.mMediationBannerListener != null) {
                    UnityBannerAd.this.mMediationBannerListener.onAdFailedToLoad(UnityBannerAd.this, adErrorCreateSDKError);
                }
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mBannerView;
    }
}
