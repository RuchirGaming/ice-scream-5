package com.yodo1.mas;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.unity3d.player.UnityPlayer;
import com.yodo1.mas.error.Yodo1MasError;
import com.yodo1.mas.event.Yodo1MasAdEvent;
import com.yodo1.mas.helper.model.Yodo1MasAdBuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class UntiyYodo1Mas {
    private static final int EVENT_INITIALIZE_FAILURE = 0;
    private static final int EVENT_INITIALIZE_SUCCESS = 1;
    private static final int FLAG_AD_EVENT = 1;
    private static final int FLAG_INITIALIZE = 0;
    private static String gameObject;
    private static String methodName;
    private static final Yodo1Mas.RewardListener rewardListener = new Yodo1Mas.RewardListener() { // from class: com.yodo1.mas.UntiyYodo1Mas.1
        @Override // com.yodo1.mas.Yodo1Mas.RewardListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.RewardListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.RewardListener
        public void onAdvertRewardEarned(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.RewardListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }
    };
    private static final Yodo1Mas.InterstitialListener interstitialListener = new Yodo1Mas.InterstitialListener() { // from class: com.yodo1.mas.UntiyYodo1Mas.2
        @Override // com.yodo1.mas.Yodo1Mas.InterstitialListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.InterstitialListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.InterstitialListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }
    };
    private static final Yodo1Mas.BannerListener bannerListener = new Yodo1Mas.BannerListener() { // from class: com.yodo1.mas.UntiyYodo1Mas.3
        @Override // com.yodo1.mas.Yodo1Mas.BannerListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdOpened(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.BannerListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdError(Yodo1MasAdEvent yodo1MasAdEvent, Yodo1MasError yodo1MasError) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }

        @Override // com.yodo1.mas.Yodo1Mas.BannerListener, com.yodo1.mas.Yodo1Mas.AdvertListener
        public void onAdClosed(Yodo1MasAdEvent yodo1MasAdEvent) {
            UntiyYodo1Mas.sendMessage(1, UntiyYodo1Mas.gameObject, UntiyYodo1Mas.methodName, yodo1MasAdEvent.getJSONObject().toString());
        }
    };

    private static void sendMessage(String str, String str2, String str3) {
        UnityPlayer.UnitySendMessage(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendMessage(int i, String str, String str2, String str3) {
        if (TextUtils.isEmpty(gameObject) || TextUtils.isEmpty(methodName)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flag", i);
            jSONObject.put("data", str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        sendMessage(str, str2, jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertToInitJsonString(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BannerJSAdapter.SUCCESS, i);
            jSONObject.put("error", str);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public static void init(Activity activity, String str, final String str2, final String str3) {
        gameObject = str2;
        methodName = str3;
        Yodo1Mas.getInstance().setRewardListener(rewardListener);
        Yodo1Mas.getInstance().setInterstitialListener(interstitialListener);
        Yodo1Mas.getInstance().setBannerListener(bannerListener);
        Yodo1Mas.getInstance().init(activity, str, new Yodo1Mas.InitListener() { // from class: com.yodo1.mas.UntiyYodo1Mas.4
            @Override // com.yodo1.mas.Yodo1Mas.InitListener
            public void onMasInitSuccessful() {
                UntiyYodo1Mas.sendMessage(0, str2, str3, UntiyYodo1Mas.convertToInitJsonString(1, ""));
            }

            @Override // com.yodo1.mas.Yodo1Mas.InitListener
            public void onMasInitFailed(Yodo1MasError yodo1MasError) {
                UntiyYodo1Mas.sendMessage(0, str2, str3, UntiyYodo1Mas.convertToInitJsonString(0, yodo1MasError.getJsonObject().toString()));
            }
        });
    }

    public static void setGDPR(boolean z) {
        Yodo1Mas.getInstance().setGDPR(z);
    }

    public static boolean isGDPRUserConsent() {
        return Yodo1Mas.getInstance().isGDPRUserConsent();
    }

    public static void setCOPPA(boolean z) {
        Yodo1Mas.getInstance().setCOPPA(z);
    }

    public static boolean isCOPPAAgeRestricted() {
        return Yodo1Mas.getInstance().isCOPPAAgeRestricted();
    }

    public static void setCCPA(boolean z) {
        Yodo1Mas.getInstance().setCCPA(z);
    }

    public static boolean isCCPADoNotSell() {
        return Yodo1Mas.getInstance().isCCPADoNotSell();
    }

    public static boolean isRewardedAdLoaded() {
        return Yodo1Mas.getInstance().isRewardedAdLoaded();
    }

    public static void showRewardedAd(final Activity activity) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.5
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showRewardedAd(activity);
            }
        });
    }

    public static void showRewardedAd(final Activity activity, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.6
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showRewardedAd(activity, str);
            }
        });
    }

    public static boolean isInterstitialAdLoaded() {
        return Yodo1Mas.getInstance().isInterstitialAdLoaded();
    }

    public static void showInterstitialAd(final Activity activity) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.7
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showInterstitialAd(activity);
            }
        });
    }

    public static void showInterstitialAd(final Activity activity, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.8
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showInterstitialAd(activity, str);
            }
        });
    }

    public static boolean isBannerAdLoaded() {
        return Yodo1Mas.getInstance().isBannerAdLoaded();
    }

    public static void showBannerAd(final Activity activity) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.9
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showBannerAd(activity);
            }
        });
    }

    public static void showBannerAd(final Activity activity, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.10
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showBannerAd(activity, str);
            }
        });
    }

    public static void showBannerAd(final Activity activity, final int i) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.11
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showBannerAd(activity, i);
            }
        });
    }

    public static void showBannerAd(final Activity activity, final int i, final int i2, final int i3) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.12
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showBannerAd(activity, i, i2, i3);
            }
        });
    }

    public static void showBannerAd(final Activity activity, final String str, final int i, final int i2, final int i3) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.13
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().showBannerAd(activity, str, i, i2, i3);
            }
        });
    }

    public static void dismissBannerAd(Activity activity) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.14
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().dismissBannerAd();
            }
        });
    }

    public static void dismissBannerAd(Activity activity, final boolean z) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.15
            @Override // java.lang.Runnable
            public void run() {
                Yodo1Mas.getInstance().dismissBannerAd(z);
            }
        });
    }

    public static void setAdBuildConfig(Activity activity, final String str) {
        activity.runOnUiThread(new Runnable() { // from class: com.yodo1.mas.UntiyYodo1Mas.16
            @Override // java.lang.Runnable
            public void run() {
                String asString;
                String asString2;
                try {
                    JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
                    if (asJsonObject == null) {
                        return;
                    }
                    Boolean bool = null;
                    Boolean boolValueOf = asJsonObject.has("enableAdaptiveBanner") ? Boolean.valueOf(asJsonObject.get("enableAdaptiveBanner").getAsBoolean()) : null;
                    if (asJsonObject.has("enableUserPrivacyDialog")) {
                        Boolean boolValueOf2 = Boolean.valueOf(asJsonObject.get("enableUserPrivacyDialog").getAsBoolean());
                        asString2 = asJsonObject.has("privacyPolicyUrl") ? asJsonObject.get("privacyPolicyUrl").getAsString() : null;
                        asString = asJsonObject.has("userAgreementUrl") ? asJsonObject.get("userAgreementUrl").getAsString() : null;
                        bool = boolValueOf2;
                    } else {
                        asString = null;
                        asString2 = null;
                    }
                    Yodo1MasAdBuildConfig.Builder builder = new Yodo1MasAdBuildConfig.Builder();
                    if (boolValueOf != null) {
                        builder.enableAdaptiveBanner(boolValueOf.booleanValue());
                    }
                    if (bool != null) {
                        builder.enableUserPrivacyDialog(bool.booleanValue());
                    }
                    if (!TextUtils.isEmpty(asString)) {
                        builder.userAgreementUrl(asString);
                    }
                    if (!TextUtils.isEmpty(asString2)) {
                        builder.privacyPolicyUrl(asString2);
                    }
                    Yodo1Mas.getInstance().setAdBuildConfig(builder.build());
                } catch (Exception e) {
                    Log.d("UntiyYodo1Mas", "setAdBuildConfig error : " + e.getMessage());
                }
            }
        });
    }
}
