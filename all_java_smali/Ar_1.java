package com.yandex.metrica.impl.ob;

import android.app.Activity;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ar implements Runnable {
    final /* synthetic */ Activity a;
    final /* synthetic */ Gr b;

    Ar(Gr gr, Activity activity) {
        this.b = gr;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().b(this.a);
    }
}
