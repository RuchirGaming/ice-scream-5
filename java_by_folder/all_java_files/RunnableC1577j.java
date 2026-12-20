package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1577j implements Runnable {
    final /* synthetic */ C1631l.b a;
    final /* synthetic */ C1631l b;

    RunnableC1577j(C1631l c1631l, C1631l.b bVar) {
        this.b = c1631l;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.a();
    }
}
