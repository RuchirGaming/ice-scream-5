package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1591jn implements Runnable {
    final /* synthetic */ _m a;
    final /* synthetic */ C1618kn b;

    RunnableC1591jn(C1618kn c1618kn, _m _mVar) {
        this.b = c1618kn;
        this.a = _mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.h != null) {
            this.b.h.a(this.a);
        }
    }
}
