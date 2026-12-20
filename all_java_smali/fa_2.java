package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fa implements fb {
    private final bu a;

    public fa(bu buVar) {
        this.a = buVar;
    }

    @Override // com.yandex.mobile.ads.impl.fb
    public final String a(hg hgVar) {
        return ah.a(hgVar);
    }

    @Override // com.yandex.mobile.ads.impl.fb
    public final String a(Context context, hg hgVar) {
        ah.a aVarA = ah.a(context, hgVar);
        aVarA.a(this.a.b());
        return aVarA.d();
    }

    @Override // com.yandex.mobile.ads.impl.fb
    public final int a() {
        return fb.a.b;
    }
}
