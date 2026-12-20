package com.yandex.metrica.impl.ob;

import android.app.Application;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Br implements Runnable {
    final /* synthetic */ Application a;
    final /* synthetic */ Gr b;

    Br(Gr gr, Application application) {
        this.b = gr;
        this.a = application;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().a(this.a, this.b.c());
    }
}
