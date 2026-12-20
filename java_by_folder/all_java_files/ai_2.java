package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ai {
    private final Context a;
    private final hg b;

    public ai(Context context, hg hgVar) {
        this.a = context;
        this.b = hgVar;
    }

    public final u a() {
        u uVarB = b();
        if (uVarB == null) {
            uVarB = this.b.b() == null ? y.q : null;
        }
        if (uVarB == null) {
            return !fc.b(this.a) ? y.b : null;
        }
        return uVarB;
    }

    public final u b() {
        u uVarF = f();
        if (uVarF == null) {
            uVarF = e();
        }
        if (uVarF == null) {
            uVarF = c();
        }
        return uVarF == null ? d() : uVarF;
    }

    private u c() {
        if (!this.b.i()) {
            return y.p;
        }
        return null;
    }

    private u d() {
        if (this.b.c() == null) {
            return y.n;
        }
        return null;
    }

    private u e() {
        try {
            fg.a().a(this.a);
            return null;
        } catch (fg.a e) {
            return y.a(e.getMessage());
        }
    }

    private static u f() {
        if (!fg.b()) {
            return y.s;
        }
        if (aw.a()) {
            return null;
        }
        return y.r;
    }
}
