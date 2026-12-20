package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ph implements Runnable {
    final /* synthetic */ Qh.a a;
    final /* synthetic */ Qh b;

    Ph(Qh qh, Qh.a aVar) {
        this.b = qh;
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.a();
        } catch (Throwable unused) {
        }
    }
}
