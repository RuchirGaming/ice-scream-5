package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
abstract class h extends aaw {
    private boolean j;
    private Runnable k;

    h(Context context, cw cwVar, com.yandex.mobile.ads.b bVar, ei eiVar) {
        super(context, cwVar, bVar, eiVar);
        this.k = new Runnable() { // from class: com.yandex.mobile.ads.impl.h.1
            @Override // java.lang.Runnable
            public final void run() {
                h hVar = h.this;
                hVar.a(hVar.l());
            }
        };
        this.j = true;
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae
    public void d() {
        super.d();
        a(false);
    }

    private void a() {
        this.a.removeCallbacks(this.k);
    }

    final void a(boolean z) {
        this.j = z;
        if (z) {
            i();
        } else {
            a();
        }
    }

    private void i() {
        a();
        aa<String> aaVarC = C();
        if (aaVarC == null || !aaVarC.A() || !this.j || J()) {
            return;
        }
        this.a.postDelayed(this.k, aaVarC.x());
        Integer.valueOf(aaVarC.v());
    }

    @Override // com.yandex.mobile.ads.impl.aaw
    public void b(int i) {
        super.b(i);
        i();
    }

    @Override // com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.am.b
    public void a(Intent intent) {
        super.a(intent);
        i();
    }

    @Override // com.yandex.mobile.ads.impl.ae
    protected final void k() {
        super.k();
        i();
    }

    @Override // com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.gj
    public void a(u uVar) {
        super.a(uVar);
        if (5 == uVar.a() || 2 == uVar.a()) {
            return;
        }
        i();
    }
}
