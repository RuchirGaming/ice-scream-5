package com.yandex.metrica.impl.ob;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class CallableC1644lm implements Callable<C1724om> {
    final /* synthetic */ C1698nm a;

    CallableC1644lm(C1698nm c1698nm) {
        this.a = c1698nm;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C1724om call() {
        C1698nm c1698nm = this.a;
        C1590jm c1590jmE = c1698nm.e(c1698nm.i);
        C1698nm c1698nm2 = this.a;
        C1724om c1724om = new C1724om(c1590jmE, c1698nm2.f(c1698nm2.i));
        C1742pe.a().b(new C1897ve(c1724om));
        return c1724om;
    }
}
