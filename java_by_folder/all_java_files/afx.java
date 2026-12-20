package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.InterstitialEventListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afx extends zu {
    private final afw j;
    private final abv k;

    public afx(Context context, afw afwVar, ei eiVar) {
        super(context, com.yandex.mobile.ads.b.INTERSTITIAL, afwVar, eiVar, new zq());
        this.j = afwVar;
        abv abvVar = new abv();
        this.k = abvVar;
        this.j.a(abvVar);
    }

    public final InterstitialEventListener K() {
        return this.j.i();
    }

    public final void a(InterstitialEventListener interstitialEventListener) {
        this.j.a(interstitialEventListener);
    }

    @Override // com.yandex.mobile.ads.impl.zu
    protected final agh a(agi agiVar) {
        return agiVar.a(this);
    }

    @Override // com.yandex.mobile.ads.impl.zu, com.yandex.mobile.ads.impl.aaw, com.yandex.mobile.ads.impl.ae, com.yandex.mobile.ads.impl.aro.b
    public final void a(aa<String> aaVar) {
        super.a(aaVar);
        this.k.a(aaVar);
    }
}
