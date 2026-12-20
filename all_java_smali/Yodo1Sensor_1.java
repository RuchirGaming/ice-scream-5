package com.yodo1.sensor;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.yodo1.onlineconfig.Yodo1OnlineConfig;
import com.yodo1.sdk.kit.YLog;
import com.yodo1.sdk.kit.app.YAppUtils;
import com.yodo1.sdk.kit.store.YSharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class Yodo1Sensor {
    private static a a = a.f();
    private static boolean b = false;
    private static Context c;

    private static String a(Context context) {
        Yodo1OnlineConfig yodo1OnlineConfig;
        Context context2;
        String str;
        if (c(context)) {
            yodo1OnlineConfig = Yodo1OnlineConfig.getInstance();
            context2 = c;
            str = "https://sensors.yodo1api.com/sa?project=production";
        } else {
            yodo1OnlineConfig = Yodo1OnlineConfig.getInstance();
            context2 = c;
            str = "https://sensors.yodo1api.com/sa?project=default ";
        }
        return yodo1OnlineConfig.getConfigParam(context2, "Sensors_ServerUrl", str);
    }

    private static void a(JSONObject jSONObject) {
        JSONArray reportFields = Yodo1OnlineConfig.getInstance().getReportFields(c);
        if (reportFields == null) {
            return;
        }
        for (int i = 0; i < reportFields.length(); i++) {
            try {
                JSONObject jSONObject2 = reportFields.getJSONObject(i);
                String string = jSONObject2.has(Constants.ParametersKeys.KEY) ? jSONObject2.getString(Constants.ParametersKeys.KEY) : null;
                String string2 = jSONObject2.has("value") ? jSONObject2.getString("value") : null;
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put(string, string2);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private static boolean a() {
        return Yodo1OnlineConfig.getInstance().getConfigParam(c, "Sensors_Switch_DebugMode", "off").equals(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
    }

    private static String b(Context context) {
        return c(context) ? "https://sensors.yodo1api.com/sa?project=production" : "https://sensors.yodo1api.com/sa?project=default ";
    }

    private static boolean b() {
        String configParam = Yodo1OnlineConfig.getInstance().getConfigParam(c, "Sensors_Switch", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
        YLog.d("[Yodo1Sensor] ", "The sensor debugMode enabled = " + configParam);
        return configParam.equals(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON);
    }

    private static boolean c(Context context) {
        String metedataStr = YAppUtils.getMetedataStr(context, "LocalIsSensorProduction");
        YLog.d("[Yodo1Sensor] isLocalProductionEvn isProduction = " + metedataStr);
        return TextUtils.equals(metedataStr, "true");
    }

    public static void destroy() {
        if (b) {
            YLog.d("[Yodo1Sensor] The onDestroy of activity life cycle method is called...");
            a.e();
        }
    }

    public static String getAnonymousId() {
        if (!b) {
            return "";
        }
        YLog.d("[Yodo1Sensor] The getAnonymousId method is called...");
        return a.a();
    }

    public static String getLoginId() {
        if (!b) {
            return "";
        }
        YLog.d("[Yodo1Sensor] The getLoginId method is called...");
        return a.b();
    }

    public static String getSensorVersion() {
        return "1.0.4";
    }

    public static void init(Context context) {
        YLog.d("[Yodo1Sensor] The Yodo1Sensor init  method is called...");
        if (a.c()) {
            return;
        }
        c = context;
        if (!b()) {
            b = false;
            YLog.d("[Yodo1Sensor] The sensor is turn off....");
            return;
        }
        b = true;
        YLog.d("[Yodo1Sensor] The sensor is turn on....");
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        a.a(context, strA, a());
    }

    public static void initWithAppKey(Context context, String str) {
        YLog.d("[Yodo1Sensor] The Yodo1Sensor initWithAppKey method is called...");
        if (a.c()) {
            return;
        }
        c = context;
        b = true;
        String strB = b(context);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        YSharedPreferences.put(context, "game_appkey", str);
        a.a(context, strB, false);
    }

    public static void login(String str) {
        if (b) {
            YLog.d("[Yodo1Sensor] The login method is called...");
            a.a(str);
        }
    }

    public static void loginOut() {
        if (b) {
            YLog.d("[Yodo1Sensor] The loginOut method is called...");
            a.d();
        }
    }

    public static void profileSet(JSONObject jSONObject) {
        if (b) {
            YLog.d("[Yodo1Sensor] The profileSet method is called...");
            a.a(jSONObject);
        }
    }

    public static void track(String str, JSONObject jSONObject) {
        if (b) {
            YLog.d("[Yodo1Sensor] The track method is called...");
            a(jSONObject);
            a.a(str, jSONObject);
        }
    }

    public static void trackAppQuit() {
        if (b) {
            a.b(TtmlNode.END, new JSONObject());
            YLog.d("[Yodo1Sensor]  track event : end");
        }
    }

    public static void trackAppStartup() {
        if (b) {
            track("startup", new JSONObject());
            a.b(TtmlNode.END);
            YLog.d("[Yodo1Sensor]  track event : startup");
        }
    }
}
