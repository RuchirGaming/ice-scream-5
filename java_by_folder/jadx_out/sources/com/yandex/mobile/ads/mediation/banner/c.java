package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.bj;
import com.yandex.mobile.ads.impl.bl;
import com.yandex.mobile.ads.impl.bn;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class c implements bl<MediatedBannerAdapter> {
    private final bn<MediatedBannerAdapter> a;

    c(bn<MediatedBannerAdapter> bnVar) {
        this.a = bnVar;
    }

    @Override // com.yandex.mobile.ads.impl.bl
    public final bj<MediatedBannerAdapter> a(Context context) {
        return this.a.a(context, MediatedBannerAdapter.class);
    }
}
