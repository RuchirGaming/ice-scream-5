package com.yandex.mobile.ads.impl;

import android.os.Handler;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class lo {
    private final b a;
    private final a b;
    private final lv c;
    private int d;
    private Object e;
    private Handler f;
    private int g;
    private long h = C.TIME_UNSET;
    private boolean i = true;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    public interface a {
        void a(lo loVar);
    }

    public interface b {
        void a(int i, Object obj) throws kz;
    }

    public lo(a aVar, b bVar, lv lvVar, int i, Handler handler) {
        this.b = aVar;
        this.a = bVar;
        this.c = lvVar;
        this.f = handler;
        this.g = i;
    }

    public final lv a() {
        return this.c;
    }

    public final b b() {
        return this.a;
    }

    public final lo a(int i) {
        xu.b(!this.j);
        this.d = i;
        return this;
    }

    public final int c() {
        return this.d;
    }

    public final lo a(Object obj) {
        xu.b(!this.j);
        this.e = obj;
        return this;
    }

    public final Object d() {
        return this.e;
    }

    public final Handler e() {
        return this.f;
    }

    public final long f() {
        return this.h;
    }

    public final int g() {
        return this.g;
    }

    public final boolean h() {
        return this.i;
    }

    public final lo i() {
        xu.b(!this.j);
        if (this.h == C.TIME_UNSET) {
            xu.a(this.i);
        }
        this.j = true;
        this.b.a(this);
        return this;
    }

    public final synchronized boolean j() {
        return this.m;
    }

    public final synchronized boolean k() throws InterruptedException {
        xu.b(this.j);
        xu.b(this.f.getLooper().getThread() != Thread.currentThread());
        while (!this.l) {
            wait();
        }
        return this.k;
    }

    public final synchronized void a(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }
}
