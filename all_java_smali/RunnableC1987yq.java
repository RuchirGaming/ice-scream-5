package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1987yq implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Sq b;

    RunnableC1987yq(Sq sq, String str) {
        this.b = sq;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b().reportEvent(this.a);
    }
}
