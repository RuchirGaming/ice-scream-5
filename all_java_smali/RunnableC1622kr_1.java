package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.kr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1622kr implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Gr b;

    RunnableC1622kr(Gr gr, String str) {
        this.b = gr;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.h().f(this.a);
    }
}
