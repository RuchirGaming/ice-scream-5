package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Bn {
    protected final C1802rn a;
    private final C1661mc b;
    private final C1984yn c;

    public Bn(C1802rn c1802rn) {
        this(c1802rn, new C1661mc());
    }

    private C1984yn a() {
        return new C1984yn();
    }

    private C2010zn b() {
        return new C2010zn();
    }

    private An c() {
        return new An();
    }

    Bn(C1802rn c1802rn, C1661mc c1661mc) {
        this.a = c1802rn;
        this.b = c1661mc;
        this.c = a();
    }

    private Ln a(Fn fn) {
        C2009zm c2009zm = this.a.a;
        Context context = c2009zm.a;
        Looper looper = c2009zm.b.getLooper();
        C1802rn c1802rn = this.a;
        return new Ln(context, looper, c1802rn.c, fn, this.b.c(c1802rn.a.c), "passive");
    }

    public C1880un<Em> a(Fn fn, Em em) {
        return new C1880un<>(a(fn), this.c, c(), b(), em);
    }
}
