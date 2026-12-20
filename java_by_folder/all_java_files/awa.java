package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awa implements avx {
    private final avo a;
    private final avx b;

    public awa(avo avoVar, avx avxVar) {
        this.a = avoVar;
        this.b = avxVar;
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awc> a(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new avz(context, this.a));
        arrayList.addAll(this.b.a(context));
        return arrayList;
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awd> b(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new avw(context, this.a));
        arrayList.add(new avv(context, this.a));
        arrayList.addAll(this.b.b(context));
        return arrayList;
    }
}
