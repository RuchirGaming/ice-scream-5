package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.AdRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class dy<T> implements kd<hg, aa<T>> {
    private final dv a = new dv();
    private final dw b = new dw();

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(aro aroVar, int i, hg hgVar) {
        return new kc(kc.b.RESPONSE, a(hgVar, aroVar, i));
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(hg hgVar) {
        return new kc(kc.b.REQUEST, a(hgVar));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    protected Map<String, Object> a(hg hgVar) {
        HashMap map = new HashMap();
        a(map, hgVar);
        map.put("block_id", hgVar.d());
        map.put("ad_type", hgVar.a().a());
        map.put("is_passback", Boolean.valueOf(hgVar.m() == fb.a.b));
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    protected Map<String, Object> a(hg hgVar, aro<aa<T>> aroVar, int i) {
        String str;
        HashMap map = new HashMap();
        fl flVar = new fl(new HashMap());
        flVar.a("block_id", hgVar.d());
        flVar.a("ad_type", hgVar.a().a());
        if (aroVar != null && aroVar.a != null && aroVar.a.q() == null) {
            flVar.a("ad_type_format", aroVar.a.b());
            flVar.a("product_type", aroVar.a.c());
        }
        flVar.a(i == -1 ? "error_code" : "code", Integer.valueOf(i));
        if (aroVar == null || aroVar.a == null) {
            str = "empty";
        } else if (aroVar.a.q() != null) {
            str = "mediation";
        } else if (aroVar.a.s() != null) {
            str = "ad";
        } else {
            str = "empty";
        }
        flVar.a("response_type", str);
        map.putAll(flVar.a());
        a(map, hgVar);
        return map;
    }

    private static void a(Map<String, Object> map, hg hgVar) {
        AdRequest adRequestC = hgVar.c();
        if (adRequestC != null) {
            map.putAll(dv.a(adRequestC));
        }
    }
}
