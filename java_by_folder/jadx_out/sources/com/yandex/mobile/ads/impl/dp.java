package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dp implements dc {
    private final dv a = new dv();
    private final ka b;
    private final aa c;
    private final hg d;
    private final kc.a e;

    public dp(Context context, aa aaVar, hg hgVar, kc.a aVar) {
        this.c = aaVar;
        this.d = hgVar;
        this.e = aVar;
        this.b = ka.a(context);
    }

    @Override // com.yandex.mobile.ads.impl.dc
    public final void a(kc.b bVar) {
        this.b.a(b(bVar, new HashMap()));
    }

    @Override // com.yandex.mobile.ads.impl.dc
    public final void a(kc.b bVar, Map<String, Object> map) {
        this.b.a(b(bVar, map));
    }

    private kc b(kc.b bVar, Map<String, Object> map) {
        fl flVar = new fl(map);
        com.yandex.mobile.ads.b bVarA = this.c.a();
        if (bVarA != null) {
            flVar.a("ad_type", bVarA.a());
        } else {
            flVar.a("ad_type");
        }
        flVar.a("block_id", this.c.d());
        flVar.a("adapter", "Yandex");
        flVar.a("ad_type_format", this.c.b());
        flVar.a("product_type", this.c.c());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.c.l());
        hg hgVar = this.d;
        if (hgVar != null) {
            map.putAll(dv.a(hgVar.c()));
        }
        kc.a aVar = this.e;
        if (aVar != null) {
            map.putAll(aVar.a());
        }
        return new kc(bVar, flVar.a());
    }
}
