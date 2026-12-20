package com.yandex.mobile.ads.mediation.rewarded;

import android.content.Context;
import com.yandex.mobile.ads.impl.bm;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class c implements bm<MediatedRewardedAdapter, MediatedRewardedAdapterListener> {
    private MediatedRewardedAdapter a;

    c() {
    }

    @Override // com.yandex.mobile.ads.impl.bm
    public final /* synthetic */ void a(Context context, MediatedRewardedAdapter mediatedRewardedAdapter, MediatedRewardedAdapterListener mediatedRewardedAdapterListener, Map map, Map map2) {
        MediatedRewardedAdapter mediatedRewardedAdapter2 = mediatedRewardedAdapter;
        this.a = mediatedRewardedAdapter2;
        mediatedRewardedAdapter2.loadRewardedAd(context, mediatedRewardedAdapterListener, map, map2);
    }

    @Override // com.yandex.mobile.ads.impl.bm
    public final /* synthetic */ void a(MediatedRewardedAdapter mediatedRewardedAdapter) {
        mediatedRewardedAdapter.onInvalidate();
    }

    final MediatedRewardedAdapter a() {
        return this.a;
    }

    final boolean b() {
        MediatedRewardedAdapter mediatedRewardedAdapter = this.a;
        return mediatedRewardedAdapter != null && mediatedRewardedAdapter.isLoaded();
    }
}
