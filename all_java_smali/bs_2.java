package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.yandex.mobile.ads.nativeads.NativeAdType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bs {
    private final dv a = new dv();
    private hg b;

    public bs(hg hgVar) {
        this.b = hgVar;
    }

    public final void a(Context context, aa aaVar) {
        a(context, aaVar, null);
    }

    public final void a(Context context, aa aaVar, kc.a aVar) {
        HashMap map = new HashMap();
        if (aVar != null) {
            map.putAll(aVar.a());
        }
        a(context, aaVar, kc.b.ADAPTER_REQUEST, map);
    }

    public final void b(Context context, aa aaVar) {
        b(context, aaVar, null);
    }

    public final void b(Context context, aa aaVar, kc.a aVar) {
        HashMap map = new HashMap();
        if (aVar != null) {
            map.putAll(aVar.a());
        }
        map.put("status", kc.c.SUCCESS.a());
        a(context, aaVar, kc.b.ADAPTER_RESPONSE, map);
    }

    public final void c(Context context, aa aaVar) {
        HashMap map = new HashMap();
        map.put("reward_info", br.a(aaVar));
        a(context, aaVar, kc.b.REWARD, map);
    }

    private void a(Context context, aa aaVar, kc.b bVar, Map<String, Object> map) {
        Map<String, Object> mapA = a(aaVar);
        mapA.putAll(map);
        ka.a(context).a(new kc(bVar, mapA));
    }

    private Map<String, Object> a(aa aaVar) {
        HashMap map = new HashMap();
        map.put("block_id", aaVar.d());
        map.put("adapter", "Yandex");
        com.yandex.mobile.ads.b bVarA = aaVar.a();
        map.put("ad_type", bVarA != null ? bVarA.a() : null);
        map.putAll(dv.a(this.b.c()));
        if (aaVar.s() instanceof alf) {
            map.put("native_ad_type", a(((alf) aaVar.s()).c()));
        }
        fl flVar = new fl(map);
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, aaVar.l());
        return flVar.a();
    }

    private static String a(List<ale> list) {
        NativeAdType nativeAdTypeB;
        return (list == null || list.isEmpty() || (nativeAdTypeB = list.get(0).b()) == null) ? "" : nativeAdTypeB.getValue();
    }
}
