package com.yodo1.sdk.kit;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class Yodo1SdkUtils {
    private static volatile String a = "";
    private static volatile String b = "";
    private static volatile String c = "";
    private static volatile String d = "";
    private static volatile String e = "";
    private static volatile String f = "";
    private static volatile String g = "";
    private static volatile String h = "";

    public static String getChannelCode(Context context) {
        if (TextUtils.isEmpty(c)) {
            c = Yodo1PropertiesUtils.getInstance().getBasicConfigValue("CHANNEL_CODE");
        }
        return c;
    }

    public static String getMainClassName(Context context) {
        if (TextUtils.isEmpty(h)) {
            h = Yodo1CommonUtils.getMetedataStr(context, "YODO1_MAIN_CLASS");
            if (TextUtils.isEmpty(h)) {
                Yodo1PropertiesUtils.getInstance().initProperties(context);
                h = Yodo1PropertiesUtils.getInstance().getBasicConfigValue("mainClassName");
            }
            if (TextUtils.isEmpty(h)) {
                h = Yodo1SharedPreferences.getString(context, "YODO1_MAIN_CLASS");
            }
        }
        return h;
    }

    public static String getMasSdkVersion(Context context) {
        if (TextUtils.isEmpty(e)) {
            e = Yodo1CommonUtils.getMetedataStr(context, "Yodo1SDKVersion");
        }
        return e;
    }

    public static String getProjectOrient(Context context) {
        if (TextUtils.isEmpty(f)) {
            f = Yodo1PropertiesUtils.getInstance().getBasicConfigValue("thisProjectOrient");
        }
        return f;
    }

    public static String getPublishCode(Context context) {
        if (TextUtils.isEmpty(b)) {
            b = Yodo1PropertiesUtils.getInstance().getBasicConfigValue("CHANNEL_CODE_PUBLISH");
        }
        if (TextUtils.isEmpty(b)) {
            b = Yodo1CommonUtils.getMetedataStr(context, "Yodo1ChannelCode");
        }
        return b;
    }

    public static String getSdkMode() {
        if (TextUtils.isEmpty(g)) {
            g = Yodo1PropertiesUtils.getInstance().getBasicConfigValue("yodo1_sdk_mode");
        }
        return g;
    }

    public static String getSdkType(Context context) {
        if (TextUtils.isEmpty(d)) {
            d = Yodo1CommonUtils.getMetedataStr(context, "Yodo1SDKType");
        }
        return d;
    }

    public static String getSdkVersion(Context context) {
        if (TextUtils.isEmpty(a)) {
            a = Yodo1CommonUtils.getMetedataStr(context, "Yodo1SDKVersion");
        }
        return a;
    }
}
