package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class abk extends aaz {
    final gs a;

    public abk(gn gnVar, gj gjVar) {
        super(gnVar);
        gs gsVar = new gs(gnVar);
        this.a = gsVar;
        gsVar.a(new a(gjVar));
    }

    @Override // com.yandex.mobile.ads.impl.aaz, com.yandex.mobile.ads.impl.abb
    public final void a(String str) {
        this.a.a(str);
    }

    @Override // com.yandex.mobile.ads.impl.aaz, com.yandex.mobile.ads.impl.abb
    public final void a(gj gjVar) {
        super.a(new abj(this.a, gjVar));
    }

    @Override // com.yandex.mobile.ads.impl.aaz, com.yandex.mobile.ads.impl.abb
    public final void b() {
        super.b();
        this.a.c();
    }

    static class a implements gv {
        private final WeakReference<gj> a;

        a(gj gjVar) {
            this.a = new WeakReference<>(gjVar);
        }

        @Override // com.yandex.mobile.ads.impl.gv
        public final void a() {
            gj gjVar = this.a.get();
            if (gjVar != null) {
                gjVar.f();
            }
        }

        @Override // com.yandex.mobile.ads.impl.gv
        public final void a(String str) {
            gj gjVar = this.a.get();
            if (gjVar != null) {
                gjVar.a(str);
            }
        }
    }
}
