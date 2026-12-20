package com.yandex.metrica.impl.ob;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zj<T> implements _j<T> {
    private final _j<T> a;
    private final C1788qy b;

    public Zj(_j<T> _jVar, C1788qy c1788qy) {
        this.a = _jVar;
        this.b = c1788qy;
    }

    @Override // com.yandex.metrica.impl.ob._j
    public byte[] a(T t) {
        try {
            return this.b.b(this.a.a(t));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // com.yandex.metrica.impl.ob._j
    public T a(byte[] bArr) throws IOException {
        try {
            return this.a.a(this.b.a(bArr));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    @Override // com.yandex.metrica.impl.ob._j
    public T a() {
        return this.a.a();
    }
}
