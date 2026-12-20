package com.yandex.mobile.ads.impl;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class kq extends kp {
    private static boolean a;

    public static void a(boolean z) {
        a = z;
    }

    public static void a(String str, Object... objArr) {
        if (a) {
            Log.i("Yandex Mobile Ads", String.format(Locale.US, str, objArr));
        }
    }

    public static void b(String str, Object... objArr) {
        if (a) {
            Log.w("Yandex Mobile Ads", String.format(Locale.US, str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (a) {
            Log.e("Yandex Mobile Ads", String.format(Locale.US, str, objArr));
        }
    }
}
