package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1755pr implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ com.yandex.metrica.u b;
    final /* synthetic */ Gr c;

    RunnableC1755pr(Gr gr, Context context, com.yandex.metrica.u uVar) {
        this.c = gr;
        this.a = context;
        this.b = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.d().a(this.a).b(this.c.b().a(this.b));
    }
}
