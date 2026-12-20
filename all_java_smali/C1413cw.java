package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1413cw implements Ax {
    private final String a;

    C1413cw(String str) {
        this.a = str;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public boolean a(String str) {
        return str.equals(this.a);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1994yx
    public C1628kx.c a() {
        return C1628kx.c.EQUALS;
    }
}
