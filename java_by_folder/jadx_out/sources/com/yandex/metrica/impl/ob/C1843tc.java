package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.File;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1843tc {
    private static final C1657lz a = new C1657lz();
    private static final Sx<Integer, a> b = new C1740pc(a.UNDEFINED);
    private static final Sx<Integer, a> c = new C1766qc(a.UNDEFINED);
    private static final Sx<a, Integer> d = new C1791rc(2);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tc$a */
    public enum a {
        WIFI,
        CELL,
        ETHERNET,
        BLUETOOTH,
        VPN,
        LOWPAN,
        WIFI_AWARE,
        MOBILE_DUN,
        MOBILE_HIPRI,
        MOBILE_MMS,
        MOBILE_SUPL,
        WIMAX,
        OFFLINE,
        UNDEFINED
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tc$b */
    public static final class b {
        private static final String[] a = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};

        public static int a() {
            return (b() || c()) ? 1 : 0;
        }

        public static boolean b() {
            try {
                return new File("/system/app/Superuser.apk").exists();
            } catch (Throwable unused) {
                return false;
            }
        }

        public static boolean c() {
            for (String str : a) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("su");
                    if (new File(sb.toString()).exists()) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a c(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? a.OFFLINE : b.a(Integer.valueOf(activeNetworkInfo.getType()));
    }

    public static com.yandex.metrica.g d(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Point pointE = e(context);
        int i = pointE.x;
        int i2 = pointE.y;
        float f = displayMetrics.density;
        float f2 = i;
        float f3 = i2;
        float fMin = Math.min(f2 / f, f3 / f);
        float f4 = f * 160.0f;
        float f5 = f2 / f4;
        float f6 = f3 / f4;
        double dSqrt = Math.sqrt((f5 * f5) + (f6 * f6));
        if (a(context, dSqrt)) {
            return com.yandex.metrica.g.TV;
        }
        return (dSqrt >= 7.0d || fMin >= 600.0f) ? com.yandex.metrica.g.TABLET : com.yandex.metrica.g.PHONE;
    }

    public static Point e(Context context) {
        return (Point) C1818sd.a(new C1714oc(), (Display) C1818sd.a(new C1688nc(), (WindowManager) context.getSystemService("window"), "getting display", "WindowManager"), "getting display metrics", "Display", new Point(0, 0));
    }

    private static boolean a(Context context, double d2) {
        return d2 >= 15.0d && !a.c(context, "android.hardware.touchscreen");
    }

    public static a b(Context context) {
        return (a) C1818sd.a(new C1817sc(), (ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", a.UNDEFINED);
    }

    public static Integer a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return null;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        if (intExtra <= -1 || intExtra2 <= 0) {
            return null;
        }
        return Integer.valueOf(Math.round((intExtra / intExtra2) * 100.0f));
    }

    private static boolean b(ConnectivityManager connectivityManager, Network network) {
        if (network == null) {
            return true;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
        return (networkInfo == null || networkInfo.isConnected()) ? false : true;
    }

    public static int c(Context context) {
        return a(b(context));
    }

    public static String a(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb = new StringBuilder(language);
        if (C1818sd.a(21)) {
            String script = locale.getScript();
            if (!TextUtils.isEmpty(script)) {
                sb.append('-');
                sb.append(script);
            }
        }
        if (!TextUtils.isEmpty(country)) {
            sb.append('_');
            sb.append(country);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static a d(ConnectivityManager connectivityManager) {
        a aVar = a.UNDEFINED;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (a(connectivityManager, activeNetwork)) {
            return a.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return aVar;
        }
        for (Integer num : c.a()) {
            if (networkCapabilities.hasTransport(num.intValue())) {
                return c.a(num);
            }
        }
        return aVar;
    }

    private static boolean a(ConnectivityManager connectivityManager, Network network) {
        if (C1818sd.a(29)) {
            return network == null;
        }
        return b(connectivityManager, network);
    }

    static int a(a aVar) {
        return d.a(aVar).intValue();
    }
}
