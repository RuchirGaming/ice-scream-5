package com.adcolony.sdk;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.services.purchasing.core.TransactionDetailsUtilities;
import com.vungle.warren.persistence.IdColumns;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class AdColonyEventTracker {
    public static final String CUSTOM_EVENT_1 = "ADCT_CUSTOM_EVENT_1";
    public static final String CUSTOM_EVENT_2 = "ADCT_CUSTOM_EVENT_2";
    public static final String CUSTOM_EVENT_3 = "ADCT_CUSTOM_EVENT_3";
    public static final String CUSTOM_EVENT_4 = "ADCT_CUSTOM_EVENT_4";
    public static final String CUSTOM_EVENT_5 = "ADCT_CUSTOM_EVENT_5";
    public static final String LOGIN_DEFAULT = "ADCT_DEFAULT_LOGIN";
    public static final String LOGIN_FACEBOOK = "ADCT_FACEBOOK_LOGIN";
    public static final String LOGIN_GOOGLE = "ADCT_GOOGLE_LOGIN";
    public static final String LOGIN_LINKEDIN = "ADCT_LINKEDIN_LOGIN";
    public static final String LOGIN_OPENID = "ADCT_OPENID_LOGIN";
    public static final String LOGIN_TWITTER = "ADCT_TWITTER_LOGIN";
    public static final String REGISTRATION_CUSTOM = "ADCT_CUSTOM_REGISTRATION";
    public static final String REGISTRATION_DEFAULT = "ADCT_DEFAULT_REGISTRATION";
    public static final String REGISTRATION_FACEBOOK = "ADCT_FACEBOOK_REGISTRATION";
    public static final String REGISTRATION_GOOGLE = "ADCT_GOOGLE_REGISTRATION";
    public static final String REGISTRATION_LINKEDIN = "ADCT_LINKEDIN_REGISTRATION";
    public static final String REGISTRATION_OPENID = "ADCT_OPENID_REGISTRATION";
    public static final String REGISTRATION_TWITTER = "ADCT_TWITTER_REGISTRATION";
    public static final String SOCIAL_SHARING_CUSTOM = "ADCT_CUSTOM_SHARING";
    public static final String SOCIAL_SHARING_FACEBOOK = "ADCT_FACEBOOK_SHARING";
    public static final String SOCIAL_SHARING_FLICKR = "ADCT_FLICKR_SHARING";
    public static final String SOCIAL_SHARING_FOURSQUARE = "ADCT_FOURSQUARE_SHARING";
    public static final String SOCIAL_SHARING_GOOGLE = "ADCT_GOOGLE_SHARING";
    public static final String SOCIAL_SHARING_INSTAGRAM = "ADCT_INSTAGRAM_SHARING";
    public static final String SOCIAL_SHARING_LINKEDIN = "ADCT_LINKEDIN_SHARING";
    public static final String SOCIAL_SHARING_PINTEREST = "ADCT_PINTEREST_SHARING";
    public static final String SOCIAL_SHARING_SNAPCHAT = "ADCT_SNAPCHAT_SHARING";
    public static final String SOCIAL_SHARING_TUMBLR = "ADCT_TUMBLR_SHARING";
    public static final String SOCIAL_SHARING_TWITTER = "ADCT_TWITTER_SHARING";
    public static final String SOCIAL_SHARING_VIMEO = "ADCT_VIMEO_SHARING";
    public static final String SOCIAL_SHARING_VINE = "ADCT_VINE_SHARING";
    public static final String SOCIAL_SHARING_YOUTUBE = "ADCT_YOUTUBE_SHARING";
    private static final List<JSONObject> a = Collections.synchronizedList(new ArrayList());
    private static final int b = 200;

    static void a(JSONObject jSONObject) {
        List<JSONObject> list = a;
        synchronized (list) {
            if (200 > list.size()) {
                list.add(jSONObject);
            }
        }
    }

    static void b() {
        i iVarC = a.c();
        if (iVarC.u().equals("") || !iVarC.G()) {
            return;
        }
        List<JSONObject> list = a;
        synchronized (list) {
            Iterator<JSONObject> it = list.iterator();
            while (it.hasNext()) {
                b(it.next());
            }
            a.clear();
        }
    }

    private static void c(JSONObject jSONObject) {
        JSONObject jSONObjectG = x.g(jSONObject, "payload");
        if (u0.O) {
            x.a(jSONObjectG, TapjoyConstants.TJC_API_KEY, "bb2cf0647ba654d7228dd3f9405bbc6a");
        } else {
            x.a(jSONObjectG, TapjoyConstants.TJC_API_KEY, a.c().u());
        }
        try {
            jSONObject.remove("payload");
            jSONObject.put("payload", jSONObjectG);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private static void d(JSONObject jSONObject) {
        x.a(jSONObject, TapjoyConstants.TJC_DEVICE_TIMEZONE, TimeZone.getDefault().getID());
        x.a(jSONObject, "action_time", String.valueOf(Math.round(System.currentTimeMillis() / 1000)));
    }

    public static void logAchievementUnlocked(String str) {
        if (a(str, "logAchievementUnlocked")) {
            return;
        }
        HashMap map = new HashMap();
        map.put(InMobiNetworkValues.DESCRIPTION, str);
        logEvent("achievement_unlocked", map);
    }

    public static void logActivated() {
        logEvent("activated");
    }

    public static void logAdImpression() {
        logEvent("ad_impression");
    }

    public static void logAddToCart(String str) {
        HashMap map = new HashMap();
        map.put(IdColumns.COLUMN_IDENTIFIER, str);
        logEvent("add_to_cart", map);
    }

    public static void logAddToWishlist(String str) {
        HashMap map = new HashMap();
        map.put(IdColumns.COLUMN_IDENTIFIER, str);
        logEvent("add_to_wishlist", map);
    }

    public static void logAppOpen() {
        logEvent("app_open");
    }

    public static void logAppRated() {
        logEvent("app_rated");
    }

    public static void logCheckoutInitiated() {
        logEvent("checkout_initiated");
    }

    public static void logContentView(String str, String str2) {
        HashMap map = new HashMap();
        map.put("content_id", str);
        map.put("content_type", str2);
        logEvent("content_view", map);
    }

    public static void logCreditsSpent(String str, Integer num, Double d, String str2) {
        if (str2 != null && str2.length() != 3) {
            new z.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(z.i);
            return;
        }
        HashMap map = new HashMap();
        map.put("name", str);
        map.put("quantity", String.valueOf(num));
        map.put("value", String.valueOf(d));
        map.put("currency_code", str2);
        logEvent("credits_spent", map);
    }

    public static void logCustomEvent(String str, String str2) {
        if (a(str2, "logCustomEvent")) {
            return;
        }
        HashMap map = new HashMap();
        map.put("event", str);
        map.put(InMobiNetworkValues.DESCRIPTION, str2);
        logEvent("custom_event", map);
    }

    public static void logEvent(String str) {
        logEvent(str, null);
    }

    public static void logInvite() {
        logEvent(AppLovinEventTypes.USER_SENT_INVITATION);
    }

    public static void logLevelAchieved(Integer num) {
        HashMap map = new HashMap();
        map.put("level_achieved", String.valueOf(num));
        logEvent("level_achieved", map);
    }

    public static void logLogin(String str) {
        HashMap map = new HashMap();
        map.put("method", str);
        logEvent(AppLovinEventTypes.USER_LOGGED_IN, map);
    }

    public static void logPaymentInfoAdded() {
        logEvent("payment_info_added");
    }

    public static void logRegistrationCompleted(String str, String str2) {
        if (a(str2, "logRegistrationCompleted")) {
            return;
        }
        HashMap map = new HashMap();
        map.put("method", str);
        map.put(InMobiNetworkValues.DESCRIPTION, str2);
        logEvent("registration_completed", map);
    }

    public static void logReservation() {
        logEvent(AppLovinEventTypes.USER_CREATED_RESERVATION);
    }

    public static void logSearch(String str) {
        if (str != null && str.length() > 512) {
            new z.a().a("logSearch searchString cannot exceed 512 characters. Event will ").a("not be sent.").a(z.i);
            return;
        }
        HashMap map = new HashMap();
        map.put("search_string", str);
        logEvent(AppLovinEventTypes.USER_EXECUTED_SEARCH, map);
    }

    public static void logSocialSharingEvent(String str, String str2) {
        if (a(str2, "logSocialSharingEvent")) {
            return;
        }
        HashMap map = new HashMap();
        map.put("network", str);
        map.put(InMobiNetworkValues.DESCRIPTION, str2);
        logEvent("social_sharing_event", map);
    }

    public static void logTransaction(String str, Integer num, Double d, String str2, String str3, String str4, String str5) {
        if (a(str5, "logTransaction")) {
            return;
        }
        if (str2 != null && str2.length() != 3) {
            new z.a().a("Event logCreditsSpentWithName currency code is specified, but a three-letter ISO 4217 code, (e.g.: 'USD'). Event will not be sent.").a(z.i);
            return;
        }
        HashMap map = new HashMap();
        map.put(IdColumns.COLUMN_IDENTIFIER, str);
        map.put("quantity", String.valueOf(num));
        map.put("price", String.valueOf(d));
        map.put("currency_code", str2);
        map.put(TransactionDetailsUtilities.RECEIPT, str3);
        map.put("store", str4);
        map.put(InMobiNetworkValues.DESCRIPTION, str5);
        logEvent("transaction", map);
    }

    public static void logTutorialCompleted() {
        logEvent("tutorial_completed");
    }

    public static void logEvent(String str, HashMap<String, String> map) {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, TJAdUnitConstants.PARAM_PLACEMENT_NAME, str);
        JSONObject jSONObjectB2 = x.b();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().equals("null")) {
                    x.a(jSONObjectB2, entry.getKey(), entry.getValue());
                }
            }
        }
        d(jSONObjectB2);
        x.a(jSONObjectB, "payload", jSONObjectB2);
        b(jSONObjectB);
    }

    static boolean a() {
        boolean z;
        List<JSONObject> list = a;
        synchronized (list) {
            z = list.size() != 0;
        }
        return z;
    }

    private static void b(JSONObject jSONObject) {
        i iVarC = a.c();
        if (!iVarC.u().equals("") && iVarC.G()) {
            c(jSONObject);
            new c0("AdColony.log_event", 1, jSONObject).d();
        } else {
            a(jSONObject);
        }
    }

    private static boolean a(String str, String str2) {
        if (str == null || str.length() <= 512) {
            return false;
        }
        new z.a().a("Description of event ").a(str2).a(" must be less").a(" than 512 characters").a(z.i);
        return true;
    }
}
