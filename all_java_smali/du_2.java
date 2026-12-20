package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class du {
    private final aa a;
    private final ka b;
    private kc.a c;

    public du(Context context, aa aaVar) {
        this.a = aaVar;
        this.b = ka.a(context);
    }

    public final void a(kc.a aVar) {
        this.c = aVar;
    }

    public final void a() {
        fl flVar = new fl(new HashMap());
        flVar.a("adapter", "Yandex");
        flVar.a("block_id", this.a.d());
        flVar.a("ad_type_format", this.a.b());
        flVar.a("product_type", this.a.c());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.a.l());
        com.yandex.mobile.ads.b bVarA = this.a.a();
        flVar.a("ad_type", bVarA != null ? bVarA.a() : null);
        kc.a aVar = this.c;
        if (aVar != null) {
            flVar.a(aVar.a());
        }
        this.b.a(new kc(kc.b.RENDERING_START, flVar.a()));
    }
}
