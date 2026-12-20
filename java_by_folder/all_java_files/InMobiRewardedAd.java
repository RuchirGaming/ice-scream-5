package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class InMobiRewardedAd implements MediationRewardedAd {
    private InMobiInterstitial mInMobiRewardedAd;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mMediationAdLoadCallback;
    private MediationRewardedAdCallback mRewardedAdCallback;
    private MediationRewardedAdConfiguration mRewardedAdConfiguration;

    public InMobiRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        this.mRewardedAdConfiguration = mediationRewardedAdConfiguration;
        this.mMediationAdLoadCallback = mediationAdLoadCallback;
    }

    public void load() {
        final Context context = this.mRewardedAdConfiguration.getContext();
        Bundle serverParameters = this.mRewardedAdConfiguration.getServerParameters();
        String string = serverParameters.getString("accountid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(100, "com.google.ads.mediation.inmobi", "Missing or Invalid Account ID.");
            Log.w(InMobiMediationAdapter.TAG, adError.getMessage());
            this.mMediationAdLoadCallback.onFailure(adError);
        } else {
            final long placementId = InMobiAdapterUtils.getPlacementId(serverParameters);
            InMobiInitializer.getInstance().init(context, string, new InMobiInitializer.Listener() { // from class: com.google.ads.mediation.inmobi.InMobiRewardedAd.1
                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeSuccess() {
                    InMobiRewardedAd inMobiRewardedAd = InMobiRewardedAd.this;
                    inMobiRewardedAd.createAndLoadRewardAd(context, placementId, inMobiRewardedAd.mMediationAdLoadCallback);
                }

                @Override // com.google.ads.mediation.inmobi.InMobiInitializer.Listener
                public void onInitializeError(AdError adError2) {
                    Log.w(InMobiMediationAdapter.TAG, adError2.getMessage());
                    if (InMobiRewardedAd.this.mMediationAdLoadCallback != null) {
                        InMobiRewardedAd.this.mMediationAdLoadCallback.onFailure(adError2);
                    }
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        if (!this.mInMobiRewardedAd.isReady()) {
            AdError adError = new AdError(105, "com.google.ads.mediation.inmobi", "InMobi Rewarded ad is not yet ready to be shown.");
            Log.w(InMobiMediationAdapter.TAG, adError.getMessage());
            MediationRewardedAdCallback mediationRewardedAdCallback = this.mRewardedAdCallback;
            if (mediationRewardedAdCallback != null) {
                mediationRewardedAdCallback.onAdFailedToShow(adError);
                return;
            }
            return;
        }
        this.mInMobiRewardedAd.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createAndLoadRewardAd(Context context, long j, final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        if (j <= 0) {
            AdError adError = new AdError(100, "com.google.ads.mediation.inmobi", "Missing or Invalid Placement ID.");
            Log.w(InMobiMediationAdapter.TAG, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
            return;
        }
        try {
            this.mInMobiRewardedAd = new InMobiInterstitial(context, j, new InterstitialAdEventListener() { // from class: com.google.ads.mediation.inmobi.InMobiRewardedAd.2
                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener, com.inmobi.media.bg
                public void onRequestPayloadCreated(byte[] bArr) {
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener, com.inmobi.media.bg
                public void onRequestPayloadCreationFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
                }

                @Override // com.inmobi.media.bg
                public /* bridge */ /* synthetic */ void onAdClicked(InMobiInterstitial inMobiInterstitial, Map map) {
                    onAdClicked2(inMobiInterstitial, (Map<Object, Object>) map);
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onRewardsUnlocked(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                    String str;
                    int i;
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad user earned a reward.");
                    String string = "";
                    if (map != null) {
                        Iterator<Object> it = map.keySet().iterator();
                        String string2 = "";
                        while (it.hasNext()) {
                            string = it.next().toString();
                            string2 = map.get(string).toString();
                            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                                break;
                            }
                        }
                        str = string;
                        string = string2;
                    } else {
                        str = "";
                    }
                    if (TextUtils.isEmpty(string)) {
                        i = 0;
                    } else {
                        try {
                            i = Integer.parseInt(string);
                        } catch (NumberFormatException unused) {
                            String str2 = InMobiMediationAdapter.TAG;
                            StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 72);
                            sb.append("Expected an integer reward value. Got ");
                            sb.append(string);
                            sb.append(" instead. Using reward value of 1.");
                            Log.w(str2, sb.toString());
                            i = 1;
                        }
                    }
                    if (InMobiRewardedAd.this.mRewardedAdCallback != null) {
                        InMobiRewardedAd.this.mRewardedAdCallback.onVideoComplete();
                        InMobiRewardedAd.this.mRewardedAdCallback.onUserEarnedReward(new InMobiReward(str, i));
                    }
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
                    AdError adError2 = new AdError(106, "com.google.ads.mediation.inmobi", "InMobi ad failed to show.");
                    Log.w(InMobiMediationAdapter.TAG, adError2.getMessage());
                    if (InMobiRewardedAd.this.mRewardedAdCallback != null) {
                        InMobiRewardedAd.this.mRewardedAdCallback.onAdFailedToShow(adError2);
                    }
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad will be shown.");
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onAdDisplayed(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad has been shown.");
                    if (InMobiRewardedAd.this.mRewardedAdCallback != null) {
                        InMobiRewardedAd.this.mRewardedAdCallback.onAdOpened();
                        InMobiRewardedAd.this.mRewardedAdCallback.onVideoStart();
                        InMobiRewardedAd.this.mRewardedAdCallback.reportAdImpression();
                    }
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad has been dismissed.");
                    if (InMobiRewardedAd.this.mRewardedAdCallback != null) {
                        InMobiRewardedAd.this.mRewardedAdCallback.onAdClosed();
                    }
                }

                /* JADX INFO: renamed from: onAdClicked, reason: avoid collision after fix types in other method */
                public void onAdClicked2(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad has been clicked.");
                    if (InMobiRewardedAd.this.mRewardedAdCallback != null) {
                        InMobiRewardedAd.this.mRewardedAdCallback.reportAdClicked();
                    }
                }

                @Override // com.inmobi.media.bg
                public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewaded ad has been loaded.");
                    MediationAdLoadCallback mediationAdLoadCallback2 = mediationAdLoadCallback;
                    if (mediationAdLoadCallback2 != null) {
                        InMobiRewardedAd inMobiRewardedAd = InMobiRewardedAd.this;
                        inMobiRewardedAd.mRewardedAdCallback = (MediationRewardedAdCallback) mediationAdLoadCallback2.onSuccess(inMobiRewardedAd);
                    }
                }

                @Override // com.inmobi.media.bg
                public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
                    AdError adError2 = new AdError(InMobiAdapterUtils.getMediationErrorCode(inMobiAdRequestStatus), InMobiMediationAdapter.INMOBI_SDK_ERROR_DOMAIN, inMobiAdRequestStatus.getMessage());
                    Log.w(InMobiMediationAdapter.TAG, adError2.getMessage());
                    MediationAdLoadCallback mediationAdLoadCallback2 = mediationAdLoadCallback;
                    if (mediationAdLoadCallback2 != null) {
                        mediationAdLoadCallback2.onFailure(adError2);
                    }
                }

                @Override // com.inmobi.media.bg
                public void onAdFetchSuccessful(InMobiInterstitial inMobiInterstitial, AdMetaInfo adMetaInfo) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad fetched from server, but ad contents still need to be loaded.");
                }

                @Override // com.inmobi.ads.listeners.InterstitialAdEventListener
                public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
                    Log.d(InMobiMediationAdapter.TAG, "InMobi rewarded ad left application.");
                }
            });
            Bundle mediationExtras = this.mRewardedAdConfiguration.getMediationExtras();
            this.mInMobiRewardedAd.setExtras(InMobiAdapterUtils.createInMobiParameterMap(this.mRewardedAdConfiguration));
            InMobiAdapterUtils.setGlobalTargeting(this.mRewardedAdConfiguration, mediationExtras);
            this.mInMobiRewardedAd.load();
        } catch (SdkNotInitializedException e) {
            AdError adError2 = new AdError(104, "com.google.ads.mediation.inmobi", e.getLocalizedMessage());
            Log.w(InMobiMediationAdapter.TAG, adError2.getMessage());
            mediationAdLoadCallback.onFailure(adError2);
        }
    }
}
