package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.bm;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class k implements bm<MediatedNativeAdapter, MediatedNativeAdapterListener> {
    @Override // com.yandex.mobile.ads.impl.bm
    public final /* bridge */ /* synthetic */ void a(MediatedNativeAdapter mediatedNativeAdapter) {
    }

    k() {
    }

    @Override // com.yandex.mobile.ads.impl.bm
    public final /* synthetic */ void a(Context context, MediatedNativeAdapter mediatedNativeAdapter, MediatedNativeAdapterListener mediatedNativeAdapterListener, Map map, Map map2) {
        mediatedNativeAdapter.loadAd(context, mediatedNativeAdapterListener, map, map2);
    }
}
