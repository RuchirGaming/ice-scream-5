package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.or, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1729or implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Gr b;

    RunnableC1729or(Gr gr, boolean z) {
        this.b = gr;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().c(this.a);
    }
}
