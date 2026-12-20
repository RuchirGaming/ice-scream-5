package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bp {
    private final fb a;
    private final WeakReference<ae> b;

    public bp(ae aeVar, bu buVar) {
        this.b = new WeakReference<>(aeVar);
        this.a = new fa(buVar);
    }

    final void a() {
        ae aeVar = this.b.get();
        if (aeVar == null || aeVar.o()) {
            return;
        }
        aeVar.c(this.a);
    }
}
