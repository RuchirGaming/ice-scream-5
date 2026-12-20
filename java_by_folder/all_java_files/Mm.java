package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Mm {
    private final Mj a;
    private final C1802rn b;
    private final Qm c;
    private final Im d;
    private final Gm e;
    private final Km f;

    public Mm(C1802rn c1802rn, Mj mj, Fn fn) {
        this.b = c1802rn;
        this.a = mj;
        Qm qmB = b();
        this.c = qmB;
        this.e = a(qmB);
        this.d = a();
        this.f = a(fn);
    }

    private Qm b() {
        return new Lm(this);
    }

    private Im a() {
        return new Im(this.b.a.b);
    }

    private C1905vm b(Qm qm) {
        return new C1905vm(qm);
    }

    private Gm a(Qm qm) {
        return new Gm(qm);
    }

    private Km a(Fn fn) {
        C2009zm c2009zm = this.b.a;
        return new Km(c2009zm.a, fn, c2009zm.b, c2009zm.c);
    }

    public C1880un<Jm> a(Jm jm) {
        return new C1880un<>(this.f, this.e, b(this.c), this.d, jm);
    }
}
