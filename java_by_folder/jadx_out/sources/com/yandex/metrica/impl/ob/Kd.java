package com.yandex.metrica.impl.ob;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Kd implements Callable<Pd> {
    final /* synthetic */ Nd a;

    Kd(Nd nd) {
        this.a = nd;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Pd call() throws Exception {
        return this.a.l();
    }
}
