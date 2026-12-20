package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1860tt implements InterfaceC1768qe<Be> {
    final /* synthetic */ RunnableC1990yt a;

    C1860tt(RunnableC1990yt runnableC1990yt) {
        this.a = runnableC1990yt;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1768qe
    public boolean a(Be be) {
        return !this.a.d.getPackageName().equals(be.b);
    }
}
