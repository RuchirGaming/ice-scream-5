package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1780qq implements Runnable {
    final /* synthetic */ List a;
    final /* synthetic */ C1411cu b;
    final /* synthetic */ C1831sq c;

    RunnableC1780qq(C1831sq c1831sq, List list, C1411cu c1411cu) {
        this.c = c1831sq;
        this.a = list;
        this.b = c1411cu;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a((List<Mt>) this.a, this.b.w);
    }
}
