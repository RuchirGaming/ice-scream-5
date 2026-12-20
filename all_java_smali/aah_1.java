package com.yandex.mobile.ads.impl;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aah implements gm {
    private WeakReference<aac> a;
    private aal b;

    public final void a(aac aacVar) {
        this.a = new WeakReference<>(aacVar);
    }

    public final void a(aal aalVar) {
        this.b = aalVar;
    }

    @Override // com.yandex.mobile.ads.impl.gm
    public final void a(boolean z) {
        aal aalVar = this.b;
        if (aalVar != null) {
            aalVar.a(z);
        }
    }

    @Override // com.yandex.mobile.ads.impl.gm
    public final void a() {
        WeakReference<aac> weakReference = this.a;
        aac aacVar = weakReference != null ? weakReference.get() : null;
        if (aacVar != null) {
            aacVar.h();
        }
    }
}
