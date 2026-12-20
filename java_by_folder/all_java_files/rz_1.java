package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class rz<T> {
    public final T a;

    public rz(T t) {
        this.a = t;
    }

    protected abstract boolean a(rz<T> rzVar);

    public boolean equals(Object obj) {
        if (obj instanceof rz) {
            try {
                return a((rz) obj);
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }
}
