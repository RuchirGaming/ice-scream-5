package com.google.ads.mediation.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.applovin.mediation.AppLovinUtils;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyAuctionFlags;
import com.tapjoy.TapjoyConnectFlag;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Hashtable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class TapjoyRewardedRenderer implements MediationRewardedAd, TJPlacementVideoListener {
    private static final String TAPJOY_DEBUG_FLAG_KEY = "enable_debug";
    private static boolean isRtbAd = false;
    private static HashMap<String, WeakReference<TapjoyRewardedRenderer>> mPlacementsInUse = new HashMap<>();
    private MediationRewardedAdConfiguration adConfiguration;
    private MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mAdLoadCallback;
    private MediationRewardedAdCallback mMediationRewardedAdCallback;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private TJPlacement videoPlacement;

    public TapjoyRewardedRenderer(MediationRewardedAdConfiguration adConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mAdLoadCallback) {
        this.adConfiguration = adConfiguration;
        this.mAdLoadCallback = mAdLoadCallback;
    }

    public void render() {
        if (!this.adConfiguration.getBidResponse().equals("")) {
            isRtbAd = true;
        }
        Context context = this.adConfiguration.getContext();
        if (!(context instanceof Activity)) {
            AdError adError = new AdError(103, "Tapjoy SDK requires an Activity context to request ads.", "com.google.ads.mediation.tapjoy");
            Log.e(TapjoyMediationAdapter.TAG, adError.getMessage());
            this.mAdLoadCallback.onFailure(adError);
            return;
        }
        Activity activity = (Activity) context;
        final Bundle serverParameters = this.adConfiguration.getServerParameters();
        String string = serverParameters.getString(AppLovinUtils.ServerParameterKeys.SDK_KEY);
        if (TextUtils.isEmpty(string)) {
            AdError adError2 = new AdError(101, "Missing or invalid SDK key.", "com.google.ads.mediation.tapjoy");
            Log.e(TapjoyMediationAdapter.TAG, adError2.getMessage());
            this.mAdLoadCallback.onFailure(adError2);
            return;
        }
        Bundle mediationExtras = this.adConfiguration.getMediationExtras();
        Hashtable<String, Object> hashtable = new Hashtable<>();
        if (mediationExtras != null && mediationExtras.containsKey(TAPJOY_DEBUG_FLAG_KEY)) {
            hashtable.put(TapjoyConnectFlag.ENABLE_LOGGING, Boolean.valueOf(mediationExtras.getBoolean(TAPJOY_DEBUG_FLAG_KEY, false)));
        }
        Log.i(TapjoyMediationAdapter.TAG, "Loading ad for Tapjoy-AdMob adapter");
        Tapjoy.setActivity(activity);
        TapjoyInitializer.getInstance().initialize(activity, string, hashtable, new TapjoyInitializer.Listener() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.1
            @Override // com.google.ads.mediation.tapjoy.TapjoyInitializer.Listener
            public void onInitializeSucceeded() {
                String string2 = serverParameters.getString("placementName");
                if (!TextUtils.isEmpty(string2)) {
                    if (!TapjoyRewardedRenderer.mPlacementsInUse.containsKey(string2) || ((WeakReference) TapjoyRewardedRenderer.mPlacementsInUse.get(string2)).get() == null) {
                        TapjoyRewardedRenderer.mPlacementsInUse.put(string2, new WeakReference(TapjoyRewardedRenderer.this));
                        TapjoyRewardedRenderer.this.createVideoPlacementAndRequestContent(string2);
                        return;
                    } else {
                        AdError adError3 = new AdError(106, String.format("An ad has already been requested for placement: %s.", string2), "com.google.ads.mediation.tapjoy");
                        Log.e(TapjoyMediationAdapter.TAG, adError3.getMessage());
                        TapjoyRewardedRenderer.this.mAdLoadCallback.onFailure(adError3);
                        return;
                    }
                }
                AdError adError4 = new AdError(101, "Missing or invalid Tapjoy placement name.", "com.google.ads.mediation.tapjoy");
                Log.e(TapjoyMediationAdapter.TAG, adError4.getMessage());
                TapjoyRewardedRenderer.this.mAdLoadCallback.onFailure(adError4);
            }

            @Override // com.google.ads.mediation.tapjoy.TapjoyInitializer.Listener
            public void onInitializeFailed(String message) {
                AdError adError3 = new AdError(104, message, "com.google.ads.mediation.tapjoy");
                Log.e(TapjoyMediationAdapter.TAG, adError3.getMessage());
                TapjoyRewardedRenderer.this.mAdLoadCallback.onFailure(adError3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createVideoPlacementAndRequestContent(final String placementName) {
        Log.i(TapjoyMediationAdapter.TAG, "Creating video placement for AdMob adapter.");
        TJPlacement placement = Tapjoy.getPlacement(placementName, new TJPlacementListener() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2
            @Override // com.tapjoy.TJPlacementListener
            public void onPurchaseRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s) {
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRewardRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s, int i) {
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRequestSuccess(TJPlacement tjPlacement) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TapjoyRewardedRenderer.this.videoPlacement.isContentAvailable()) {
                            return;
                        }
                        TapjoyRewardedRenderer.mPlacementsInUse.remove(placementName);
                        AdError adError = new AdError(108, "Tapjoy request successful but no content was returned.", "com.google.ads.mediation.tapjoy");
                        Log.w(TapjoyMediationAdapter.TAG, adError.getMessage());
                        if (TapjoyRewardedRenderer.this.mAdLoadCallback != null) {
                            TapjoyRewardedRenderer.this.mAdLoadCallback.onFailure(adError);
                        }
                    }
                });
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRequestFailure(TJPlacement tjPlacement, final TJError tjError) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TapjoyRewardedRenderer.mPlacementsInUse.remove(placementName);
                        AdError adError = new AdError(tjError.code, tjError.message, TapjoyMediationAdapter.TAPJOY_SDK_ERROR_DOMAIN);
                        Log.e(TapjoyMediationAdapter.TAG, adError.getMessage());
                        if (TapjoyRewardedRenderer.this.mAdLoadCallback != null) {
                            TapjoyRewardedRenderer.this.mAdLoadCallback.onFailure(adError);
                        }
                    }
                });
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentReady(TJPlacement tjPlacement) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.3
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad is available.");
                        if (TapjoyRewardedRenderer.this.mAdLoadCallback != null) {
                            TapjoyRewardedRenderer.this.mMediationRewardedAdCallback = (MediationRewardedAdCallback) TapjoyRewardedRenderer.this.mAdLoadCallback.onSuccess(TapjoyRewardedRenderer.this);
                        }
                    }
                });
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentShow(TJPlacement tjPlacement) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.4
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad has been opened.");
                        if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                            TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onAdOpened();
                        }
                    }
                });
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentDismiss(TJPlacement tjPlacement) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.5
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad has been closed.");
                        if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                            TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onAdClosed();
                        }
                        TapjoyRewardedRenderer.mPlacementsInUse.remove(placementName);
                    }
                });
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onClick(TJPlacement tjPlacement) {
                TapjoyRewardedRenderer.this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.2.6
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad has been clicked.");
                        if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                            TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.reportAdClicked();
                        }
                    }
                });
            }
        });
        this.videoPlacement = placement;
        placement.setMediationName("admob");
        this.videoPlacement.setAdapterVersion(com.yodo1.mas.mediation.yodo1.BuildConfig.SDK_VERSION_NAME);
        if (isRtbAd) {
            HashMap<String, String> map = new HashMap<>();
            try {
                JSONObject jSONObject = new JSONObject(this.adConfiguration.getBidResponse());
                String string = jSONObject.getString("id");
                String string2 = jSONObject.getString(TapjoyAuctionFlags.AUCTION_DATA);
                map.put("id", string);
                map.put(TapjoyAuctionFlags.AUCTION_DATA, string2);
            } catch (JSONException e) {
                String str = TapjoyMediationAdapter.TAG;
                String strValueOf = String.valueOf(e.getMessage());
                Log.e(str, strValueOf.length() != 0 ? "Bid Response JSON Error: ".concat(strValueOf) : new String("Bid Response JSON Error: "));
            }
            this.videoPlacement.setAuctionData(map);
        }
        this.videoPlacement.setVideoListener(this);
        this.videoPlacement.requestContent();
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(Context context) {
        Log.i(TapjoyMediationAdapter.TAG, "Show video content for Tapjoy-AdMob adapter.");
        TJPlacement tJPlacement = this.videoPlacement;
        if (tJPlacement != null && tJPlacement.isContentAvailable()) {
            this.videoPlacement.showContent();
        } else if (this.mMediationRewardedAdCallback != null) {
            AdError adError = new AdError(108, "Tapjoy content not available.", "com.google.ads.mediation.tapjoy");
            Log.w(TapjoyMediationAdapter.TAG, adError.getMessage());
            this.mMediationRewardedAdCallback.onAdFailedToShow(adError);
        }
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoStart(TJPlacement tjPlacement) {
        this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.3
            @Override // java.lang.Runnable
            public void run() {
                Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad has started playing.");
                if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                    TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onVideoStart();
                    TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.reportAdImpression();
                }
            }
        });
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoError(final TJPlacement tjPlacement, final String errorMessage) {
        this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.4
            @Override // java.lang.Runnable
            public void run() {
                TapjoyRewardedRenderer.mPlacementsInUse.remove(tjPlacement.getName());
                AdError adError = new AdError(105, errorMessage, "com.google.ads.mediation.tapjoy");
                Log.w(TapjoyMediationAdapter.TAG, adError.getMessage());
                if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                    TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onAdFailedToShow(adError);
                }
            }
        });
    }

    @Override // com.tapjoy.TJPlacementVideoListener
    public void onVideoComplete(TJPlacement tjPlacement) {
        this.mainHandler.post(new Runnable() { // from class: com.google.ads.mediation.tapjoy.TapjoyRewardedRenderer.5
            @Override // java.lang.Runnable
            public void run() {
                Log.d(TapjoyMediationAdapter.TAG, "Tapjoy Rewarded Ad has finished playing.");
                if (TapjoyRewardedRenderer.this.mMediationRewardedAdCallback != null) {
                    TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onVideoComplete();
                    TapjoyRewardedRenderer.this.mMediationRewardedAdCallback.onUserEarnedReward(new TapjoyReward(TapjoyRewardedRenderer.this));
                }
            }
        });
    }

    public class TapjoyReward implements RewardItem {
        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public int getAmount() {
            return 1;
        }

        @Override // com.google.android.gms.ads.rewarded.RewardItem
        public String getType() {
            return "";
        }

        public TapjoyReward(final TapjoyRewardedRenderer this$0) {
        }
    }
}
