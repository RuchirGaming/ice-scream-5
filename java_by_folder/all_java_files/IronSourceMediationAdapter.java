package com.google.ads.mediation.ironsource;

import android.content.Context;
import android.os.Bundle;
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
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.sdk.constants.Constants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class IronSourceMediationAdapter extends Adapter implements MediationRewardedAd, IronSourceAdapterListener {
    public static final int ERROR_AD_ALREADY_LOADED = 103;
    public static final int ERROR_AD_SHOW_UNAUTHORIZED = 104;
    public static final int ERROR_INVALID_SERVER_PARAMETERS = 101;
    public static final int ERROR_REQUIRES_ACTIVITY_CONTEXT = 102;
    private String mInstanceID;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mMediationAdLoadCallback;
    private MediationRewardedAdCallback mMediationRewardedAdCallback;

    /* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        String sDKVersion = IronSourceUtils.getSDKVersion();
        String[] strArrSplit = sDKVersion.split("\\.");
        if (strArrSplit.length >= 3) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            int i3 = Integer.parseInt(strArrSplit[2]);
            if (strArrSplit.length >= 4) {
                i3 = (i3 * 100) + Integer.parseInt(strArrSplit[3]);
            }
            return new VersionInfo(i, i2, i3);
        }
        Log.w(IronSourceAdapterUtils.TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", sDKVersion));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = "7.1.5.1.0".split("\\.");
        if (strArrSplit.length >= 4) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            int i3 = (Integer.parseInt(strArrSplit[2]) * 100) + Integer.parseInt(strArrSplit[3]);
            if (strArrSplit.length >= 5) {
                i3 = (i3 * 100) + Integer.parseInt(strArrSplit[4]);
            }
            return new VersionInfo(i, i2, i3);
        }
        Log.w(IronSourceAdapterUtils.TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", "7.1.5.1.0"));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, final InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString("appKey");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            initializationCompleteCallback.onInitializationFailed(IronSourceAdapterUtils.createAdapterError(101, "Missing or invalid app key."));
            return;
        }
        String str = (String) hashSet.iterator().next();
        if (size > 1) {
            Log.w(IronSourceAdapterUtils.TAG, String.format("Multiple '%s' entries found: %s. Using '%s' to initialize the IronSource SDK.", "appKey", hashSet.toString(), str));
        }
        IronSourceManager.getInstance().initIronSourceSDK(context, str, new IronSourceManager.InitializationCallback(this) { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.1
            @Override // com.google.ads.mediation.ironsource.IronSourceManager.InitializationCallback
            public void onInitializeSuccess() {
                initializationCompleteCallback.onInitializationSucceeded();
            }

            @Override // com.google.ads.mediation.ironsource.IronSourceManager.InitializationCallback
            public void onInitializeError(int i, String str2) {
                initializationCompleteCallback.onInitializationFailed(IronSourceAdapterUtils.createAdapterError(i, str2));
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        if (serverParameters == null) {
            String strCreateAdapterError = IronSourceAdapterUtils.createAdapterError(101, "Missing server parameters.");
            Log.e(IronSourceAdapterUtils.TAG, strCreateAdapterError);
            mediationAdLoadCallback.onFailure(strCreateAdapterError);
        } else {
            Context context = mediationRewardedAdConfiguration.getContext();
            String string = serverParameters.getString("appKey");
            this.mInstanceID = serverParameters.getString(Constants.CONVERT_INSTANCE_ID, "0");
            IronSourceManager.getInstance().initIronSourceSDK(context, string, new IronSourceManager.InitializationCallback() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.2
                @Override // com.google.ads.mediation.ironsource.IronSourceManager.InitializationCallback
                public void onInitializeSuccess() {
                    IronSourceMediationAdapter.this.mMediationAdLoadCallback = mediationAdLoadCallback;
                    Log.d(IronSourceAdapterUtils.TAG, String.format("Loading IronSource rewarded ad with instance ID: %s", IronSourceMediationAdapter.this.mInstanceID));
                    IronSourceManager.getInstance().loadRewardedVideo(IronSourceMediationAdapter.this.mInstanceID, IronSourceMediationAdapter.this);
                }

                @Override // com.google.ads.mediation.ironsource.IronSourceManager.InitializationCallback
                public void onInitializeError(int i, String str) {
                    String strCreateAdapterError2 = IronSourceAdapterUtils.createAdapterError(i, str);
                    Log.e(IronSourceAdapterUtils.TAG, strCreateAdapterError2);
                    mediationAdLoadCallback.onFailure(strCreateAdapterError2);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedInterstitialAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        Log.d(IronSourceAdapterUtils.TAG, "IronSource adapter was asked to load a rewarded interstitial ad. Using the rewarded ad request flow to load the ad to attempt to load a rewarded interstitial ad from IronSource.");
        loadRewardedAd(mediationRewardedAdConfiguration, mediationAdLoadCallback);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        Log.d(IronSourceAdapterUtils.TAG, String.format("Showing IronSource rewarded ad for instance ID: %s", this.mInstanceID));
        IronSourceManager.getInstance().showRewardedVideo(this.mInstanceID, this);
    }

    public void onRewardedVideoAdLoadSuccess(String str) {
        Log.d(IronSourceAdapterUtils.TAG, String.format("IronSource rewarded ad loaded for instance ID: %s", str));
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationAdLoadCallback != null) {
                    IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
                    ironSourceMediationAdapter.mMediationRewardedAdCallback = (MediationRewardedAdCallback) ironSourceMediationAdapter.mMediationAdLoadCallback.onSuccess(IronSourceMediationAdapter.this);
                }
            }
        });
    }

    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        final String strCreateSDKError = IronSourceAdapterUtils.createSDKError(ironSourceError);
        Log.w(IronSourceAdapterUtils.TAG, strCreateSDKError);
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationAdLoadCallback != null) {
                    IronSourceMediationAdapter.this.mMediationAdLoadCallback.onFailure(strCreateSDKError);
                }
            }
        });
    }

    public void onRewardedVideoAdOpened(String str) {
        Log.d(IronSourceAdapterUtils.TAG, String.format("IronSource rewarded ad opened for instance ID: %s", str));
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onAdOpened();
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onVideoStart();
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.reportAdImpression();
                }
            }
        });
    }

    public void onRewardedVideoAdClosed(String str) {
        Log.d(IronSourceAdapterUtils.TAG, String.format("IronSource rewarded ad closed for instance ID: %s", str));
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.6
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onAdClosed();
                }
            }
        });
    }

    public void onRewardedVideoAdRewarded(String str) {
        final IronSourceReward ironSourceReward = new IronSourceReward();
        Log.d(IronSourceAdapterUtils.TAG, String.format("IronSource rewarded ad received reward: %d %s, for instance ID: %s", Integer.valueOf(ironSourceReward.getAmount()), ironSourceReward.getType(), str));
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.7
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onVideoComplete();
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onUserEarnedReward(ironSourceReward);
                }
            }
        });
    }

    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        final String strCreateSDKError = IronSourceAdapterUtils.createSDKError(ironSourceError);
        Log.w(IronSourceAdapterUtils.TAG, strCreateSDKError);
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.8
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onAdFailedToShow(strCreateSDKError);
                }
            }
        });
    }

    public void onRewardedVideoAdClicked(String str) {
        Log.d(IronSourceAdapterUtils.TAG, String.format("IronSource rewarded ad clicked for instance ID: %s", str));
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.9
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.reportAdClicked();
                }
            }
        });
    }

    @Override // com.google.ads.mediation.ironsource.IronSourceAdapterListener
    public void onAdFailedToLoad(int i, String str) {
        final String strCreateAdapterError = IronSourceAdapterUtils.createAdapterError(i, str);
        Log.w(IronSourceAdapterUtils.TAG, strCreateAdapterError);
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.10
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationAdLoadCallback != null) {
                    IronSourceMediationAdapter.this.mMediationAdLoadCallback.onFailure(strCreateAdapterError);
                }
            }
        });
    }

    @Override // com.google.ads.mediation.ironsource.IronSourceAdapterListener
    public void onAdFailedToShow(int i, String str) {
        final String strCreateAdapterError = IronSourceAdapterUtils.createAdapterError(i, str);
        Log.e(IronSourceAdapterUtils.TAG, strCreateAdapterError);
        IronSourceAdapterUtils.sendEventOnUIThread(new Runnable() { // from class: com.google.ads.mediation.ironsource.IronSourceMediationAdapter.11
            @Override // java.lang.Runnable
            public void run() {
                if (IronSourceMediationAdapter.this.mMediationRewardedAdCallback != null) {
                    IronSourceMediationAdapter.this.mMediationRewardedAdCallback.onAdFailedToShow(strCreateAdapterError);
                }
            }
        });
    }

    static class IronSourceReward implements RewardItem {
        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public int getAmount() {
            return 1;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public String getType() {
            return "";
        }

        IronSourceReward() {
        }
    }
}
