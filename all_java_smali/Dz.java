package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Dz<T> implements Iz<T> {
    private final String a;

    public Dz(String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.Iz
    public Gz a(T t) {
        if (t != null) {
            return Gz.a(this);
        }
        return Gz.a(this, this.a + " is null.");
    }
}
