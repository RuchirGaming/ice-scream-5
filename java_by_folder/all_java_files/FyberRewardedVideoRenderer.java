package com.google.ads.mediation.fyber;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdSpotManager;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveMediationName;
import com.fyber.inneractive.sdk.external.VideoContentListenerAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class FyberRewardedVideoRenderer implements MediationRewardedAd {
    private MediationRewardedAdConfiguration mAdConfiguration;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mAdLoadCallback;
    private MediationRewardedAdCallback mRewardedAdCallback;
    private InneractiveAdSpot mRewardedSpot;
    private InneractiveFullscreenUnitController mUnitController;

    FyberRewardedVideoRenderer(MediationRewardedAdConfiguration adConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> adLoadCallback) {
        this.mAdConfiguration = adConfiguration;
        this.mAdLoadCallback = adLoadCallback;
    }

    void render() {
        String string = this.mAdConfiguration.getServerParameters().getString(InneractiveFullscreenAdActivity.EXTRA_KEY_SPOT_ID);
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Spot ID is null or empty.", "com.google.ads.mediation.fyber");
            Log.w(FyberMediationAdapter.TAG, adError.getMessage());
            this.mAdLoadCallback.onFailure(adError);
            return;
        }
        InneractiveAdSpot inneractiveAdSpotCreateSpot = InneractiveAdSpotManager.get().createSpot();
        this.mRewardedSpot = inneractiveAdSpotCreateSpot;
        inneractiveAdSpotCreateSpot.setMediationName(InneractiveMediationName.ADMOB);
        InneractiveFullscreenUnitController inneractiveFullscreenUnitController = new InneractiveFullscreenUnitController();
        this.mUnitController = inneractiveFullscreenUnitController;
        this.mRewardedSpot.addUnitController(inneractiveFullscreenUnitController);
        this.mRewardedSpot.setRequestListener(createRequestListener());
        InneractiveAdRequest inneractiveAdRequest = new InneractiveAdRequest(string);
        inneractiveAdRequest.setUserParams(FyberAdapterUtils.generateUserConfig(this.mAdConfiguration.getMediationExtras()));
        this.mRewardedSpot.requestAd(inneractiveAdRequest);
    }

    private InneractiveAdSpot.RequestListener createRequestListener() {
        return new InneractiveAdSpot.RequestListener() { // from class: com.google.ads.mediation.fyber.FyberRewardedVideoRenderer.1
            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveSuccessfulAdRequest(InneractiveAdSpot adSpot) {
                FyberRewardedVideoRenderer fyberRewardedVideoRenderer = FyberRewardedVideoRenderer.this;
                fyberRewardedVideoRenderer.mRewardedAdCallback = (MediationRewardedAdCallback) fyberRewardedVideoRenderer.mAdLoadCallback.onSuccess(FyberRewardedVideoRenderer.this);
                FyberRewardedVideoRenderer fyberRewardedVideoRenderer2 = FyberRewardedVideoRenderer.this;
                fyberRewardedVideoRenderer2.registerFyberAdListener(fyberRewardedVideoRenderer2.mUnitController);
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveAdSpot.RequestListener
            public void onInneractiveFailedAdRequest(InneractiveAdSpot adSpot, InneractiveErrorCode errorCode) {
                AdError adError = FyberAdapterUtils.getAdError(errorCode);
                Log.w(FyberMediationAdapter.TAG, adError.getMessage());
                FyberRewardedVideoRenderer.this.mAdLoadCallback.onFailure(adError);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerFyberAdListener(final InneractiveFullscreenUnitController controller) {
        InneractiveFullscreenAdEventsListenerAdapter inneractiveFullscreenAdEventsListenerAdapter = new InneractiveFullscreenAdEventsListenerAdapter() { // from class: com.google.ads.mediation.fyber.FyberRewardedVideoRenderer.2
            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdImpression(InneractiveAdSpot inneractiveAdSpot) {
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.onAdOpened();
                if (FyberRewardedVideoRenderer.this.isVideoAdAvailable(controller)) {
                    FyberRewardedVideoRenderer.this.mRewardedAdCallback.onVideoStart();
                }
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.reportAdImpression();
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener, com.fyber.inneractive.sdk.external.InneractiveUnitController.EventsListener
            public void onAdClicked(InneractiveAdSpot inneractiveAdSpot) {
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.reportAdClicked();
            }

            @Override // com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerAdapter, com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener
            public void onAdDismissed(InneractiveAdSpot inneractiveAdSpot) {
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.onAdClosed();
            }
        };
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = new InneractiveFullscreenVideoContentController();
        inneractiveFullscreenVideoContentController.setEventsListener(new VideoContentListenerAdapter() { // from class: com.google.ads.mediation.fyber.FyberRewardedVideoRenderer.3
            @Override // com.fyber.inneractive.sdk.external.VideoContentListenerAdapter, com.fyber.inneractive.sdk.external.VideoContentListener
            public void onCompleted() {
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.onVideoComplete();
            }
        });
        controller.setEventsListener(inneractiveFullscreenAdEventsListenerAdapter);
        controller.setRewardedListener(new InneractiveFullScreenAdRewardedListener() { // from class: com.google.ads.mediation.fyber.FyberRewardedVideoRenderer.4
            @Override // com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener
            public void onAdRewarded(InneractiveAdSpot inneractiveAdSpot) {
                FyberRewardedVideoRenderer.this.mRewardedAdCallback.onUserEarnedReward(RewardItem.DEFAULT_REWARD);
            }
        });
        controller.addContentController(inneractiveFullscreenVideoContentController);
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        InneractiveAdSpot inneractiveAdSpot = this.mRewardedSpot;
        if (inneractiveAdSpot != null && this.mUnitController != null && inneractiveAdSpot.isReady()) {
            this.mUnitController.show(context);
        } else if (this.mRewardedAdCallback != null) {
            AdError adError = new AdError(106, "Fyber's rewarded spot is not ready.", "com.google.ads.mediation.fyber");
            Log.w(FyberMediationAdapter.TAG, adError.getMessage());
            this.mRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVideoAdAvailable(InneractiveFullscreenUnitController controller) {
        return (controller == null || controller.getSelectedContentController() == null || !(controller.getSelectedContentController() instanceof InneractiveFullscreenVideoContentController)) ? false : true;
    }
}
