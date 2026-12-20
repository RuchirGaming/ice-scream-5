package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.bm;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class d implements bm<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> {
    d() {
    }

    @Override // com.yandex.mobile.ads.impl.bm
    public final /* synthetic */ void a(Context context, MediatedBannerAdapter mediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener mediatedBannerAdapterListener, Map map, Map map2) {
        mediatedBannerAdapter.loadBanner(context, mediatedBannerAdapterListener, map, map2);
    }

    @Override // com.yandex.mobile.ads.impl.bm
    public final /* synthetic */ void a(MediatedBannerAdapter mediatedBannerAdapter) {
        mediatedBannerAdapter.onInvalidate();
    }
}
