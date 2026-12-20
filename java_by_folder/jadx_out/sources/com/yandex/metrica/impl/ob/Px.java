package com.yandex.metrica.impl.ob;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Px implements Callable<String> {
    final /* synthetic */ Qx a;

    Px(Qx qx) {
        this.a = qx;
    }

    @Override // java.util.concurrent.Callable
    public String call() {
        return this.a.b();
    }
}
