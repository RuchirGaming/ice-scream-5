package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Vw {
    private final C1655lx a;
    private final C1864tx.a b;
    private final C1682mx c;

    Vw() {
        this(new C1655lx(), new C1864tx.a(), new C1682mx());
    }

    Uw a(Activity activity, C1812rx c1812rx, C1627kw c1627kw, InterfaceC1863tw interfaceC1863tw, boolean z) throws Throwable {
        return z ? new Uw() : this.c.a(activity, interfaceC1863tw, c1812rx, c1627kw, this.b.a(c1812rx), this.a);
    }

    Vw(C1655lx c1655lx, C1864tx.a aVar, C1682mx c1682mx) {
        this.a = c1655lx;
        this.b = aVar;
        this.c = c1682mx;
    }
}
