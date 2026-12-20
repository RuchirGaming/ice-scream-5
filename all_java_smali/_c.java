package com.yandex.metrica.impl.ob;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.tapjoy.TapjoyConstants;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _c {
    private static final Pattern a = Pattern.compile(".*at com\\.yandex\\.metrica\\.push\\.*");
    private static final Pattern b = Pattern.compile(".*at com\\.yandex\\.metrica\\.(?!push)");

    public static String a() {
        if (Build.MODEL.startsWith(Build.MANUFACTURER)) {
            return C1662md.a(Build.MODEL);
        }
        return C1662md.a(Build.MANUFACTURER) + " " + Build.MODEL;
    }

    public static String b() {
        return a.a;
    }

    static void c() {
        Log.i("AppMetrica", "Initializing of Metrica, " + C1662md.a("release") + " type, Version 3.18.0, API Level 94, Dated 15.01.2021.");
    }

    static boolean b(Throwable th) {
        String strA = C1818sd.a(th);
        return !TextUtils.isEmpty(strA) && a.matcher(strA).find();
    }

    static class a {
        static final String a = new a().a();

        a() {
        }

        String a() {
            if (a("com.unity3d.player.UnityPlayer")) {
                return TapjoyConstants.TJC_PLUGIN_UNITY;
            }
            if (a("mono.MonoPackageManager")) {
                return "xamarin";
            }
            if (a("org.apache.cordova.CordovaPlugin")) {
                return "cordova";
            }
            return a("com.facebook.react.ReactRootView") ? "react" : TapjoyConstants.TJC_PLUGIN_NATIVE;
        }

        boolean a(String str) {
            return _c.a(str);
        }
    }

    static boolean a(Throwable th) {
        String strA = C1818sd.a(th);
        return !TextUtils.isEmpty(strA) && b.matcher(strA).find();
    }

    public static String c(String str) {
        return str + "/3.18.0.41346251 (" + a() + "; Android " + Build.VERSION.RELEASE + ")";
    }

    public static Class b(String str) {
        try {
            return Class.forName(str, false, _c.class.getClassLoader());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean a(String str) {
        return b(str) != null;
    }
}
