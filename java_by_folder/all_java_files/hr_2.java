package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hr {
    private int a = 1;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    public final void a(String str) {
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final synchronized String b() {
        return this.c;
    }

    public final synchronized void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.c = str;
        }
    }

    public final String c() {
        return this.d;
    }

    public final void c(String str) {
        this.d = str;
    }

    public final String d() {
        return this.e;
    }

    public final void d(String str) {
        this.e = str;
    }

    public final String e() {
        return this.f;
    }

    public final void e(String str) {
        this.f = str;
    }

    public final void a(int i) {
        this.a = i;
    }

    public final int f() {
        return this.a;
    }
}
