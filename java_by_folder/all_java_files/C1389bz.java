package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1389bz<T> implements InterfaceC1416cz<T> {
    private final InterfaceC1416cz<T> a;
    private final T b;

    public C1389bz(InterfaceC1416cz<T> interfaceC1416cz, T t) {
        this.a = interfaceC1416cz;
        this.b = t;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1416cz
    public T a(T t) {
        return t != this.a.a(t) ? this.b : t;
    }
}
