package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apo implements avx {
    private final aim a;
    private final avj b;

    public apo(aim aimVar, apq apqVar) {
        this.a = aimVar;
        this.b = new aoz(apqVar);
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awc> a(Context context) {
        return Collections.singletonList(new app(this.a));
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awd> b(Context context) {
        return Collections.singletonList(new awe(this.b));
    }
}
