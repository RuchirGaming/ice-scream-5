package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ii {
    ii() {
    }

    static boolean a(ih ihVar) {
        return a(ihVar.c()) && a(ihVar.a()) && a(ihVar.b());
    }

    private static boolean a(String str) {
        return !TextUtils.isEmpty(str);
    }
}
