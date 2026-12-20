package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.bn;
import com.yandex.mobile.ads.impl.bp;
import com.yandex.mobile.ads.impl.bq;
import com.yandex.mobile.ads.impl.bu;
import com.yandex.mobile.ads.impl.hg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e implements b {
    private final MediatedBannerAdapter.MediatedBannerAdapterListener a;
    private final bk<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> b;

    public e(com.yandex.mobile.ads.impl.a aVar, aa<String> aaVar, bu buVar) {
        hg hgVarS = aVar.s();
        f fVar = new f(hgVarS);
        bq bqVar = new bq(hgVarS, aaVar);
        this.b = new bk<>(hgVarS, aVar.D(), new d(), bqVar, new c(new bn(buVar, fVar, bqVar)), new bp(aVar, buVar));
        this.a = new a(aVar, this.b, new g(aVar.a(), this.b));
    }

    @Override // com.yandex.mobile.ads.mediation.banner.b
    public final void a(Context context) {
        this.b.a(context);
    }

    @Override // com.yandex.mobile.ads.mediation.banner.b
    public final void a(Context context, aa<String> aaVar) {
        this.b.a(context, this.a);
    }
}
