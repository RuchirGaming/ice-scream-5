package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import com.yodo1.mas.mediation.inmobi.BuildConfig;

/* JADX INFO: compiled from: SdkInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gv {
    private static String a = "dir";
    private static String b;

    public static String b() {
        return BuildConfig.SDK_VERSION_NAME;
    }

    public static String c() {
        return "2.0";
    }

    public static String d() {
        return TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE;
    }

    public static String e() {
        return "https://www.inmobi.com/products/sdk/#downloads";
    }

    public static String a() {
        StringBuilder sb = new StringBuilder();
        for (char c : b().toCharArray()) {
            if (c == '.') {
                sb.append("T");
            } else {
                sb.append((char) ((c - '0') + 65));
            }
        }
        return "pr-SAND-" + ((Object) sb) + "-20210426";
    }

    public static String a(Context context) {
        return gp.a(context, "sdk_version_store").b("sdk_version");
    }

    public static void a(Context context, String str) {
        gp.a(context, "sdk_version_store").a("sdk_version", str);
    }

    public static boolean b(Context context) {
        return gp.a(context, "sdk_version_store").b("db_deletion_failed", false);
    }

    public static void a(Context context, boolean z) {
        gp.a(context, "sdk_version_store").a("db_deletion_failed", z);
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a = str;
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b = str;
    }

    public static String f() {
        return b;
    }

    public static String g() {
        return a;
    }
}
