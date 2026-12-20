package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.AbstractC1443e;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uj<T, P extends AbstractC1443e> implements Tj<T> {
    private final String a;
    private final Mi b;
    private final Sj<P> c;
    private final InterfaceC1481fk<T, P> d;

    public Uj(String str, Mi mi, Sj<P> sj, InterfaceC1481fk<T, P> interfaceC1481fk) {
        this.a = str;
        this.b = mi;
        this.c = sj;
        this.d = interfaceC1481fk;
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void a(T t) {
        this.b.a(this.a, this.c.a(this.d.a(t)));
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public T read() {
        try {
            byte[] bArrA = this.b.a(this.a);
            return C1818sd.a(bArrA) ? (T) this.d.b(this.c.a()) : (T) this.d.b(this.c.a(bArrA));
        } catch (Throwable unused) {
            return (T) this.d.b(this.c.a());
        }
    }

    @Override // com.yandex.metrica.impl.ob.Tj
    public void a() {
        this.b.remove(this.a);
    }
}
