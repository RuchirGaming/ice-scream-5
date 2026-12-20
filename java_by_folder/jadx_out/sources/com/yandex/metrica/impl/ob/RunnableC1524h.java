package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1524h implements Runnable {
    final /* synthetic */ C1551i a;

    RunnableC1524h(C1551i c1551i) {
        this.a = c1551i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.e.set(true);
    }
}
