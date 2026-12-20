package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Mn<T> implements InterfaceC1827sm<T> {
    private final C1741pd a;
    private final Qm b;

    public Mn(Qm qm, C1741pd c1741pd) {
        this.b = qm;
        this.a = c1741pd;
    }

    protected abstract String a();

    protected boolean a(long j) {
        return this.a.b(this.b.a(), j, "last " + a() + " scan attempt");
    }
}
