package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Hv extends Ru {
    private int a;
    private Ru b;

    public Hv(Context context, Gy gy) {
        this(context.getApplicationContext(), new C1657lz(), gy);
    }

    @Override // com.yandex.metrica.impl.ob.Av
    public synchronized void b() {
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            this.b.b();
        }
    }

    Hv(Context context, C1657lz c1657lz, Gy gy) {
        if (c1657lz.c(context, "android.hardware.telephony")) {
            this.b = new C1888uv(context, gy);
        } else {
            this.b = new C1940wv();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Av
    public synchronized void a() {
        int i = this.a + 1;
        this.a = i;
        if (i == 1) {
            this.b.a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public synchronized void a(Kv kv) {
        this.b.a(kv);
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public synchronized void a(Wu wu) {
        this.b.a(wu);
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public void a(boolean z) {
        this.b.a(z);
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public void a(C1411cu c1411cu) {
        this.b.a(c1411cu);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1404cn
    public void a(_m _mVar) {
        this.b.a(_mVar);
    }
}
