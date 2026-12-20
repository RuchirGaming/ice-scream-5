package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: IdUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class i {
    private static String a;
    private static String b;
    private static String c;
    private static String d;
    private static boolean e;

    private static Context d(Context context) {
        return context == null ? n.a() : context;
    }

    public static String a(Context context) {
        if (TextUtils.isEmpty(a) && !e) {
            synchronized (i.class) {
                if (!e) {
                    e(context);
                }
            }
        }
        try {
            if (TextUtils.isEmpty(a) && com.bytedance.sdk.openadsdk.multipro.b.b()) {
                a = c.a(d(context)).b("did", (String) null);
            }
        } catch (Exception unused) {
        }
        return a;
    }

    public static String b(Context context) {
        if (c == null && !e) {
            synchronized (i.class) {
                if (!e) {
                    e(context);
                }
            }
        }
        return c;
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(d) && !e) {
            synchronized (i.class) {
                if (!e) {
                    e(context);
                }
            }
        }
        return d;
    }

    public static void a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(a)) {
            c.a(context).a("did", str);
            a = str;
        }
        if (TextUtils.isEmpty(a)) {
            return;
        }
        s.a(a);
    }

    private static void e(Context context) {
        Context contextD;
        if (e || (contextD = d(context)) == null) {
            return;
        }
        a = c.a(contextD).b("did", (String) null);
        b = b();
        c = String.valueOf(Build.TIME);
        d = c.a(contextD).b("uuid", (String) null);
        e = true;
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            if (com.bytedance.sdk.openadsdk.utils.z.e()) {
                sb.append("MIUI-");
            } else if (com.bytedance.sdk.openadsdk.utils.z.b()) {
                sb.append("FLYME-");
            } else {
                String strN = com.bytedance.sdk.openadsdk.utils.z.n();
                if (com.bytedance.sdk.openadsdk.utils.z.a(strN)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strN)) {
                    sb.append(strN);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public static String a() {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = LocaleList.getDefault().get(0);
            } else {
                locale = Locale.getDefault();
            }
            String language = locale != null ? locale.getLanguage() : "";
            if (locale == null || !"zh".equals(language)) {
                return language;
            }
            String string = locale.toString();
            if (locale.toString().length() >= 5) {
                string = string.substring(0, 5);
            }
            return Locale.SIMPLIFIED_CHINESE.toString().equals(string) ? "zh" : "zh-Hant";
        } catch (Throwable unused) {
            return "";
        }
    }
}
