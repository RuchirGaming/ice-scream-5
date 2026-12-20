package com.google.ads.mediation.vungle;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.VersionInfo;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.vungle.mediation.VungleExtrasBuilder;
import com.vungle.mediation.VungleManager;
import com.vungle.warren.AdConfig;
import com.vungle.warren.LoadAdCallback;
import com.vungle.warren.PlayAdCallback;
import com.vungle.warren.Vungle;
import com.vungle.warren.error.VungleException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class VungleMediationAdapter extends Adapter implements MediationRewardedAd, LoadAdCallback, PlayAdCallback {
    private static final String KEY_APP_ID = "appid";
    private static final String TAG = VungleMediationAdapter.class.getSimpleName();
    private static final HashMap<String, WeakReference<VungleMediationAdapter>> mPlacementsInUse = new HashMap<>();
    private AdConfig mAdConfig;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mMediationAdLoadCallback;
    private MediationRewardedAdCallback mMediationRewardedAdCallback;
    private String mPlacement;
    private String mUserID;

    @Override // com.vungle.warren.PlayAdCallback
    @Deprecated
    public void onAdEnd(String str, boolean z, boolean z2) {
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdLeftApplication(String str) {
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = "6.9.1.1".split("\\.");
        if (strArrSplit.length >= 4) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]));
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", "6.9.1.1"));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        String[] strArrSplit = "6.9.1".split("\\.");
        if (strArrSplit.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", "6.9.1"));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, final InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        if (Vungle.isInitialized()) {
            initializationCompleteCallback.onInitializationSucceeded();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString(KEY_APP_ID);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            initializationCompleteCallback.onInitializationFailed("Initialization failed: Missing or Invalid App ID.");
            return;
        }
        String str = (String) hashSet.iterator().next();
        if (size > 1) {
            Log.w(TAG, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the Vungle SDK.", KEY_APP_ID, hashSet.toString(), str));
        }
        VungleInitializer.getInstance().initialize(str, context.getApplicationContext(), new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.1
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                initializationCompleteCallback.onInitializationSucceeded();
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeError(String str2) {
                initializationCompleteCallback.onInitializationFailed("Initialization Failed: " + str2);
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.mMediationAdLoadCallback = mediationAdLoadCallback;
        Bundle mediationExtras = mediationRewardedAdConfiguration.getMediationExtras();
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        if (mediationExtras != null) {
            this.mUserID = mediationExtras.getString("userId");
        }
        String strFindPlacement = VungleManager.getInstance().findPlacement(mediationExtras, serverParameters);
        this.mPlacement = strFindPlacement;
        if (TextUtils.isEmpty(strFindPlacement)) {
            Log.w(TAG, "Failed to load ad from Vungle: Missing or invalid Placement ID.");
            mediationAdLoadCallback.onFailure("Failed to load ad from Vungle: Missing or invalid Placement ID.");
            return;
        }
        if (mPlacementsInUse.containsKey(this.mPlacement) && mPlacementsInUse.get(this.mPlacement).get() != null) {
            Log.w(TAG, "Only a maximum of one ad can be loaded per placement.");
            mediationAdLoadCallback.onFailure("Only a maximum of one ad can be loaded per placement.");
            return;
        }
        String string = serverParameters.getString(KEY_APP_ID);
        if (TextUtils.isEmpty(string)) {
            Log.w(TAG, "Failed to load ad from Vungle: Missing or Invalid App ID.");
            mediationAdLoadCallback.onFailure("Failed to load ad from Vungle: Missing or Invalid App ID.");
        } else {
            this.mAdConfig = VungleExtrasBuilder.adConfigWithNetworkExtras(mediationExtras, false);
            VungleInitializer.getInstance().initialize(string, mediationRewardedAdConfiguration.getContext(), new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.2
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    Vungle.setIncentivizedFields(VungleMediationAdapter.this.mUserID, null, null, null, null);
                    VungleMediationAdapter.mPlacementsInUse.put(VungleMediationAdapter.this.mPlacement, new WeakReference(VungleMediationAdapter.this));
                    if (!Vungle.canPlayAd(VungleMediationAdapter.this.mPlacement)) {
                        Vungle.loadAd(VungleMediationAdapter.this.mPlacement, VungleMediationAdapter.this);
                    } else {
                        VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                        vungleMediationAdapter.mMediationRewardedAdCallback = (MediationRewardedAdCallback) vungleMediationAdapter.mMediationAdLoadCallback.onSuccess(VungleMediationAdapter.this);
                    }
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeError(String str) {
                    Log.w(VungleMediationAdapter.TAG, str);
                    VungleMediationAdapter.this.mMediationAdLoadCallback.onFailure(str);
                    VungleMediationAdapter.mPlacementsInUse.remove(VungleMediationAdapter.this.mPlacement);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        if (Vungle.canPlayAd(this.mPlacement)) {
            Vungle.playAd(this.mPlacement, this.mAdConfig, this);
            return;
        }
        MediationRewardedAdCallback mediationRewardedAdCallback = this.mMediationRewardedAdCallback;
        if (mediationRewardedAdCallback != null) {
            mediationRewardedAdCallback.onAdFailedToShow("Not ready.");
        }
        mPlacementsInUse.remove(this.mPlacement);
    }

    @Override // com.vungle.warren.LoadAdCallback
    public void onAdLoad(String str) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationAdLoadCallback != null) {
                    VungleMediationAdapter vungleMediationAdapter = VungleMediationAdapter.this;
                    vungleMediationAdapter.mMediationRewardedAdCallback = (MediationRewardedAdCallback) vungleMediationAdapter.mMediationAdLoadCallback.onSuccess(VungleMediationAdapter.this);
                }
                VungleMediationAdapter.mPlacementsInUse.put(VungleMediationAdapter.this.mPlacement, new WeakReference(VungleMediationAdapter.this));
            }
        });
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdStart(String str) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.onAdOpened();
                }
            }
        });
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdEnd(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.onAdClosed();
                }
                VungleMediationAdapter.mPlacementsInUse.remove(str);
            }
        });
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdClick(String str) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.reportAdClicked();
                }
            }
        });
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdRewarded(String str) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.onVideoComplete();
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.onUserEarnedReward(VungleMediationAdapter.this.new VungleReward("vungle", 1));
                }
            }
        });
    }

    @Override // com.vungle.warren.LoadAdCallback
    public void onError(final String str, final VungleException vungleException) {
        this.mHandler.post(new Runnable() { // from class: com.google.ads.mediation.vungle.VungleMediationAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                if (VungleMediationAdapter.this.mMediationAdLoadCallback != null) {
                    Log.w(VungleMediationAdapter.TAG, "Failed to load ad from Vungle.", vungleException);
                    VungleMediationAdapter.this.mMediationAdLoadCallback.onFailure(vungleException.getLocalizedMessage());
                }
                if (VungleMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    VungleMediationAdapter.this.mMediationRewardedAdCallback.onAdFailedToShow(vungleException.getLocalizedMessage());
                }
                VungleMediationAdapter.mPlacementsInUse.remove(str);
            }
        });
    }

    @Override // com.vungle.warren.PlayAdCallback
    public void onAdViewed(String str) {
        this.mMediationRewardedAdCallback.onVideoStart();
        this.mMediationRewardedAdCallback.reportAdImpression();
    }

    private class VungleReward implements RewardItem {
        private final int mAmount;
        private final String mType;

        VungleReward(String str, int i) {
            this.mType = str;
            this.mAmount = i;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public int getAmount() {
            return this.mAmount;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public String getType() {
            return this.mType;
        }
    }
}
