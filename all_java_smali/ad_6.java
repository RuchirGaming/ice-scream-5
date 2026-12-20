package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: compiled from: TTCrashHandler.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class ad implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler a = Thread.getDefaultUncaughtExceptionHandler();
    private String b;

    public static ad a() {
        return new ad();
    }

    private ad() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        b();
    }

    private void b() {
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (contextA == null) {
            return;
        }
        try {
            File file = new File(contextA.getFilesDir(), "TTCache");
            file.mkdirs();
            this.b = file.getPath();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean zContains = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            a(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0116 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x010e A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void a(Thread thread, Throwable th) {
        FileOutputStream fileOutputStream;
        int i;
        boolean z;
        FileInputStream fileInputStream = null;
        fileOutputStream = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        try {
            if (TextUtils.isEmpty(this.b)) {
                b();
            }
            if (TextUtils.isEmpty(this.b)) {
                return;
            }
            File file = new File(this.b, "tt_crash_count.properties");
            boolean z2 = true;
            if (file.exists() && file.isFile() && file.canRead()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream3 = new FileInputStream(file);
                try {
                    properties.load(fileInputStream3);
                    String property = properties.getProperty("crash_count", "0");
                    String property2 = properties.getProperty("crash_last_time", "0");
                    int iIntValue = Integer.valueOf(property).intValue();
                    long jLongValue = Long.valueOf(property2).longValue();
                    int i2 = 0;
                    if (System.currentTimeMillis() - jLongValue < 300000) {
                        i = iIntValue + 1;
                        z = false;
                    } else {
                        i = 1;
                        z = true;
                    }
                    if (i < 3) {
                        z2 = false;
                    }
                    if (!z2) {
                        i2 = i;
                    }
                    q.e("TTCrashHandler", "==" + i2 + ", " + z2 + ", " + z);
                    if (z2) {
                        try {
                            file.delete();
                        } catch (Throwable unused) {
                        }
                    } else {
                        properties.setProperty("crash_count", String.valueOf(i2));
                        if (z) {
                            properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                        }
                        fileOutputStream = new FileOutputStream(file);
                        try {
                            properties.store(fileOutputStream, "tt_crash_info");
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            q.c("TTCrashHandler", "crash count error", th);
                        }
                    }
                    if (z2) {
                        c();
                    }
                    fileOutputStream = fileOutputStream2;
                    fileInputStream2 = fileInputStream3;
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    if (fileOutputStream == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream2;
                }
            } else {
                Properties properties2 = new Properties();
                properties2.setProperty("crash_count", String.valueOf(1));
                properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                fileOutputStream = new FileOutputStream(file);
                try {
                    properties2.store(fileOutputStream, "tt_crash_info");
                    q.e("TTCrashHandler", "==first");
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    if (fileOutputStream == null) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    try {
                        q.c("TTCrashHandler", "crash count error", th);
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    private void c() {
        try {
            Method methodA = ae.a("com.bytedance.sdk.openadsdk.TTC2Proxy", "a", Context.class);
            if (methodA != null) {
                methodA.invoke(null, com.bytedance.sdk.openadsdk.core.n.a());
            }
        } catch (Throwable unused) {
        }
        try {
            Method methodA2 = ae.a("com.bytedance.sdk.openadsdk.TTC3Proxy", "a", Context.class);
            if (methodA2 != null) {
                methodA2.invoke(null, com.bytedance.sdk.openadsdk.core.n.a());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.h.c.a();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b();
        } catch (Throwable unused4) {
        }
        try {
            String strB = com.bytedance.sdk.adnet.a.b(com.bytedance.sdk.openadsdk.core.n.a());
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            File file = new File(strB);
            if (file.exists()) {
                k.c(file);
            }
        } catch (Throwable unused5) {
        }
    }
}
