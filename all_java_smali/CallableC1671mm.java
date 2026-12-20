package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class CallableC1671mm implements Callable<C1724om> {
    final /* synthetic */ Context a;
    final /* synthetic */ C1698nm b;

    CallableC1671mm(C1698nm c1698nm, Context context) {
        this.b = c1698nm;
        this.a = context;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C1724om call() {
        C1698nm c1698nm = this.b;
        C1590jm c1590jmA = c1698nm.a(c1698nm.e(this.a), this.b.k.a());
        C1698nm c1698nm2 = this.b;
        return new C1724om(c1590jmA, c1698nm2.a(c1698nm2.f(this.a), this.b.k.b()));
    }
}
