package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class U<T> implements T<T> {
    private T<T> a;

    public U(T<T> t) {
        this.a = t;
    }

    @Override // com.yandex.metrica.impl.ob.T
    public void a(T t) {
        b(t);
        T<T> t2 = this.a;
        if (t2 != null) {
            t2.a(t);
        }
    }

    public abstract void b(T t);
}
