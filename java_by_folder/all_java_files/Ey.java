package com.yandex.metrica.impl.ob;

import android.os.Handler;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ey {
    private final Dy a;
    private volatile Hy b;
    private volatile Gy c;
    private volatile Gy d;
    private volatile Handler e;

    public Ey() {
        this(new Dy());
    }

    public Gy a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = this.a.a();
                }
            }
        }
        return this.c;
    }

    public Hy b() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = this.a.b();
                }
            }
        }
        return this.b;
    }

    public Handler c() {
        if (this.e == null) {
            synchronized (this) {
                if (this.e == null) {
                    this.e = this.a.c();
                }
            }
        }
        return this.e;
    }

    public Gy d() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = this.a.d();
                }
            }
        }
        return this.d;
    }

    Ey(Dy dy) {
        this.a = dy;
    }
}
