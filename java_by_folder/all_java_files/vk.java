package com.yandex.mobile.ads.impl;

import android.text.Layout;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class vk {
    private int f;
    private int h;
    private float o;
    private String a = "";
    private String b = "";
    private List<String> c = Collections.emptyList();
    private String d = "";
    private String e = null;
    private boolean g = false;
    private boolean i = false;
    private int j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private Layout.Alignment p = null;

    public final void a(String str) {
        this.a = str;
    }

    public final void b(String str) {
        this.b = str;
    }

    public final void a(String[] strArr) {
        this.c = Arrays.asList(strArr);
    }

    public final void c(String str) {
        this.d = str;
    }

    public final int a(String str, String str2, String[] strArr, String str3) {
        if (this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iA = a(a(a(0, this.a, str, 1073741824), this.b, str2, 2), this.d, str3, 4);
        if (iA == -1 || !Arrays.asList(strArr).containsAll(this.c)) {
            return 0;
        }
        return iA + (this.c.size() * 4);
    }

    public final int a() {
        if (this.l == -1 && this.m == -1) {
            return -1;
        }
        return (this.l == 1 ? 1 : 0) | (this.m == 1 ? 2 : 0);
    }

    public final boolean b() {
        return this.j == 1;
    }

    public final boolean c() {
        return this.k == 1;
    }

    public final vk d() {
        this.k = 1;
        return this;
    }

    public final vk e() {
        this.l = 1;
        return this;
    }

    public final vk f() {
        this.m = 1;
        return this;
    }

    public final String g() {
        return this.e;
    }

    public final vk d(String str) {
        this.e = yw.d(str);
        return this;
    }

    public final int h() {
        if (!this.g) {
            throw new IllegalStateException("Font color not defined");
        }
        return this.f;
    }

    public final vk a(int i) {
        this.f = i;
        this.g = true;
        return this;
    }

    public final boolean i() {
        return this.g;
    }

    public final int j() {
        if (!this.i) {
            throw new IllegalStateException("Background color not defined.");
        }
        return this.h;
    }

    public final vk b(int i) {
        this.h = i;
        this.i = true;
        return this;
    }

    public final boolean k() {
        return this.i;
    }

    public final Layout.Alignment l() {
        return this.p;
    }

    public final int m() {
        return this.n;
    }

    public final float n() {
        return this.o;
    }

    private static int a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
