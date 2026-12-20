package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.alf;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.bn;
import com.yandex.mobile.ads.impl.bo;
import com.yandex.mobile.ads.impl.bp;
import com.yandex.mobile.ads.impl.bq;
import com.yandex.mobile.ads.impl.bu;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.nativeads.w;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class l implements t {
    private final MediatedNativeAdapterListener a;
    private final bk<MediatedNativeAdapter, MediatedNativeAdapterListener> b;

    public l(w wVar, aa<alf> aaVar, bu buVar) {
        hg hgVarS = wVar.s();
        bo boVar = new bo(hgVarS);
        bq bqVar = new bq(hgVarS, aaVar);
        bk<MediatedNativeAdapter, MediatedNativeAdapterListener> bkVar = new bk<>(hgVarS, wVar.D(), new k(), bqVar, new j(new bn(buVar, boVar, bqVar)), new bp(wVar, buVar));
        this.b = bkVar;
        this.a = new s(aaVar, wVar, bkVar);
    }

    @Override // com.yandex.mobile.ads.mediation.nativeads.t
    public final void a(Context context, aa<alf> aaVar) {
        this.b.a(context, this.a);
    }
}
