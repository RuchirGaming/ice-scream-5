package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.ironsource.sdk.controller.BannerJSAdapter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ds {
    private final ka a;
    private final dv b = new dv();
    private final ei c;
    private final ej d;
    private kc.a e;
    private hg f;

    public ds(Context context, ei eiVar) {
        this.a = ka.a(context);
        this.c = eiVar;
        this.d = new ej(eiVar);
    }

    public final void a(hg hgVar) {
        this.f = hgVar;
    }

    public final void a(kc.a aVar) {
        this.e = aVar;
    }

    private void a(Map<String, Object> map) {
        this.a.a(b(map));
    }

    private kc b(Map<String, Object> map) {
        hg hgVar = this.f;
        if (hgVar != null) {
            map.put("ad_type", hgVar.a().a());
            String strD = this.f.d();
            if (strD != null) {
                map.put("block_id", strD);
            }
            map.putAll(dv.a(this.f.c()));
        }
        kc.a aVar = this.e;
        if (aVar != null) {
            map.putAll(aVar.a());
        }
        return new kc(kc.b.AD_LOADING_RESULT, map);
    }

    public final void a() {
        HashMap map = new HashMap();
        map.put("status", BannerJSAdapter.SUCCESS);
        map.putAll(this.d.a());
        a(map);
    }

    public final void a(u uVar) {
        HashMap map = new HashMap();
        map.put("status", "error");
        map.put("failure_reason", uVar.b());
        a(map);
    }
}
