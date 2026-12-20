package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1676mr implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Gr b;

    RunnableC1676mr(Gr gr, boolean z) {
        this.b = gr;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.d().a(this.a);
    }
}
