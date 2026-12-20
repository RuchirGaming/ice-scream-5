package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dt {
    private final aa a;
    private final dv b = new dv();
    private final ka c;
    private final hg d;
    private final ej e;
    private kc.a f;

    public dt(Context context, aa aaVar, hg hgVar, ei eiVar, kc.a aVar) {
        this.a = aaVar;
        this.d = hgVar;
        this.f = aVar;
        this.e = new ej(eiVar);
        this.c = ka.a(context);
    }

    public final void a() {
        fl flVar = new fl(new HashMap());
        flVar.a("block_id", this.a.d());
        flVar.a("adapter", "Yandex");
        flVar.a("product_type", this.a.c());
        flVar.a("ad_type_format", this.a.b());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.a.l());
        flVar.a(this.f.a());
        flVar.a(this.e.b());
        com.yandex.mobile.ads.b bVarA = this.a.a();
        flVar.a("ad_type", bVarA != null ? bVarA.a() : null);
        flVar.a(dv.a(this.d.c()));
        this.c.a(new kc(kc.b.AD_RENDERING_RESULT, flVar.a()));
    }
}
