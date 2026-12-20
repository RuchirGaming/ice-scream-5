package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class UnityAdapter extends UnityMediationAdapter implements MediationInterstitialAdapter, MediationBannerAdapter {
    private static final HashMap<String, WeakReference<UnityAdapter>> mPlacementsInUse = new HashMap<>();
    private UnityBannerAd bannerAd;
    private WeakReference<Activity> mActivityWeakReference;
    private MediationInterstitialListener mMediationInterstitialListener;
    private String mPlacementId;
    private final IUnityAdsLoadListener mUnityLoadListener = new IUnityAdsLoadListener() { // from class: com.google.ads.mediation.unity.UnityAdapter.1
        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public void onUnityAdsAdLoaded(String placementId) {
            String str = UnityMediationAdapter.TAG;
            StringBuilder sb = new StringBuilder(String.valueOf(placementId).length() + 66);
            sb.append("Unity Ads interstitial ad successfully loaded for placement ID '");
            sb.append(placementId);
            sb.append("'.");
            Log.d(str, sb.toString());
            UnityAdapter.this.mPlacementId = placementId;
            if (UnityAdapter.this.mMediationInterstitialListener != null) {
                UnityAdapter.this.mMediationInterstitialListener.onAdLoaded(UnityAdapter.this);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
            UnityAdapter.this.mPlacementId = placementId;
            UnityAdapter.mPlacementsInUse.remove(UnityAdapter.this.mPlacementId);
            AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(error, message);
            Log.w(UnityMediationAdapter.TAG, adErrorCreateSDKError.toString());
            if (UnityAdapter.this.mMediationInterstitialListener != null) {
                UnityAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(UnityAdapter.this, adErrorCreateSDKError);
            }
        }
    };
    private final IUnityAdsShowListener mUnityShowListener = new IUnityAdsShowListener() { // from class: com.google.ads.mediation.unity.UnityAdapter.3
        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowStart(String placementId) {
            String str = UnityMediationAdapter.TAG;
            String str2 = UnityAdapter.this.mPlacementId;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 50);
            sb.append("Unity interstitial ad for placement ID '");
            sb.append(str2);
            sb.append("' started.");
            Log.d(str, sb.toString());
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowClick(String placementId) {
            String str = UnityMediationAdapter.TAG;
            String str2 = UnityAdapter.this.mPlacementId;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 54);
            sb.append("Unity interstitial ad for placement ID '");
            sb.append(str2);
            sb.append("' was clicked.");
            Log.d(str, sb.toString());
            if (UnityAdapter.this.mMediationInterstitialListener == null) {
                return;
            }
            UnityAdapter.this.mMediationInterstitialListener.onAdClicked(UnityAdapter.this);
            UnityAdapter.this.mMediationInterstitialListener.onAdLeftApplication(UnityAdapter.this);
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
            String str = UnityMediationAdapter.TAG;
            String str2 = UnityAdapter.this.mPlacementId;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 59);
            sb.append("Unity interstitial ad for placement ID '");
            sb.append(str2);
            sb.append("' finished playing.");
            Log.v(str, sb.toString());
            if (UnityAdapter.this.mMediationInterstitialListener != null) {
                UnityAdapter.this.mMediationInterstitialListener.onAdClosed(UnityAdapter.this);
            }
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
            Log.w(UnityMediationAdapter.TAG, UnityAdsAdapterUtils.createSDKError(error, message).toString());
            if (UnityAdapter.this.mMediationInterstitialListener != null) {
                UnityAdapter.this.mMediationInterstitialListener.onAdClosed(UnityAdapter.this);
            }
        }
    };

    public static boolean isValidIds(String gameId, String placementId) {
        return (TextUtils.isEmpty(gameId) || TextUtils.isEmpty(placementId)) ? false : true;
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle serverParameters, MediationAdRequest mediationAdRequest, Bundle mediationExtras) {
        WeakReference<UnityAdapter> weakReference;
        this.mMediationInterstitialListener = mediationInterstitialListener;
        final String string = serverParameters.getString("gameId");
        String string2 = serverParameters.getString("zoneId");
        this.mPlacementId = string2;
        if (!isValidIds(string, string2)) {
            String strCreateAdapterError = UnityAdsAdapterUtils.createAdapterError(101, "Missing or Invalid server parameters.");
            String str = TAG;
            String strValueOf = String.valueOf(strCreateAdapterError);
            Log.e(str, strValueOf.length() != 0 ? "Failed to load ad: ".concat(strValueOf) : new String("Failed to load ad: "));
            MediationInterstitialListener mediationInterstitialListener2 = this.mMediationInterstitialListener;
            if (mediationInterstitialListener2 != null) {
                mediationInterstitialListener2.onAdFailedToLoad(this, 101);
                return;
            }
            return;
        }
        if (context == null || !(context instanceof Activity)) {
            String strCreateAdapterError2 = UnityAdsAdapterUtils.createAdapterError(105, "Unity Ads requires an Activity context to load ads.");
            String str2 = TAG;
            String strValueOf2 = String.valueOf(strCreateAdapterError2);
            Log.e(str2, strValueOf2.length() != 0 ? "Failed to load ad: ".concat(strValueOf2) : new String("Failed to load ad: "));
            MediationInterstitialListener mediationInterstitialListener3 = this.mMediationInterstitialListener;
            if (mediationInterstitialListener3 != null) {
                mediationInterstitialListener3.onAdFailedToLoad(this, 105);
                return;
            }
            return;
        }
        this.mActivityWeakReference = new WeakReference<>((Activity) context);
        UnityInitializer.getInstance().initializeUnityAds(context, string, new IUnityAdsInitializationListener() { // from class: com.google.ads.mediation.unity.UnityAdapter.2
            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationComplete() {
                String str3 = UnityMediationAdapter.TAG;
                String str4 = UnityAdapter.this.mPlacementId;
                String str5 = string;
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 96 + String.valueOf(str5).length());
                sb.append("Unity Ads successfully initialized, can now load interstitial ad for placement ID '");
                sb.append(str4);
                sb.append("' in game '");
                sb.append(str5);
                sb.append("'.");
                Log.d(str3, sb.toString());
            }

            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String errorMessage) {
                String strValueOf3 = String.valueOf(unityAdsInitializationError);
                String str3 = UnityAdapter.this.mPlacementId;
                String str4 = string;
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 96 + String.valueOf(errorMessage).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
                sb.append("Unity Ads initialization failed: [");
                sb.append(strValueOf3);
                sb.append("] ");
                sb.append(errorMessage);
                sb.append(", cannot load interstitial ad for placement ID '");
                sb.append(str3);
                sb.append("' in game '");
                sb.append(str4);
                sb.append("'");
                AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(unityAdsInitializationError, sb.toString());
                Log.e(UnityMediationAdapter.TAG, adErrorCreateSDKError.toString());
                if (UnityAdapter.this.mMediationInterstitialListener != null) {
                    UnityAdapter.this.mMediationInterstitialListener.onAdFailedToLoad(UnityAdapter.this, adErrorCreateSDKError);
                }
            }
        });
        if (mPlacementsInUse.containsKey(this.mPlacementId) && (weakReference = mPlacementsInUse.get(this.mPlacementId)) != null && weakReference.get() != null) {
            MediationInterstitialListener mediationInterstitialListener4 = this.mMediationInterstitialListener;
            if (mediationInterstitialListener4 != null) {
                mediationInterstitialListener4.onAdFailedToLoad(this, 108);
                return;
            }
            return;
        }
        mPlacementsInUse.put(this.mPlacementId, new WeakReference<>(this));
        UnityAds.load(this.mPlacementId, this.mUnityLoadListener);
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        this.mMediationInterstitialListener.onAdOpened(this);
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        Activity activity = weakReference == null ? null : weakReference.get();
        if (activity == null) {
            String str = TAG;
            String str2 = this.mPlacementId;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 92);
            sb.append("Failed to show interstitial ad for placement ID '");
            sb.append(str2);
            sb.append("' from Unity Ads: Activity context is null.");
            Log.w(str, sb.toString());
            this.mMediationInterstitialListener.onAdClosed(this);
            return;
        }
        String str3 = this.mPlacementId;
        if (str3 == null) {
            Log.w(TAG, "Unity Ads received call to show before successfully loading an ad");
        } else {
            mPlacementsInUse.remove(str3);
        }
        UnityAds.show(activity, this.mPlacementId, this.mUnityShowListener);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, MediationBannerListener listener, Bundle serverParameters, AdSize adSize, MediationAdRequest adRequest, Bundle mediationExtras) {
        UnityBannerAd unityBannerAd = new UnityBannerAd();
        this.bannerAd = unityBannerAd;
        unityBannerAd.requestBannerAd(context, listener, serverParameters, adSize, adRequest, mediationExtras);
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        this.mMediationInterstitialListener = null;
        UnityBannerAd unityBannerAd = this.bannerAd;
        if (unityBannerAd == null) {
            return;
        }
        unityBannerAd.onDestroy();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
        UnityBannerAd unityBannerAd = this.bannerAd;
        if (unityBannerAd == null) {
            return;
        }
        unityBannerAd.onPause();
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
        UnityBannerAd unityBannerAd = this.bannerAd;
        if (unityBannerAd == null) {
            return;
        }
        unityBannerAd.onResume();
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        UnityBannerAd unityBannerAd = this.bannerAd;
        if (unityBannerAd == null) {
            return null;
        }
        return unityBannerAd.getBannerView();
    }
}
