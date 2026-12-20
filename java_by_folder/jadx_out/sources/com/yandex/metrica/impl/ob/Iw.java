package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Iw implements InterfaceC1863tw {
    private final List<C1628kx> a = new ArrayList();

    @Override // com.yandex.metrica.impl.ob.Dw
    public void a(C1628kx c1628kx) {
        this.a.add(c1628kx);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1863tw
    public List<C1628kx> a() {
        return this.a;
    }
}
