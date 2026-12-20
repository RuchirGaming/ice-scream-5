package com.bytedance.sdk.openadsdk.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class h {
    private static volatile boolean a = false;
    private static volatile boolean b = true;

    public static boolean a() {
        if (Build.VERSION.SDK_INT != 29 || !z.r()) {
            return b;
        }
        try {
            PowerManager powerManager = (PowerManager) com.bytedance.sdk.openadsdk.core.n.a().getSystemService("power");
            if (powerManager != null) {
                b = powerManager.isScreenOn();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return b;
    }

    public static void a(Context context) {
        if (a) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                b = powerManager.isScreenOn();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        b bVar = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(bVar, intentFilter);
        a = true;
    }

    /* JADX INFO: compiled from: DeviceUtils.java */
    static class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                boolean unused = h.b = true;
                q.c("DeviceUtils", "screen_on");
            } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                boolean unused2 = h.b = false;
                q.c("DeviceUtils", "screen_off");
            }
        }
    }

    public static String a(boolean z) {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        boolean z2 = inetAddress instanceof Inet4Address;
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        if (z) {
                            if (z2) {
                                return upperCase;
                            }
                        } else if (!z2) {
                            int iIndexOf = upperCase.indexOf(37);
                            return iIndexOf < 0 ? upperCase : upperCase.substring(0, iIndexOf);
                        }
                    }
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean b(Context context) {
        try {
            return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c(Context context) {
        try {
            return (context.getResources().getConfiguration().uiMode & 15) == 4;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int d(Context context) {
        if (c(context)) {
            return 3;
        }
        return b(context) ? 2 : 1;
    }

    private static void a(JSONObject jSONObject) throws JSONException {
        b(jSONObject);
    }

    private static void b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("model", Build.MODEL);
        if (com.bytedance.sdk.openadsdk.core.n.h().s("gaid")) {
            jSONObject.put("gaid", com.a.a.a.a.b.a.a().b());
        }
    }

    public static JSONObject e(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sys_adb_status", g(context));
            a(jSONObject);
            jSONObject.put("type", d(context));
            jSONObject.put("os", 1);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, Build.VERSION.RELEASE + "");
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("conn_type", t.b(context));
            jSONObject.put("screen_width", ah.c(context));
            jSONObject.put("screen_height", ah.d(context));
            jSONObject.put("power_on_time", SystemClock.elapsedRealtime() + "");
            jSONObject.put("uuid", com.bytedance.sdk.openadsdk.core.i.c(context));
            jSONObject.put("rom_version", z.a());
            jSONObject.put("sys_compiling_time", com.bytedance.sdk.openadsdk.core.i.b(context));
            jSONObject.put(TapjoyConstants.TJC_DEVICE_TIMEZONE, ag.r());
            jSONObject.put("language", com.bytedance.sdk.openadsdk.core.i.a());
            jSONObject.put(TapjoyConstants.TJC_CARRIER_NAME, ab.a());
            jSONObject.put("locale_language", c());
            jSONObject.put("screen_bright", Math.ceil(d() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", a() ? 0 : 1);
            jSONObject.put("cpu_num", ag.c(context));
            jSONObject.put("cpu_max_freq", ag.d(context));
            jSONObject.put("cpu_min_freq", ag.e(context));
            jSONObject.put("battery_remaining_pct", (int) a.b(context));
            jSONObject.put("is_charging", a.a(context));
            jSONObject.put("total_mem", String.valueOf(Long.parseLong(ag.b(context)) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID));
            jSONObject.put("total_space", String.valueOf(ag.f(context)));
            jSONObject.put("free_space_in", String.valueOf(ag.g(context)));
            jSONObject.put("sdcard_size", String.valueOf(ag.h(context)));
            jSONObject.put("rooted", ag.i(context));
            jSONObject.put("enable_assisted_clicking", e());
            com.bytedance.sdk.openadsdk.core.h.e eVarH = com.bytedance.sdk.openadsdk.core.n.h();
            if (eVarH.s("mnc")) {
                jSONObject.put("mnc", ab.c());
            }
            if (eVarH.s("mcc")) {
                jSONObject.put("mcc", ab.b());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject f(Context context) {
        return e(context);
    }

    public static int b() {
        return com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.n.a()).b("limit_ad_track", -1);
    }

    /* JADX INFO: compiled from: DeviceUtils.java */
    public static class c implements Runnable {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5, types: [com.bytedance.sdk.openadsdk.core.c] */
        @Override // java.lang.Runnable
        public void run() {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.bytedance.sdk.openadsdk.core.n.a());
                ?? IsLimitAdTrackingEnabled = advertisingIdInfo != null ? advertisingIdInfo.isLimitAdTrackingEnabled() : -1;
                if (IsLimitAdTrackingEnabled != -1) {
                    com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.n.a()).a("limit_ad_track", IsLimitAdTrackingEnabled);
                }
            } catch (GooglePlayServicesNotAvailableException e) {
                q.c("DeviceUtils", "getLmtTask error : indicating that Google Play is not installed on this device.", e);
            } catch (GooglePlayServicesRepairableException e2) {
                q.c("DeviceUtils", "getLmtTask error : indicating that there was a recoverable error connecting to Google Play Services.", e2);
            } catch (IOException e3) {
                q.c("DeviceUtils", "getLmtTask error : signaling connection to Google Play Services failed.", e3);
            } catch (Throwable th) {
                q.e("DeviceUtils", th.getMessage());
            }
        }
    }

    public static String c() {
        if (Build.VERSION.SDK_INT >= 21) {
            String languageTag = Locale.getDefault().toLanguageTag();
            return !TextUtils.isEmpty(languageTag) ? languageTag : "";
        }
        return Locale.getDefault().getLanguage();
    }

    public static float d() {
        int i = -1;
        try {
            Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
            if (contextA != null) {
                i = Settings.System.getInt(contextA.getContentResolver(), "screen_brightness", -1);
            }
        } catch (Throwable th) {
            q.e("DeviceUtils", th.getMessage());
        }
        if (i < 0) {
            return -1.0f;
        }
        return Math.round((i / 255.0f) * 10.0f) / 10.0f;
    }

    /* JADX INFO: compiled from: DeviceUtils.java */
    public static class a {
        private static final IntentFilter a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

        public static int a(Context context) {
            try {
                Intent intentRegisterReceiver = context.registerReceiver(null, a);
                if (intentRegisterReceiver != null) {
                    int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                    if (intExtra == -1) {
                        return intExtra;
                    }
                    return intExtra == 2 ? 1 : 0;
                }
            } catch (Throwable unused) {
            }
            return -1;
        }

        public static float b(Context context) {
            try {
                Intent intentRegisterReceiver = context.registerReceiver(null, a);
                if (intentRegisterReceiver == null) {
                    return 0.0f;
                }
                return (intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
            } catch (Throwable unused) {
                return 0.0f;
            }
        }
    }

    public static int e() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) com.bytedance.sdk.openadsdk.core.n.a().getSystemService("accessibility");
        if (accessibilityManager == null) {
            return -1;
        }
        return accessibilityManager.isEnabled() ? 1 : 0;
    }

    public static int g(Context context) {
        int i;
        if (context == null) {
            return -1;
        }
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                i = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
            } else {
                i = Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", -1);
            }
            return i;
        } catch (Throwable th) {
            q.e("DeviceUtils", th.getMessage());
            return -1;
        }
    }

    public static void f() {
        new c().run();
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (contextA != null) {
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("cpu_count", ag.g());
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("cpu_max_frequency", ag.c(ag.g()));
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("cpu_min_frequency", ag.d(ag.g()));
            String strE = ag.e(contextA, "MemTotal");
            if (strE != null) {
                com.bytedance.sdk.openadsdk.core.c.a(contextA).a("total_memory", strE);
            }
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("total_internal_storage", ag.h());
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("free_internal_storage", r.a());
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("total_sdcard_storage", ag.i());
            com.bytedance.sdk.openadsdk.core.c.a(contextA).a("is_root", ag.j() ? 1 : 0);
        }
    }
}
