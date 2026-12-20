package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dr {
    private final ka a;
    private final hg b;
    private final dv c = new dv();
    private aa d;
    private kc.a e;

    public dr(Context context, hg hgVar) {
        this.b = hgVar;
        this.a = ka.a(context);
    }

    public final void a(kc.b bVar) {
        b(bVar, a());
    }

    public final void a(kc.b bVar, Map<String, Object> map) {
        Map<String, Object> mapA = a();
        mapA.putAll(map);
        b(bVar, mapA);
    }

    public final void a(as asVar) {
        b(asVar.c(), c(asVar));
    }

    public final void b(as asVar) {
        b(asVar.e(), c(asVar));
    }

    private void b(kc.b bVar, Map<String, Object> map) {
        this.a.a(new kc(bVar, map));
    }

    private Map<String, Object> c(as asVar) {
        Map<String, Object> mapA = a();
        mapA.put(IronSourceConstants.EVENTS_ERROR_REASON, asVar.b().a());
        String strA = asVar.a();
        if (!TextUtils.isEmpty(strA)) {
            mapA.put("asset_name", strA);
        }
        return mapA;
    }

    private Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        flVar.a("adapter", "Yandex");
        aa aaVar = this.d;
        if (aaVar != null) {
            flVar.a("block_id", aaVar.d());
            flVar.a("ad_type_format", this.d.b());
            flVar.a("product_type", this.d.c());
            flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.d.l());
            com.yandex.mobile.ads.b bVarA = this.d.a();
            if (bVarA != null) {
                flVar.a("ad_type", bVarA.a());
            } else {
                flVar.a("ad_type");
            }
        } else {
            flVar.a("block_id");
            flVar.a("ad_type_format");
            flVar.a("product_type");
            flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE);
        }
        flVar.a(dv.a(this.b.c()));
        kc.a aVar = this.e;
        if (aVar != null) {
            flVar.a(aVar.a());
        }
        return flVar.a();
    }

    public final void a(aa aaVar) {
        this.d = aaVar;
    }

    public final void a(kc.a aVar) {
        this.e = aVar;
    }
}
