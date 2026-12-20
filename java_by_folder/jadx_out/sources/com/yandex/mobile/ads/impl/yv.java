package com.yandex.mobile.ads.impl;

import android.os.Trace;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class yv {
    public static void a(String str) {
        if (yw.a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void a() {
        if (yw.a >= 18) {
            Trace.endSection();
        }
    }
}
