package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1542hr implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Gr b;

    RunnableC1542hr(Gr gr, String str) {
        this.b = gr;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().c(this.a);
    }
}
