package com.yandex.mobile.ads.mediation.interstitial;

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
import com.yandex.mobile.ads.impl.zu;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d implements agh {
    private final bk<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> a;
    private final c b;
    private final MediatedInterstitialAdapter.MediatedInterstitialAdapterListener c;

    public d(zu zuVar, aa aaVar, bu buVar) {
        hg hgVarS = zuVar.s();
        bo boVar = new bo(hgVarS);
        bq bqVar = new bq(hgVarS, aaVar);
        b bVar = new b(new bn(buVar, boVar, bqVar));
        bp bpVar = new bp(zuVar, buVar);
        this.b = new c();
        bk<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> bkVar = new bk<>(hgVarS, zuVar.D(), this.b, bqVar, bVar, bpVar);
        this.a = bkVar;
        this.c = new a(zuVar, bkVar);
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
        MediatedInterstitialAdapter mediatedInterstitialAdapterA = this.b.a();
        if (mediatedInterstitialAdapterA != null) {
            mediatedInterstitialAdapterA.showInterstitial();
        }
    }
}
