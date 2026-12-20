package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RomUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class z {
    public static boolean a = false;
    public static boolean b = false;
    private static final CharSequence c = "sony";
    private static final CharSequence d = "amigo";
    private static final CharSequence e = "funtouch";
    private static String f = null;
    private static int g = Integer.MAX_VALUE;

    public static String a() {
        if (!TextUtils.isEmpty(f)) {
            return f;
        }
        String strA = com.bytedance.sdk.openadsdk.core.g.a("sdk_local_rom_info", 604800000L);
        f = strA;
        if (TextUtils.isEmpty(strA)) {
            String strU = u();
            f = strU;
            com.bytedance.sdk.openadsdk.core.g.a("sdk_local_rom_info", strU);
        }
        return f;
    }

    private static String u() {
        if (o()) {
            return p();
        }
        if (e()) {
            return l();
        }
        if (b()) {
            return q();
        }
        if (r()) {
            return s();
        }
        String strM = m();
        if (!TextUtils.isEmpty(strM)) {
            return strM;
        }
        if (g()) {
            return f();
        }
        if (h()) {
            return i();
        }
        if (d()) {
            return c();
        }
        String strJ = j();
        return !TextUtils.isEmpty(strJ) ? strJ : Build.DISPLAY;
    }

    public static boolean b() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String c() {
        return d("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean d() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean e() {
        if (!b) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    a = true;
                    b = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            b = true;
        }
        return a;
    }

    public static String f() {
        return d("ro.vivo.os.build.display.id") + "_" + d("ro.vivo.product.version");
    }

    public static boolean g() {
        String strD = d("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strD) && strD.toLowerCase().contains(e);
    }

    public static boolean h() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(d);
    }

    public static String i() {
        return Build.DISPLAY + "_" + d("ro.gn.sv.version");
    }

    public static String j() {
        if (!k()) {
            return "";
        }
        return "eui_" + d("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(d("ro.letv.release.version"));
    }

    public static String l() {
        if (!e()) {
            return "";
        }
        return "miui_" + d("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String m() {
        String strN = n();
        if (strN == null || !strN.toLowerCase().contains("emotionui")) {
            return "";
        }
        return strN + "_" + Build.DISPLAY;
    }

    public static String n() {
        return d("ro.build.version.emui");
    }

    public static boolean o() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String p() {
        if (o()) {
            try {
                return "smartisan_" + d("ro.smartisan.version");
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String q() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean r() {
        if (g == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strL = ag.l("kllk");
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains(strL)) {
                g = 1;
            } else {
                g = 0;
            }
        }
        return g == 1;
    }

    public static String s() {
        if (!r()) {
            return "";
        }
        return "coloros_" + d(ag.l("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static boolean t() {
        try {
            return (!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.toLowerCase().startsWith("huawei")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith("huawei"));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = n();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop " + str);
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                            bufferedReader.close();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                q.c("ToolUtils", "Unable to read sysprop " + str, th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        q.c("ToolUtils", "Exception while closing InputStream", e2);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (IllegalThreadStateException unused4) {
                bufferedReader = null;
            }
        } catch (IOException e3) {
            q.c("ToolUtils", "Exception while closing InputStream", e3);
        }
        return line;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String d(String str) {
        String strV;
        try {
            strV = v();
            try {
                if (TextUtils.isEmpty(strV)) {
                    final com.bytedance.sdk.openadsdk.l.f fVar = new com.bytedance.sdk.openadsdk.l.f(new a(str), 5, 2);
                    com.bytedance.sdk.openadsdk.l.e.a(new com.bytedance.sdk.openadsdk.l.g("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.z.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fVar.run();
                        }
                    });
                    strV = (String) fVar.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            strV = "";
        }
        return strV == null ? "" : strV;
    }

    /* JADX INFO: compiled from: RomUtils.java */
    public static class a implements Callable<String> {
        private String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strC = z.c(this.a);
            q.b("RomUtils", "property:" + strC + ",getSystemProperty use time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (!TextUtils.isEmpty(strC)) {
                try {
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        q.d("RomUtils", "SPMultiHelper-getPropertyFromSPMultiHelper:" + strC);
                        com.bytedance.sdk.openadsdk.multipro.d.a.a("rom_info", "rom_property_info", strC);
                    } else {
                        q.d("RomUtils", "SP-getPropertyFromSP:" + strC);
                        aa.a("rom_info", com.bytedance.sdk.openadsdk.core.n.a()).a("rom_property_info", strC);
                    }
                } catch (Throwable unused) {
                }
            }
            return strC;
        }
    }

    private static String v() {
        try {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                String strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("rom_info", "rom_property_info", "");
                q.c("RomUtils", "get Property From SPMultiHelper..." + strB);
                return strB;
            }
            String strB2 = aa.a("rom_info", com.bytedance.sdk.openadsdk.core.n.a()).b("rom_property_info", "");
            q.c("RomUtils", "get Property From SP...=" + strB2);
            return strB2;
        } catch (Throwable unused) {
            return "";
        }
    }
}
