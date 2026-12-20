package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1538hn implements Runnable {
    final /* synthetic */ C1618kn a;

    RunnableC1538hn(C1618kn c1618kn) {
        this.a = c1618kn;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.h != null) {
            this.a.h.a();
        }
        this.a.f();
    }
}
