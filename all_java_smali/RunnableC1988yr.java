package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1988yr implements Runnable {
    final /* synthetic */ Gr a;

    RunnableC1988yr(Gr gr) {
        this.a = gr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.h().sendEventsBuffer();
    }
}
