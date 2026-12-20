package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aio<V extends View, T> {
    private final ain<V, T> a;

    aio(ain<V, T> ainVar) {
        this.a = ainVar;
    }

    public final void a() {
        View viewA = this.a.a();
        if (viewA != null) {
            this.a.a(viewA);
        }
    }

    final void a(akx akxVar, aiu aiuVar, T t) {
        if (this.a.a() != null) {
            this.a.a(akxVar, aiuVar, t);
        }
    }

    public final void a(T t) {
        View viewA = this.a.a();
        if (viewA != null) {
            this.a.b(viewA, t);
            viewA.setVisibility(0);
        }
    }

    public final boolean b(T t) {
        View viewA = this.a.a();
        return viewA != null && this.a.a(viewA, t);
    }
}
