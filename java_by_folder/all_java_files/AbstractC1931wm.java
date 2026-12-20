package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.wm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1931wm {
    protected final Mj a;
    protected final C1802rn b;
    protected final C1661mc c;
    private final Qm d;
    private final C1853tm e;
    private final C1879um f;

    public AbstractC1931wm(C1802rn c1802rn, Mj mj, C1661mc c1661mc) {
        this.b = c1802rn;
        this.a = mj;
        this.c = c1661mc;
        Qm qmA = a();
        this.d = qmA;
        this.e = new C1853tm(qmA, c());
        this.f = new C1879um(this.b.a.b);
    }

    private Ln a(Fn fn) {
        C2009zm c2009zm = this.b.a;
        Context context = c2009zm.a;
        Looper looper = c2009zm.b.getLooper();
        C1802rn c1802rn = this.b;
        return new Ln(context, looper, c1802rn.c, fn, a(c1802rn.a.c), b());
    }

    protected abstract Qm a();

    protected abstract InterfaceC1752po a(C1726oo c1726oo);

    protected abstract String b();

    protected abstract String c();

    public C1880un<Em> a(Fn fn, Em em) {
        return new C1880un<>(a(fn), this.e, new C1905vm(this.d), this.f, em);
    }
}
