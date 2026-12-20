package com.yandex.mobile.ads.mediation.rewarded;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.agh;
import com.yandex.mobile.ads.impl.bk;
import com.yandex.mobile.ads.impl.bn;
import com.yandex.mobile.ads.impl.bo;
import com.yandex.mobile.ads.impl.bp;
import com.yandex.mobile.ads.impl.bq;
import com.yandex.mobile.ads.impl.bu;
import com.yandex.mobile.ads.impl.hg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a implements agh {
    private final bk<MediatedRewardedAdapter, MediatedRewardedAdapterListener> a;
    private final c b;
    private final MediatedRewardedAdapterListener c;

    public a(com.yandex.mobile.ads.rewarded.b bVar, aa<String> aaVar, bu buVar) {
        hg hgVarS = bVar.s();
        bo boVar = new bo(hgVarS);
        bq bqVar = new bq(hgVarS, aaVar);
        b bVar2 = new b(new bn(buVar, boVar, bqVar));
        bp bpVar = new bp(bVar, buVar);
        this.b = new c();
        bk<MediatedRewardedAdapter, MediatedRewardedAdapterListener> bkVar = new bk<>(hgVarS, bVar.D(), this.b, bqVar, bVar2, bpVar);
        this.a = bkVar;
        this.c = new d(bVar, bkVar);
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context) {
        this.a.a(context);
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final boolean a() {
        return this.b.b();
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void a(Context context, aa<String> aaVar) {
        this.a.a(context, this.c);
    }

    @Override // com.yandex.mobile.ads.impl.agh
    public final void b() {
        MediatedRewardedAdapter mediatedRewardedAdapterA = this.b.a();
        if (mediatedRewardedAdapterA != null) {
            mediatedRewardedAdapterA.showRewardedAd();
        }
    }
}
