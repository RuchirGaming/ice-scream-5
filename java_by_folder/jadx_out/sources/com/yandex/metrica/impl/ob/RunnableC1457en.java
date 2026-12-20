package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.en, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1457en implements Runnable {
    final /* synthetic */ C1618kn a;

    RunnableC1457en(C1618kn c1618kn) {
        this.a = c1618kn;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.h != null) {
                this.a.h.c();
            }
        } catch (Throwable unused) {
        }
    }
}
