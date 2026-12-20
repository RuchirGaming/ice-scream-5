package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1515gr implements Runnable {
    final /* synthetic */ Throwable a;
    final /* synthetic */ Gr b;

    RunnableC1515gr(Gr gr, Throwable th) {
        this.b = gr;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().reportUnhandledException(this.a);
    }
}
