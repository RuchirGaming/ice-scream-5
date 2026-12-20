package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bq {
    private final hg a;
    private final dv b = new dv();
    private final aa c;

    public bq(hg hgVar, aa aaVar) {
        this.a = hgVar;
        this.c = aaVar;
    }

    public final void a(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.CLICK, bvVar, map);
    }

    public final void b(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.IMPRESSION_TRACKING_START, bvVar, map);
        a(context, kc.b.IMPRESSION_TRACKING_SUCCESS, bvVar, map);
    }

    public final void c(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.ADAPTER_AUTO_REFRESH, bvVar, map);
    }

    public final void a(Context context, bv bvVar) {
        a(context, kc.b.ADAPTER_REQUEST, bvVar, Collections.emptyMap());
    }

    public final void d(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.ADAPTER_RESPONSE, bvVar, map);
    }

    public final void e(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.ADAPTER_ACTION, bvVar, map);
    }

    public final void f(Context context, bv bvVar, Map<String, Object> map) {
        a(context, kc.b.ADAPTER_INVALID, bvVar, map);
    }

    public final void a(Context context, bv bvVar, aa aaVar) {
        HashMap map = new HashMap();
        map.put("reward_info", br.a(aaVar));
        a(context, kc.b.REWARD, bvVar, map);
    }

    private void a(Context context, kc.b bVar, bv bvVar, Map<String, Object> map) {
        Map<String, Object> mapA = a(bvVar);
        mapA.putAll(map);
        ka.a(context).a(new kc(bVar, mapA));
    }

    private Map<String, Object> a(bv bvVar) {
        HashMap map = new HashMap();
        map.put("block_id", this.a.d());
        map.put("ad_type", this.a.a().a());
        map.put("adapter", bvVar.a());
        map.put("adapter_parameters", bvVar.b());
        map.putAll(dv.a(this.a.c()));
        fl flVar = new fl(map);
        aa aaVar = this.c;
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, aaVar != null ? aaVar.l() : null);
        return flVar.a();
    }
}
