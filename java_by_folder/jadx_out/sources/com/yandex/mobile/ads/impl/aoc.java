package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aoc extends dy<alf> {
    private final aod a = new aod();

    @Override // com.yandex.mobile.ads.impl.dy
    protected final Map<String, Object> a(hg hgVar) {
        Map<String, Object> mapA = super.a(hgVar);
        mapA.put("image_loading_automatically", Boolean.valueOf(hgVar.p()));
        String[] strArrJ = hgVar.j();
        if (strArrJ != null && strArrJ.length > 0) {
            mapA.put("image_sizes", hgVar.j());
        }
        return mapA;
    }

    @Override // com.yandex.mobile.ads.impl.dy
    protected final Map<String, Object> a(hg hgVar, aro<aa<alf>> aroVar, int i) {
        kc.c cVar;
        Map<String, Object> mapA = super.a(hgVar, aroVar, i);
        if (204 == i) {
            cVar = kc.c.NO_ADS;
        } else if (aroVar == null || aroVar.a == null || i != 200) {
            cVar = kc.c.ERROR;
        } else {
            aa<alf> aaVar = aroVar.a;
            alf alfVarS = aaVar.s();
            if (alfVarS != null) {
                cVar = (kc.c) alfVarS.a().get("status");
            } else {
                cVar = aaVar.q() == null ? kc.c.ERROR : null;
            }
        }
        if (cVar != null) {
            mapA.put("status", cVar.a());
        }
        if (aroVar != null && aroVar.a != null) {
            List<String> listA = aod.a(aroVar.a);
            if (!listA.isEmpty()) {
                mapA.put("image_sizes", listA.toArray(new String[listA.size()]));
            }
            List<String> listB = aod.b(aroVar.a);
            if (!listB.isEmpty()) {
                mapA.put("native_ad_types", listB.toArray(new String[listB.size()]));
            }
        }
        return mapA;
    }
}
