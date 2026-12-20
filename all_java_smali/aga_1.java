package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aga<T extends View> implements Runnable {
    private final agb<T> a;
    private final T b;

    aga(T t, agb<T> agbVar) {
        this.b = t;
        this.a = agbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
