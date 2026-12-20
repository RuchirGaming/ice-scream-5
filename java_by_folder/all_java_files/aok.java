package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aok implements ay {
    private WeakReference<be> a;

    @Override // com.yandex.mobile.ads.impl.ay
    public final void a() {
        be beVar;
        WeakReference<be> weakReference = this.a;
        if (weakReference == null || (beVar = weakReference.get()) == null) {
            return;
        }
        beVar.c();
    }

    public final void a(be beVar) {
        this.a = new WeakReference<>(beVar);
    }
}
