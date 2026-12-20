package com.yandex.mobile.ads.impl;

import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqi {
    private final hg a;
    private final aa<?> b;
    private final dv c = new dv();

    public aqi(hg hgVar, aa<?> aaVar) {
        this.a = hgVar;
        this.b = aaVar;
    }

    public final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        flVar.a("adapter", "Yandex");
        flVar.a("block_id", this.b.d());
        flVar.a("ad_type_format", this.b.b());
        flVar.a("product_type", this.b.c());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.b.l());
        com.yandex.mobile.ads.b bVarA = this.b.a();
        if (bVarA != null) {
            flVar.a("ad_type", bVarA.a());
        } else {
            flVar.a("ad_type");
        }
        flVar.a(dv.a(this.a.c()));
        return flVar.a();
    }
}
