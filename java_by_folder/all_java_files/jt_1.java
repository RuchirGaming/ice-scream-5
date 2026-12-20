package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jt {
    private final Context a;
    private final String b;
    private final km c = new km();

    jt(Context context, String str) {
        this.a = context.getApplicationContext();
        this.b = str;
    }

    final jq a() {
        Object objA;
        Class<?> clsA = km.a(this.b);
        if (clsA == null || (objA = km.a(clsA, "getFusedLocationProviderClient", this.a)) == null) {
            return null;
        }
        return new jq(objA);
    }
}
