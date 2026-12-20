package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1564in implements Runnable {
    final /* synthetic */ C1411cu a;
    final /* synthetic */ C1618kn b;

    RunnableC1564in(C1618kn c1618kn, C1411cu c1411cu) {
        this.b = c1618kn;
        this.a = c1411cu;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.h != null) {
            this.b.h.a(this.a);
        }
    }
}
