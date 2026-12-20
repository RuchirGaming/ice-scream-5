package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1716oe implements Runnable {
    final /* synthetic */ C1742pe a;

    RunnableC1716oe(C1742pe c1742pe) {
        this.a = c1742pe;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.a.b) {
            try {
                ((C1742pe.a) this.a.c.take()).a();
            } catch (InterruptedException unused) {
            }
        }
    }
}
