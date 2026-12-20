package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1785qv implements Runnable {
    final /* synthetic */ C1888uv a;

    RunnableC1785qv(C1888uv c1888uv) {
        this.a = c1888uv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1888uv c1888uv = this.a;
        c1888uv.b = new C1888uv.a(c1888uv, null);
    }
}
