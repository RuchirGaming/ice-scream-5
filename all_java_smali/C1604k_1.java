package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1604k implements C1631l.b {
    final /* synthetic */ Runnable a;
    final /* synthetic */ C1631l.a b;

    C1604k(C1631l.a aVar, Runnable runnable) {
        this.b = aVar;
        this.a = runnable;
    }

    @Override // com.yandex.metrica.impl.ob.C1631l.b
    public void a() {
        this.b.a = true;
        this.a.run();
    }
}
