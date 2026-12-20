package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pw implements Ax {
    private final int a;

    public Pw(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public boolean a(String str) {
        return str.length() > this.a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public C1628kx.c a() {
        return C1628kx.c.TEXT_TOO_LONG;
    }
}
