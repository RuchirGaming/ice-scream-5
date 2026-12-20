package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.sdk.analytics.omid.OMIDManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class hi {
    private static String c() {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        Context contextC = gu.c();
        if (contextC == null || !hc.a(contextC, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) contextC.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 28) {
            int type = activeNetworkInfo.getType();
            int subtype = activeNetworkInfo.getSubtype();
            if (type == 0) {
                return type + "|" + subtype;
            }
            if (type != 1) {
                return Integer.toString(type);
            }
        } else {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return "";
            }
            if (networkCapabilities.hasTransport(0)) {
                return "0|" + activeNetworkInfo.getSubtype();
            }
            if (!networkCapabilities.hasTransport(1)) {
                if (networkCapabilities.hasTransport(2)) {
                    return OMIDManager.OMID_PARTNER_VERSION;
                }
                if (networkCapabilities.hasTransport(3)) {
                    return "9";
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "17";
                }
                if (networkCapabilities.hasTransport(5)) {
                    return "10";
                }
                return networkCapabilities.hasTransport(6) ? "11" : "8";
            }
        }
        return "1";
    }

    public static String a(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
    }

    public static Map<String, String> a(boolean z) {
        HashMap map = new HashMap();
        try {
            map.put("d-brand-name", Build.BRAND);
            map.put("d-manufacturer-name", Build.MANUFACTURER);
            map.put("d-model-name", Build.MODEL);
            map.put("d-nettype-raw", c());
            map.put("d-localization", Locale.getDefault().toString());
            map.put("d-language", Locale.getDefault().getLanguage());
            map.put("d-media-volume", String.valueOf(a(gu.c(), z)));
        } catch (Exception unused) {
            hi.class.getSimpleName();
        }
        return map;
    }

    public static int a() {
        String strC = c();
        if (strC.startsWith("0")) {
            return 0;
        }
        return strC.startsWith("1") ? 1 : 2;
    }

    public static String b() {
        int iA = a();
        if (iA != 0) {
            return iA != 1 ? "NIL" : "wifi";
        }
        return "carrier";
    }

    public static int b(Context context) {
        return ((AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamVolume(3);
    }

    public static int a(Context context, boolean z) {
        if (context == null || z) {
            return 0;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        return (audioManager.getStreamVolume(3) * 100) / audioManager.getStreamMaxVolume(3);
    }
}
