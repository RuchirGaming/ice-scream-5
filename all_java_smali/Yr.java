package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yr {
    private final Pr a;
    private final Wr.a b;
    private final Or c;
    private final Nr d;

    public Yr(Pr pr, Wr.a aVar, Or or, Nr nr) {
        this.a = pr;
        this.b = aVar;
        this.c = or;
        this.d = nr;
    }

    public void a(Xr xr, Rr rr) {
        if (this.a.a(xr, rr)) {
            this.b.a(xr, rr);
            this.d.d();
        }
    }
}
