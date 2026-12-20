package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Tq implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ Uq b;

    Tq(Uq uq, Context context) {
        this.b = uq;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b.a(this.a);
    }
}
