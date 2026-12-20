package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Tv implements Ax {
    private final String a;

    Tv(String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public boolean a(String str) {
        return str.contains(this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public C1628kx.c a() {
        return C1628kx.c.CONTAINS;
    }
}
