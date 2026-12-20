package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.video.models.vmap.Vmap;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awo implements kd<ata, Vmap> {
    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(aro<Vmap> aroVar, int i, ata ataVar) {
        ata ataVar2 = ataVar;
        HashMap map = new HashMap();
        map.put("page_id", ataVar2.c());
        map.put("category_id", ataVar2.b());
        if (i != -1) {
            map.put("code", Integer.valueOf(i));
        }
        return new kc(kc.b.VMAP_RESPONSE, map);
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(ata ataVar) {
        ata ataVar2 = ataVar;
        HashMap map = new HashMap();
        map.put("page_id", ataVar2.c());
        map.put("category_id", ataVar2.b());
        return new kc(kc.b.VMAP_REQUEST, map);
    }
}
