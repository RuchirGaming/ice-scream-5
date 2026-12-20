package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class RunnableC1810rv implements Runnable {
    final /* synthetic */ C1888uv a;

    RunnableC1810rv(C1888uv c1888uv) {
        this.a = c1888uv;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.c) {
            return;
        }
        this.a.c = true;
        if (this.a.b == null || this.a.a == null) {
            return;
        }
        try {
            this.a.a.listen(this.a.b, 256);
        } catch (Throwable unused) {
        }
    }
}
