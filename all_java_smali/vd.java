package com.yandex.mobile.ads.impl;

import android.text.Layout;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class vd {
    private String a;
    private int b;
    private boolean c;
    private int d;
    private boolean e;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private int j = -1;
    private float k;
    private String l;
    private vd m;
    private Layout.Alignment n;

    public final int a() {
        if (this.h == -1 && this.i == -1) {
            return -1;
        }
        return (this.h == 1 ? 1 : 0) | (this.i == 1 ? 2 : 0);
    }

    public final boolean b() {
        return this.f == 1;
    }

    public final vd a(boolean z) {
        xu.b(this.m == null);
        this.f = z ? 1 : 0;
        return this;
    }

    public final boolean c() {
        return this.g == 1;
    }

    public final vd b(boolean z) {
        xu.b(this.m == null);
        this.g = z ? 1 : 0;
        return this;
    }

    public final vd c(boolean z) {
        xu.b(this.m == null);
        this.h = z ? 1 : 0;
        return this;
    }

    public final vd d(boolean z) {
        xu.b(this.m == null);
        this.i = z ? 1 : 0;
        return this;
    }

    public final String d() {
        return this.a;
    }

    public final vd a(String str) {
        xu.b(this.m == null);
        this.a = str;
        return this;
    }

    public final int e() {
        if (!this.c) {
            throw new IllegalStateException("Font color has not been defined.");
        }
        return this.b;
    }

    public final vd a(int i) {
        xu.b(this.m == null);
        this.b = i;
        this.c = true;
        return this;
    }

    public final boolean f() {
        return this.c;
    }

    public final int g() {
        if (!this.e) {
            throw new IllegalStateException("Background color has not been defined.");
        }
        return this.d;
    }

    public final vd b(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    public final boolean h() {
        return this.e;
    }

    public final vd b(String str) {
        this.l = str;
        return this;
    }

    public final String i() {
        return this.l;
    }

    public final Layout.Alignment j() {
        return this.n;
    }

    public final vd a(Layout.Alignment alignment) {
        this.n = alignment;
        return this;
    }

    public final vd a(float f) {
        this.k = f;
        return this;
    }

    public final vd c(int i) {
        this.j = i;
        return this;
    }

    public final int k() {
        return this.j;
    }

    public final float l() {
        return this.k;
    }

    public final vd a(vd vdVar) {
        if (vdVar != null) {
            if (!this.c && vdVar.c) {
                a(vdVar.b);
            }
            if (this.h == -1) {
                this.h = vdVar.h;
            }
            if (this.i == -1) {
                this.i = vdVar.i;
            }
            if (this.a == null) {
                this.a = vdVar.a;
            }
            if (this.f == -1) {
                this.f = vdVar.f;
            }
            if (this.g == -1) {
                this.g = vdVar.g;
            }
            if (this.n == null) {
                this.n = vdVar.n;
            }
            if (this.j == -1) {
                this.j = vdVar.j;
                this.k = vdVar.k;
            }
            if (!this.e && vdVar.e) {
                b(vdVar.d);
            }
        }
        return this;
    }
}
