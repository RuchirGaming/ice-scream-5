package com.yandex.metrica.impl.ob;

import android.util.Base64;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yo implements InterfaceC1882up {
    private final C1969xy a;

    public Yo() {
        this(new C1969xy());
    }

    Yo(C1969xy c1969xy) {
        this.a = c1969xy;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1882up
    public byte[] a(C1459ep c1459ep, C1650ls c1650ls) {
        byte[] bArrDecode = new byte[0];
        String str = c1459ep.b;
        if (str != null) {
            try {
                bArrDecode = Base64.decode(str, 0);
            } catch (Throwable unused) {
            }
        }
        return this.a.a(c1459ep.s).a(bArrDecode);
    }
}
