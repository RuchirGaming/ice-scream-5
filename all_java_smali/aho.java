package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class aho<V extends View, T> implements ahm<T> {
    private final ain<V, T> a;

    public aho(ain<V, T> ainVar) {
        this.a = ainVar;
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final void a() {
        View viewA = this.a.a();
        if (viewA != null) {
            this.a.a(viewA);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final void a(T t) {
        View viewA = this.a.a();
        if (viewA != null) {
            this.a.b(viewA, t);
            viewA.setVisibility(0);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final void a(akx<T> akxVar, aiu aiuVar) {
        this.a.a(akxVar, aiuVar, akxVar.c());
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean b(T t) {
        View viewA = this.a.a();
        return viewA != null && this.a.a(viewA, t);
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean b() {
        return this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean c() {
        return this.a.c();
    }

    @Override // com.yandex.mobile.ads.impl.ahm
    public final boolean d() {
        return this.a.d();
    }
}
