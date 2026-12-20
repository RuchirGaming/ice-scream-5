package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SdkContext.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gu {
    private static Context b;
    private static final String a = gu.class.getSimpleName();
    private static String c = "";
    private static String d = null;
    private static String e = null;
    private static AtomicBoolean f = new AtomicBoolean();
    private static boolean g = false;
    private static final ExecutorService h = Executors.newSingleThreadExecutor(new gz(a));

    public static void a(Runnable runnable) {
        h.submit(runnable);
    }

    private static void e(Context context) {
        a(context.getApplicationContext());
        f.set(true);
        if (Build.VERSION.SDK_INT >= 17 || c != null) {
            return;
        }
        try {
            c = new WebView(context).getSettings().getUserAgentString();
        } catch (Exception unused) {
            a((Context) null);
        }
    }

    public static void a(Context context, String str) {
        e(context);
        d = str;
    }

    public static void b(Context context, String str) {
        e(context);
        e = str;
    }

    public static boolean a() {
        return b != null;
    }

    public static boolean b() {
        return (b == null || d == null) ? false : true;
    }

    public static Context c() {
        return b;
    }

    public static Application d() {
        Context context = b;
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public static void a(Context context) {
        b = context;
    }

    public static void a(boolean z) {
        g = z;
    }

    public static boolean e() {
        return g;
    }

    public static String f() {
        String str = d;
        return str == null ? e : str;
    }

    public static String g() {
        return d;
    }

    public static String h() {
        return e;
    }

    public static String i() {
        if (TextUtils.isEmpty(c) && Build.VERSION.SDK_INT >= 17) {
            c = f(b);
        }
        return c;
    }

    public static boolean j() {
        return f.get();
    }

    public static void b(boolean z) {
        f.set(z);
    }

    public static File b(Context context) {
        return new File(context.getFilesDir(), "im_cached_content");
    }

    public static File c(Context context) {
        return new File(context.getFilesDir(), "as_cached_content");
    }

    public static void a(File file, String str) {
        if (str != null && str.trim().length() != 0) {
            hz.a(new File(file, str));
        } else {
            hz.a(file);
        }
    }

    public static void k() {
        Context contextC = c();
        if (contextC != null) {
            File fileB = b(contextC);
            if (fileB.mkdir()) {
                return;
            }
            fileB.isDirectory();
        }
    }

    public static void l() {
        Context contextC = c();
        if (contextC != null) {
            File fileC = c(contextC);
            if (fileC.mkdir()) {
                return;
            }
            fileC.isDirectory();
        }
    }

    private static String f(Context context) {
        try {
            return g(context);
        } catch (be e2) {
            fq.a().a(new gq(e2));
            try {
                String property = System.getProperty("http.agent");
                return property == null ? "" : property;
            } catch (Exception e3) {
                fq.a().a(new gq(e3));
                return "";
            }
        }
    }

    private static String g(Context context) throws be {
        try {
            return WebSettings.getDefaultUserAgent(context.getApplicationContext());
        } catch (Exception e2) {
            throw new be(e2.getMessage());
        }
    }

    public static boolean c(Context context, String str) {
        if (context == null || str == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT < 23) {
            return packageManager.checkPermission(str, packageManager.getNameForUid(Binder.getCallingUid())) == 0;
        }
        return d(context, str);
    }

    private static boolean d(Context context, String str) {
        if (context != null && str != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                if (packageInfo.requestedPermissions != null) {
                    for (String str2 : packageInfo.requestedPermissions) {
                        if (str2.equals(str)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void a(Context context, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static void a(Context context, Intent intent) {
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static File a(String str) {
        k();
        File fileB = b(c());
        int length = str.length() / 2;
        return new File(fileB, String.valueOf(str.substring(0, length).hashCode() & Integer.MAX_VALUE) + String.valueOf(str.substring(length).hashCode() & Integer.MAX_VALUE));
    }

    public static void b(String str) {
        if (c() != null) {
            gp.a(c(), "coppa_store").a("im_accid", str);
        }
    }

    public static String m() {
        if (c() != null) {
            return gp.a(c(), "coppa_store").b("im_accid");
        }
        return null;
    }

    public static void d(Context context) {
        try {
            File file = new File(context.getCacheDir(), "im_cached_content");
            if (file.exists()) {
                hz.a(file);
            }
        } catch (Exception unused) {
        }
    }
}
