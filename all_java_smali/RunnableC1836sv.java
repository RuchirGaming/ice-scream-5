package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.sv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1836sv implements Runnable {
    final /* synthetic */ C1888uv a;

    RunnableC1836sv(C1888uv c1888uv) {
        this.a = c1888uv;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.c) {
            this.a.c = false;
            C1742pe.a().a(this.a);
            if (this.a.b == null || this.a.a == null) {
                return;
            }
            try {
                this.a.a.listen(this.a.b, 0);
            } catch (Throwable unused) {
            }
        }
    }
}
