package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ez<T> implements Iz<T> {
    private final Iz<T> a;

    public Ez(Iz<T> iz) {
        this.a = iz;
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(T t) {
        Gz gzA = this.a.a(t);
        if (gzA.b()) {
            return gzA;
        }
        throw new Fz(gzA.a());
    }
}
