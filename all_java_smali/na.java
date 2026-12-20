package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class na {
    private int a;

    public void a() {
        this.a = 0;
    }

    public final boolean f_() {
        return c(Integer.MIN_VALUE);
    }

    public final boolean c() {
        return c(4);
    }

    public final boolean d() {
        return c(1);
    }

    public final boolean e() {
        return c(268435456);
    }

    public final void a_(int i) {
        this.a = i;
    }

    public final void b(int i) {
        this.a = i | this.a;
    }

    public final void f() {
        this.a &= Integer.MAX_VALUE;
    }

    protected final boolean c(int i) {
        return (this.a & i) == i;
    }
}
