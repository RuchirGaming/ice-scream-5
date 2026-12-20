package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1420dc implements InterfaceC1752po {
    final /* synthetic */ C1726oo a;
    final /* synthetic */ C1661mc b;

    C1420dc(C1661mc c1661mc, C1726oo c1726oo) {
        this.b = c1661mc;
        this.a = c1726oo;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1752po
    public boolean a(Context context) {
        return this.a.g(context) && this.a.i(context);
    }
}
