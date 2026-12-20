package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.bj;
import com.yandex.mobile.ads.impl.bl;
import com.yandex.mobile.ads.impl.bn;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class j implements bl<MediatedNativeAdapter> {
    private final bn<MediatedNativeAdapter> a;

    j(bn<MediatedNativeAdapter> bnVar) {
        this.a = bnVar;
    }

    @Override // com.yandex.mobile.ads.impl.bl
    public final bj<MediatedNativeAdapter> a(Context context) {
        return this.a.a(context, MediatedNativeAdapter.class);
    }
}
