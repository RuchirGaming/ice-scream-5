package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.widget.webview.SSWebView;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class ag {
    private static ExecutorService a = Executors.newSingleThreadExecutor();
    private static af b = new af();
    private static String c = null;
    private static volatile String d = "";
    private static String e = null;
    private static String f = null;
    private static String g = null;
    private static HashSet<String> h = new HashSet<>(Arrays.asList("Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"));

    public static String a(int i) {
        switch (i) {
            case 1:
                return "embeded_ad_landingpage";
            case 2:
                return "banner_ad_landingpage";
            case 3:
                return "interaction_landingpage";
            case 4:
                return "splash_ad_landingpage";
            case 5:
                return "fullscreen_interstitial_ad";
            case 6:
                return "draw_ad_landingpage";
            case 7:
                return "rewarded_video_landingpage";
            default:
                return null;
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.i iVar, View view) {
    }

    public static String b(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i == 2) {
            return "interaction";
        }
        if (i == 3 || i == 4) {
            return "splash_ad";
        }
        if (i == 7) {
            return "rewarded_video";
        }
        if (i != 8) {
            return i != 9 ? "embeded_ad" : "draw_ad";
        }
        return "fullscreen_interstitial_ad";
    }

    public static Intent a(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static boolean b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean c(Context context, String str) {
        return (com.bytedance.sdk.openadsdk.core.g.b() == null || com.bytedance.sdk.openadsdk.core.g.b().a()) ? false : true;
    }

    public static boolean d(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(str)));
                if (!(context instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                c.a(context, intent, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static String a(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar == null) {
            return null;
        }
        try {
            return b(c(iVar.S()));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    public static int a(String str) {
        switch (str) {
            case "draw_ad":
                return 6;
            case "banner_ad":
                return 2;
            case "interaction":
                return 3;
            case "splash_ad":
            case "cache_splash_ad":
                return 4;
            case "fullscreen_interstitial_ad":
                return 5;
            case "rewarded_video":
                return 7;
            case "embeded_ad":
            default:
                return 1;
        }
    }

    public static JSONObject b(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static boolean b(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        return iVar != null && c(iVar.S()) == 9;
    }

    public static boolean c(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar != null) {
            return c(iVar.S()) == 3 || c(iVar.S()) == 4;
        }
        return false;
    }

    public static boolean d(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        return iVar != null && c(iVar.S()) == 7;
    }

    public static boolean e(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        return iVar != null && c(iVar.S()) == 8;
    }

    public static int c(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("ad_slot_type", 0);
        }
        return 0;
    }

    public static int d(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("rit", 0);
        }
        return 0;
    }

    public static long e(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optLong("uid", 0L);
        }
        return 0L;
    }

    public static int f(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optInt("ut", 0);
        }
        return 0;
    }

    public static double g(String str) {
        JSONObject jSONObjectB = b(str);
        if (jSONObjectB != null) {
            return jSONObjectB.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static String h(String str) {
        JSONObject jSONObjectB = b(str);
        return jSONObjectB != null ? jSONObjectB.optString("req_id", "") : "";
    }

    public static String f(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar == null || iVar.Q() == null || TextUtils.isEmpty(iVar.Q().a())) {
            return null;
        }
        return iVar.Q().a();
    }

    public static String a() {
        String strB;
        String str = "unKnow";
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_multi_ua_data", "android_system_ua", "unKnow");
            } else {
                strB = com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.n.a()).b("android_system_ua", "unKnow");
            }
            if (strB != null && !"unKnow".equals(strB)) {
                return strB;
            }
            FutureTask futureTask = new FutureTask(new a(2));
            a.execute(futureTask);
            str = (String) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
        }
        q.e("getUA", " getAndroidSystemUA userAgent" + str);
        return str;
    }

    public static String b() {
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        try {
            d = com.bytedance.sdk.openadsdk.core.g.a("sdk_local_web_ua", 86400000L);
            if (TextUtils.isEmpty(d)) {
                if (Build.VERSION.SDK_INT < 17) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        if (TextUtils.isEmpty(d)) {
                            d = new SSWebView(com.bytedance.sdk.openadsdk.core.n.a()).getSettings().getUserAgentString();
                        }
                    } else {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ag.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (TextUtils.isEmpty(ag.d)) {
                                        String unused = ag.d = new SSWebView(com.bytedance.sdk.openadsdk.core.n.a()).getSettings().getUserAgentString();
                                    }
                                } catch (Exception unused2) {
                                }
                            }
                        });
                    }
                } else if (TextUtils.isEmpty(d)) {
                    d = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.n.a());
                }
                com.bytedance.sdk.openadsdk.core.g.a("sdk_local_web_ua", d);
            }
        } catch (Exception unused) {
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String u() {
        try {
            String userAgentString = new WebView(com.bytedance.sdk.openadsdk.core.n.a()).getSettings().getUserAgentString();
            if (userAgentString != null && !"unKnow".equals(userAgentString)) {
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_ua_data", "webview_ua", userAgentString);
                } else {
                    com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.n.a()).a("webview_ua", userAgentString);
                }
            }
            return userAgentString;
        } catch (Throwable th) {
            q.e("getUA", "e:" + th.getMessage());
            return "unKnow";
        }
    }

    /* JADX INFO: compiled from: ToolUtils.java */
    public static class a implements Callable<String> {
        int a;

        a(int i) {
            this.a = 1;
            this.a = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public synchronized String call() throws Exception {
            String strC;
            strC = this.a == 1 ? c() : "unKnow";
            if (this.a == 2) {
                strC = b();
            }
            return strC;
        }

        private String b() {
            String property;
            Throwable th;
            try {
                property = System.getProperty("http.agent");
                if (property != null) {
                    try {
                        if (!"unKnow".equals(property)) {
                            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_multi_ua_data", "android_system_ua", property);
                            } else {
                                com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.n.a()).a("android_system_ua", property);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        q.e("getUA", "e:" + th.getMessage());
                    }
                }
            } catch (Throwable th3) {
                property = "unKnow";
                th = th3;
            }
            return property;
        }

        private synchronized String c() {
            final String[] strArr;
            strArr = new String[]{"unKnow"};
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ag.a.1
                @Override // java.lang.Runnable
                public void run() {
                    strArr[0] = ag.u();
                    q.b("getUA", "webview ua：" + strArr[0]);
                }
            });
            while ("unKnow".equals(strArr[0])) {
            }
            return strArr[0];
        }
    }

    public static String c() {
        return UUID.randomUUID().toString();
    }

    public static synchronized String d() {
        if (TextUtils.isEmpty(e) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                e = com.bytedance.sdk.openadsdk.core.n.a().getPackageName();
            } catch (Throwable th) {
                q.c("ToolUtils", "ToolUtils getPackageName throws exception :", th);
            }
        }
        return e;
    }

    public static synchronized String e() {
        if (TextUtils.isEmpty(f) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.n.a().getPackageManager().getPackageInfo(d(), 0);
                f = String.valueOf(packageInfo.versionCode);
                g = packageInfo.versionName;
            } catch (Throwable th) {
                q.c("ToolUtils", "ToolUtils getVersionCode throws exception :", th);
            }
        }
        return f;
    }

    public static synchronized String f() {
        if (TextUtils.isEmpty(g) && com.bytedance.sdk.openadsdk.core.n.a() != null) {
            try {
                PackageInfo packageInfo = com.bytedance.sdk.openadsdk.core.n.a().getPackageManager().getPackageInfo(d(), 0);
                f = String.valueOf(packageInfo.versionCode);
                g = packageInfo.versionName;
            } catch (Throwable th) {
                q.c("ToolUtils", "ToolUtils getVersionName throws exception :", th);
            }
        }
        return g;
    }

    public static String a(Context context) {
        String strB = com.bytedance.sdk.openadsdk.core.c.a(context).b("total_memory", (String) null);
        if (strB != null) {
            return strB;
        }
        String strE = e(context, "MemTotal");
        com.bytedance.sdk.openadsdk.core.c.a(context).a("total_memory", strE);
        return strE;
    }

    public static String b(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_memory", "0");
    }

    public static String e(Context context, String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String[] strArrSplit = line.split("\\s+");
                q.b("ToolUtils", "getTotalMemory = " + strArrSplit[1]);
                String str2 = strArrSplit[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    public static int g() {
        File[] fileArrListFiles;
        if (Build.VERSION.SDK_INT >= 17) {
            return Math.max(Runtime.getRuntime().availableProcessors(), 0);
        }
        try {
            File file = new File("/sys/devices/system/cpu/");
            if (!file.exists() || (fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.bytedance.sdk.openadsdk.utils.ag.2
                private Pattern a = Pattern.compile("^cpu[0-9]+$");

                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return this.a.matcher(str).matches();
                }
            })) == null) {
                return 0;
            }
            return Math.max(fileArrListFiles.length, 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int c(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("cpu_count", 0);
    }

    public static int d(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("cpu_max_frequency", 0);
    }

    public static int e(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("cpu_min_frequency", 0);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0061 A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #4 {Exception -> 0x0064, blocks: (B:22:0x005c, B:24:0x0061), top: B:44:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e A[Catch: Exception -> 0x0071, TRY_LEAVE, TryCatch #6 {Exception -> 0x0071, blocks: (B:28:0x0069, B:30:0x006e), top: B:48:0x0069 }] */
    public static int c(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        int i2;
        FileReader fileReader = null;
        BufferedReader bufferedReader2 = null;
        int i3 = 0;
        while (true) {
            i--;
            if (i < 0) {
                return i3;
            }
            try {
                FileReader fileReader2 = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(fileReader2);
                    try {
                        String line = bufferedReader3.readLine();
                        if (!TextUtils.isEmpty(line) && (i2 = Integer.parseInt(line)) > i3) {
                            i3 = i2;
                        }
                        try {
                            bufferedReader3.close();
                            fileReader2.close();
                        } catch (Exception unused) {
                        }
                        bufferedReader2 = bufferedReader3;
                        fileReader = fileReader2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader3;
                        fileReader = fileReader2;
                        try {
                            q.e("ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Exception unused2) {
                                    bufferedReader2 = bufferedReader;
                                }
                            } else if (fileReader != null) {
                                fileReader.close();
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (Throwable th3) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Exception unused3) {
                                    throw th3;
                                }
                            } else if (fileReader != null) {
                                fileReader.close();
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    BufferedReader bufferedReader4 = bufferedReader2;
                    th = th4;
                    fileReader = fileReader2;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th5) {
                bufferedReader = bufferedReader2;
                th = th5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[Catch: Exception -> 0x0067, TRY_LEAVE, TryCatch #2 {Exception -> 0x0067, blocks: (B:24:0x005f, B:26:0x0064), top: B:42:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[Catch: Exception -> 0x0074, TRY_LEAVE, TryCatch #5 {Exception -> 0x0074, blocks: (B:30:0x006c, B:32:0x0071), top: B:48:0x006c }] */
    public static int d(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        int i2;
        FileReader fileReader = null;
        BufferedReader bufferedReader2 = null;
        int i3 = 0;
        while (true) {
            i--;
            if (i < 0) {
                return i3;
            }
            try {
                FileReader fileReader2 = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_min_freq");
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(fileReader2);
                    try {
                        String line = bufferedReader3.readLine();
                        if (!TextUtils.isEmpty(line) && ((i2 = Integer.parseInt(line)) < i3 || i3 == 0)) {
                            i3 = i2;
                        }
                        try {
                            bufferedReader3.close();
                            fileReader2.close();
                        } catch (Exception unused) {
                        }
                        bufferedReader2 = bufferedReader3;
                        fileReader = fileReader2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader3;
                        fileReader = fileReader2;
                        try {
                            q.e("ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Exception unused2) {
                                    bufferedReader2 = bufferedReader;
                                }
                            } else if (fileReader != null) {
                                fileReader.close();
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (Throwable th3) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Exception unused3) {
                                    throw th3;
                                }
                            } else if (fileReader != null) {
                                fileReader.close();
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    BufferedReader bufferedReader4 = bufferedReader2;
                    th = th4;
                    fileReader = fileReader2;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th5) {
                bufferedReader = bufferedReader2;
                th = th5;
            }
        }
    }

    public static long f(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_internal_storage", 0L).longValue();
    }

    public static long h() {
        long blockSize;
        long blockCount;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            if (Build.VERSION.SDK_INT >= 18) {
                blockSize = statFs.getBlockSizeLong();
                blockCount = statFs.getBlockCountLong();
            } else {
                blockSize = statFs.getBlockSize();
                blockCount = statFs.getBlockCount();
            }
            return blockCount * blockSize;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long g(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("free_internal_storage", 0L).longValue();
    }

    public static long h(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("total_sdcard_storage", 0L).longValue();
    }

    public static long i() {
        try {
            if (!v()) {
                return 0L;
            }
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable unused) {
            return 0L;
        }
    }

    private static boolean v() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int i(Context context) {
        return com.bytedance.sdk.openadsdk.core.c.a(context).b("is_root", -1);
    }

    public static boolean j() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String i(String str) {
        String str2;
        String strM = com.bytedance.sdk.openadsdk.core.n.h().m();
        if (TextUtils.isEmpty(strM)) {
            int iO = o();
            if (iO == 1) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else if (iO == 2) {
                str2 = "https://pangolin16.sgsnssdk.com" + str;
            } else {
                str2 = "https://pangolin16.isnssdk.com" + str;
            }
            return af.b(str2);
        }
        String str3 = "https://" + strM + str;
        return af.a() ? af.b(str3) : str3;
    }

    public static String k() {
        String strN = com.bytedance.sdk.openadsdk.core.n.h().n();
        if (TextUtils.isEmpty(strN)) {
            return o() == 2 ? "https://log.sgsnssdk.com/service/2/app_log/" : "https://log-mva.isnssdk.com/service/2/app_log/";
        }
        if (strN.startsWith("http")) {
            return strN;
        }
        return "https://" + strN;
    }

    public static String l() {
        return String.format("https://%s", "log.byteoversea.com/service/2/app_log_test/");
    }

    public static String m() {
        int iO = o();
        return (iO == 1 || iO == 2) ? "https://sf-tb-sg.ibytedtos.com/obj/ad-pattern-sg/renderer/package_sg.json" : "https://sf16-muse-va.ibytedtos.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    public static String n() {
        try {
            return TimeZone.getDefault().getID();
        } catch (Exception e2) {
            q.e("ToolUtils", e2.toString());
            return "";
        }
    }

    public static int o() {
        try {
            String id = TimeZone.getDefault().getID();
            if (h.contains(id)) {
                return 2;
            }
            if (id != null && id.startsWith("Asia/")) {
                return 2;
            }
            if (id == null || !id.startsWith("Europe/")) {
                return (id == null || !id.startsWith("America/")) ? 3 : 5;
            }
            return 4;
        } catch (Throwable th) {
            q.e("ToolUtils", th.toString());
            return 0;
        }
    }

    public static boolean p() {
        String strR = com.bytedance.sdk.openadsdk.core.n.h().r();
        q.b("isGDPRTimeZone", "isGDPRTimeZone-》dc:" + strR);
        if (TextUtils.isEmpty(strR)) {
            try {
                String id = TimeZone.getDefault().getID();
                q.b("isGDPRTimeZone", "isGDPRTimeZone-》isGDPRTimeZone:id:" + id);
                if (id != null && !id.startsWith("Europe/")) {
                    return false;
                }
            } catch (Exception e2) {
                q.e("ToolUtils", "can ignore msg : " + e2.toString());
            }
        } else if ("CN".equalsIgnoreCase(strR) || "SG".equalsIgnoreCase(strR)) {
            return false;
        }
        return true;
    }

    public static String j(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage() + "_" + locale.getCountry();
        } catch (Exception e2) {
            q.e("ToolUtils", e2.toString());
            return "";
        }
    }

    public static String k(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Exception e2) {
            q.e("ToolUtils", e2.toString());
            return "";
        }
    }

    public static int q() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static String r() {
        int i = -q();
        if (i >= 0) {
            return "Etc/GMT+" + i;
        }
        return "Etc/GMT" + i;
    }

    public static Map<String, Object> a(boolean z, com.bytedance.sdk.openadsdk.core.e.i iVar, long j, long j2, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", iVar.P());
        map.put("load_time", Long.valueOf(j));
        com.bytedance.sdk.openadsdk.core.e.o oVarB = iVar.B();
        if (oVarB != null) {
            map.put("video_size", Long.valueOf(oVarB.d()));
            map.put("video_resolution", oVarB.f());
        }
        if (!z) {
            map.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put("error_message", str);
        }
        return map;
    }

    public static Map<String, Object> a(long j, com.bytedance.sdk.openadsdk.core.e.i iVar, com.bytedance.sdk.openadsdk.core.video.d.d dVar) {
        HashMap map = new HashMap();
        map.put("video_start_duration", Long.valueOf(j));
        if (iVar != null) {
            if (!TextUtils.isEmpty(iVar.P())) {
                map.put("creative_id", iVar.P());
            }
            com.bytedance.sdk.openadsdk.core.e.o oVarB = iVar.B();
            if (oVarB != null) {
                map.put("video_resolution", oVarB.f());
                map.put("video_size", Long.valueOf(oVarB.d()));
            }
        }
        a(map, dVar);
        return map;
    }

    public static Map<String, Object> a(com.bytedance.sdk.openadsdk.core.e.i iVar, int i, int i2, com.bytedance.sdk.openadsdk.core.video.d.d dVar) {
        HashMap map = new HashMap();
        map.put("creative_id", iVar.P());
        map.put("error_code", Integer.valueOf(i));
        map.put("extra_error_code", Integer.valueOf(i2));
        com.bytedance.sdk.openadsdk.core.e.o oVarB = iVar.B();
        if (oVarB != null) {
            map.put("video_size", Long.valueOf(oVarB.d()));
            map.put("video_resolution", oVarB.f());
        }
        a(map, dVar);
        return map;
    }

    public static Map<String, Object> a(com.bytedance.sdk.openadsdk.core.e.i iVar, long j, com.bytedance.sdk.openadsdk.core.video.d.d dVar) {
        if (iVar == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        map.put("creative_id", iVar.P());
        map.put("buffers_time", Long.valueOf(j));
        com.bytedance.sdk.openadsdk.core.e.o oVarB = iVar.B();
        if (oVarB != null) {
            map.put("video_size", Long.valueOf(oVarB.d()));
            map.put("video_resolution", oVarB.f());
        }
        a(map, dVar);
        return map;
    }

    private static void a(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.video.d.d dVar) {
        if (map.containsKey("video_resolution") || dVar == null) {
            return;
        }
        try {
            if (dVar.a() != null) {
                map.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(dVar.a().getVideoWidth()), Integer.valueOf(dVar.a().getVideoHeight())));
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean j(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int a(com.bytedance.sdk.openadsdk.core.video.nativevideo.c cVar, boolean z) {
        if (cVar == null || cVar.u() == null || !cVar.u().g()) {
            return 3;
        }
        return !z ? 1 : 0;
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.i iVar, String str) {
        if (iVar != null) {
            try {
                String strG = iVar.G();
                if (TextUtils.isEmpty(strG) && iVar.R() != null && iVar.R().c() == 1 && !TextUtils.isEmpty(iVar.R().b())) {
                    strG = iVar.R().b();
                }
                String str2 = strG;
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.y.a(com.bytedance.sdk.openadsdk.core.n.a(), str2, iVar, a(str), str, false);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean g(com.bytedance.sdk.openadsdk.core.e.i iVar) {
        if (iVar == null) {
            return true;
        }
        int iC = com.bytedance.sdk.openadsdk.core.n.h().c(d(iVar.S()));
        if (iC == 1) {
            return t.d(com.bytedance.sdk.openadsdk.core.n.a());
        }
        if (iC == 2) {
            return t.e(com.bytedance.sdk.openadsdk.core.n.a()) || t.d(com.bytedance.sdk.openadsdk.core.n.a()) || t.f(com.bytedance.sdk.openadsdk.core.n.a());
        }
        if (iC != 3) {
            return iC != 5 || t.d(com.bytedance.sdk.openadsdk.core.n.a()) || t.f(com.bytedance.sdk.openadsdk.core.n.a());
        }
        return false;
    }

    public static void a(JSONObject jSONObject, boolean z) {
        String strA;
        if (!af.a() || (strA = af.a("testGps.txt")) == null) {
            return;
        }
        try {
            String[] strArrSplit = strA.split(",");
            if (strArrSplit.length >= 2 && k(strArrSplit[1]) && k(strArrSplit[0])) {
                if (z) {
                    a(jSONObject, Float.valueOf(Float.parseFloat(strArrSplit[0])), Float.valueOf(Float.parseFloat(strArrSplit[1])));
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    a(jSONObject2, Float.valueOf(Float.parseFloat(strArrSplit[0])), Float.valueOf(Float.parseFloat(strArrSplit[1])));
                    jSONObject.put("geo", jSONObject2);
                }
            }
        } catch (JSONException unused) {
        }
    }

    public static void a(JSONObject jSONObject, Float f2, Float f3) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(com.bytedance.sdk.openadsdk.c.a.a("w0yrwBEUr1ini9hm/p022A==", com.bytedance.sdk.openadsdk.core.a.a()), f3);
            jSONObject.put(com.bytedance.sdk.openadsdk.c.a.a("LeHrqxcsm457V3n1/LcJVw==", com.bytedance.sdk.openadsdk.core.a.a()), f2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[+-]?([0-9]|([1-9][0-9]*))(\\.[0-9]+)?").matcher(str).matches();
    }

    public static boolean l(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("params context is null");
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder();
        sb.append("can query all package = ");
        sb.append(!z);
        q.c("ToolUtils", sb.toString());
        return !z;
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }
}
