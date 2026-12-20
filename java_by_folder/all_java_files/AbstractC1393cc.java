package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.InterfaceC1782qs;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1393cc<T extends InterfaceC1782qs, S> extends Zb<T> {
    private final Xb<S> n;

    public AbstractC1393cc(Xb<S> xb, T t) {
        super(t);
        this.n = xb;
    }

    protected S F() {
        return this.n.a(j(), k(), l());
    }
}
