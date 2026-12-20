package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.ale;
import com.yandex.mobile.ads.impl.hg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ah extends bg implements NativeAdUnit {
    private final j a;
    private final List<? extends NativeGenericAd> b;
    private final bn c;

    ah(Context context, List<? extends NativeGenericAd> list, j jVar, d dVar) {
        super(context, dVar);
        this.b = list;
        this.a = jVar;
        this.c = dVar.c();
        q qVarA = dVar.a();
        List<ale> listC = qVarA.c().c();
        hg hgVarA = qVarA.a();
        String strA = com.yandex.mobile.ads.impl.ak.AD_UNIT.a();
        av avVar = new av(listC, hgVarA);
        avVar.a(bg.a.CUSTOM);
        avVar.a(strA);
        a(avVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.bg
    protected final List<String> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("sponsored");
        return arrayList;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdUnit
    public final void bindAdUnit(NativeAdUnitView nativeAdUnitView) throws NativeAdException {
        if (nativeAdUnitView != null) {
            nativeAdUnitView.a(this);
            a(nativeAdUnitView, this.a, new aj(), g.a());
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdUnit
    public final List<? extends NativeGenericAd> getNativeAds() {
        return this.b;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdUnit
    public final String getSponsored() {
        List<akx> listA = this.c.a();
        if (listA == null) {
            return null;
        }
        for (akx akxVar : listA) {
            if ("sponsored".equals(akxVar.a())) {
                return (String) akxVar.c();
            }
        }
        return null;
    }
}
