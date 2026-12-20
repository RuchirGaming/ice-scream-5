package com.google.ads.mediation.unity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class UnityRewardedAd implements MediationRewardedAd {
    private static final HashMap<String, WeakReference<UnityRewardedAd>> mPlacementsInUse = new HashMap<>();
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mMediationAdLoadCallback;
    private MediationRewardedAdCallback mMediationRewardedAdCallback;
    private String mPlacementId;
    private final IUnityAdsLoadListener mUnityLoadListener = new IUnityAdsLoadListener() { // from class: com.google.ads.mediation.unity.UnityRewardedAd.1
        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public void onUnityAdsAdLoaded(String placementId) {
            String str = UnityMediationAdapter.TAG;
            StringBuilder sb = new StringBuilder(String.valueOf(placementId).length() + 61);
            sb.append("Unity Ads rewarded ad successfully loaded for placement ID '");
            sb.append(placementId);
            sb.append("'");
            Log.d(str, sb.toString());
            UnityRewardedAd.this.mPlacementId = placementId;
            if (UnityRewardedAd.this.mMediationAdLoadCallback == null) {
                return;
            }
            UnityRewardedAd unityRewardedAd = UnityRewardedAd.this;
            unityRewardedAd.mMediationRewardedAdCallback = (MediationRewardedAdCallback) unityRewardedAd.mMediationAdLoadCallback.onSuccess(UnityRewardedAd.this);
        }

        @Override // com.unity3d.ads.IUnityAdsLoadListener
        public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
            UnityRewardedAd.this.mPlacementId = placementId;
            UnityRewardedAd.mPlacementsInUse.remove(UnityRewardedAd.this.mPlacementId);
            AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(error, message);
            Log.w(UnityMediationAdapter.TAG, adErrorCreateSDKError.toString());
            if (UnityRewardedAd.this.mMediationAdLoadCallback != null) {
                UnityRewardedAd.this.mMediationAdLoadCallback.onFailure(adErrorCreateSDKError);
            }
        }
    };
    private final IUnityAdsShowListener mUnityShowListener = new IUnityAdsShowListener() { // from class: com.google.ads.mediation.unity.UnityRewardedAd.3
        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowStart(String placementId) {
            if (UnityRewardedAd.this.mMediationRewardedAdCallback != null) {
                UnityRewardedAd.this.mMediationRewardedAdCallback.reportAdImpression();
                UnityRewardedAd.this.mMediationRewardedAdCallback.onVideoStart();
            }
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowClick(String placementId) {
            if (UnityRewardedAd.this.mMediationRewardedAdCallback != null) {
                UnityRewardedAd.this.mMediationRewardedAdCallback.reportAdClicked();
            }
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
            if (UnityRewardedAd.this.mMediationRewardedAdCallback == null) {
                return;
            }
            if (state == UnityAds.UnityAdsShowCompletionState.COMPLETED) {
                UnityRewardedAd.this.mMediationRewardedAdCallback.onVideoComplete();
                UnityRewardedAd.this.mMediationRewardedAdCallback.onUserEarnedReward(new UnityReward());
            }
            UnityRewardedAd.this.mMediationRewardedAdCallback.onAdClosed();
        }

        @Override // com.unity3d.ads.IUnityAdsShowListener
        public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
            AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(error, message);
            if (UnityRewardedAd.this.mMediationRewardedAdCallback != null) {
                UnityRewardedAd.this.mMediationRewardedAdCallback.onAdFailedToShow(adErrorCreateSDKError);
            }
        }
    };

    public void load(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback) {
        WeakReference<UnityRewardedAd> weakReference;
        this.mMediationAdLoadCallback = callback;
        Context context = mediationRewardedAdConfiguration.getContext();
        if (context == null || !(context instanceof Activity)) {
            String strCreateAdapterError = UnityAdsAdapterUtils.createAdapterError(105, "Unity Ads requires an Activity context to load ads.");
            String str = UnityMediationAdapter.TAG;
            String strValueOf = String.valueOf(strCreateAdapterError);
            Log.e(str, strValueOf.length() != 0 ? "Failed to load ad: ".concat(strValueOf) : new String("Failed to load ad: "));
            MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback = this.mMediationAdLoadCallback;
            if (mediationAdLoadCallback != null) {
                mediationAdLoadCallback.onFailure(strCreateAdapterError);
                return;
            }
            return;
        }
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        final String string = serverParameters.getString("gameId");
        final String string2 = serverParameters.getString("zoneId");
        if (!UnityAdapter.isValidIds(string, string2)) {
            String strCreateAdapterError2 = UnityAdsAdapterUtils.createAdapterError(101, "Missing or Invalid server parameters.");
            String str2 = UnityMediationAdapter.TAG;
            String strValueOf2 = String.valueOf(strCreateAdapterError2);
            Log.e(str2, strValueOf2.length() != 0 ? "Failed to load ad: ".concat(strValueOf2) : new String("Failed to load ad: "));
            MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback2 = this.mMediationAdLoadCallback;
            if (mediationAdLoadCallback2 != null) {
                mediationAdLoadCallback2.onFailure(strCreateAdapterError2);
                return;
            }
            return;
        }
        UnityInitializer.getInstance().initializeUnityAds(context, string, new IUnityAdsInitializationListener() { // from class: com.google.ads.mediation.unity.UnityRewardedAd.2
            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationComplete() {
                String str3 = UnityMediationAdapter.TAG;
                String str4 = string2;
                String str5 = string;
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 92 + String.valueOf(str5).length());
                sb.append("Unity Ads successfully initialized, can now load rewarded ad for placement ID '");
                sb.append(str4);
                sb.append("' in game '");
                sb.append(str5);
                sb.append("'.");
                Log.d(str3, sb.toString());
            }

            @Override // com.unity3d.ads.IUnityAdsInitializationListener
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String errorMessage) {
                AdError adErrorCreateSDKError = UnityAdsAdapterUtils.createSDKError(unityAdsInitializationError, errorMessage);
                Log.w(UnityMediationAdapter.TAG, adErrorCreateSDKError.toString());
                UnityRewardedAd.this.mMediationAdLoadCallback.onFailure(adErrorCreateSDKError);
            }
        });
        if (mPlacementsInUse.containsKey(string2) && mPlacementsInUse.get(string2).get() != null && (weakReference = mPlacementsInUse.get(string2)) != null && weakReference.get() != null) {
            if (this.mMediationAdLoadCallback != null) {
                String strValueOf3 = String.valueOf(this.mPlacementId);
                this.mMediationAdLoadCallback.onFailure(UnityAdsAdapterUtils.createAdapterError(108, strValueOf3.length() != 0 ? "Unity Ads has already loaded placement ".concat(strValueOf3) : new String("Unity Ads has already loaded placement ")));
                return;
            }
            return;
        }
        mPlacementsInUse.put(string2, new WeakReference<>(this));
        UnityAds.load(string2, this.mUnityLoadListener);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        mPlacementsInUse.remove(this.mPlacementId);
        if (!(context instanceof Activity)) {
            String strCreateAdapterError = UnityAdsAdapterUtils.createAdapterError(105, "Unity Ads requires an Activity context to show ads.");
            String str = UnityMediationAdapter.TAG;
            String strValueOf = String.valueOf(strCreateAdapterError);
            Log.e(str, strValueOf.length() != 0 ? "Failed to load ad: ".concat(strValueOf) : new String("Failed to load ad: "));
            MediationRewardedAdCallback mediationRewardedAdCallback = this.mMediationRewardedAdCallback;
            if (mediationRewardedAdCallback != null) {
                mediationRewardedAdCallback.onAdFailedToShow(strCreateAdapterError);
                return;
            }
            return;
        }
        Activity activity = (Activity) context;
        if (this.mPlacementId == null) {
            Log.w(UnityMediationAdapter.TAG, "Unity Ads received call to show before successfully loading an ad");
        }
        UnityAds.show(activity, this.mPlacementId, this.mUnityShowListener);
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mMediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onAdOpened();
        }
    }
}
