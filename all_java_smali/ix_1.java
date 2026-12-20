package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ix implements ir {
    private final iy a;
    private final com.yandex.mobile.ads.core.identifiers.ad.gms.service.d b;

    public ix(Context context) {
        this.a = new iy(context);
        this.b = new com.yandex.mobile.ads.core.identifiers.ad.gms.service.d(context);
    }

    @Override // com.yandex.mobile.ads.impl.ir
    public final im a() {
        im imVarA = this.a.a();
        return imVarA == null ? this.b.a() : imVarA;
    }
}
