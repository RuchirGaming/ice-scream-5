package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jc {
    private static final String a = null;
    private final Object b = new Object();
    private final SharedPreferences c;
    private String d;

    jc(Context context) {
        this.c = context.getSharedPreferences("YadPreferenceFile", 0);
    }

    final void a(String str) {
        synchronized (this.b) {
            this.d = str;
            this.c.edit().putString("YmadMauid", str).apply();
        }
    }

    final String a() {
        String str;
        synchronized (this.b) {
            if (this.d == null) {
                this.d = this.c.getString("YmadMauid", a);
            }
            str = this.d;
        }
        return str;
    }
}
