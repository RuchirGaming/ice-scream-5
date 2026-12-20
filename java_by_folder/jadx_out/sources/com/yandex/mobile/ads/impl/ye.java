package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ye {
    private static int a = 0;
    private static boolean b = true;

    public static void a(String str, String str2) {
        if (a == 0) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2) {
        if (a <= 1) {
            Log.i(str, str2);
        }
    }

    public static void c(String str, String str2) {
        if (a <= 2) {
            Log.w(str, str2);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        c(str, a(str2, th));
    }

    public static void d(String str, String str2) {
        if (a <= 3) {
            Log.e(str, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        d(str, a(str2, th));
    }

    private static String a(String str, Throwable th) {
        String strA = a(th);
        if (TextUtils.isEmpty(strA)) {
            return str;
        }
        return str + "\n  " + strA.replace("\n", "\n  ") + '\n';
    }

    private static String a(Throwable th) {
        boolean z;
        if (th == null) {
            return null;
        }
        Throwable cause = th;
        while (true) {
            if (cause == null) {
                z = false;
                break;
            }
            if (cause instanceof UnknownHostException) {
                z = true;
                break;
            }
            cause = cause.getCause();
        }
        if (z) {
            return "UnknownHostException (no network)";
        }
        if (!b) {
            return th.getMessage();
        }
        return Log.getStackTraceString(th).trim().replace("\t", "    ");
    }
}
