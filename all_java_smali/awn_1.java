package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.yandex.mobile.ads.video.VastRequestConfiguration;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awn implements kd<VastRequestConfiguration, atg> {
    private final com.yandex.mobile.ads.video.models.vmap.b a;

    public awn(com.yandex.mobile.ads.video.models.vmap.b bVar) {
        this.a = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(aro<atg> aroVar, int i, VastRequestConfiguration vastRequestConfiguration) {
        HashMap map = new HashMap();
        String strB = this.a.b();
        String strC = this.a.c();
        if (TextUtils.isEmpty(strC)) {
            strC = "null";
        }
        map.put("page_id", strC);
        if (TextUtils.isEmpty(strB)) {
            strB = "null";
        }
        map.put("imp_id", strB);
        if (i != -1) {
            map.put("code", Integer.valueOf(i));
        }
        return new kc(kc.b.VAST_RESPONSE, map);
    }

    @Override // com.yandex.mobile.ads.impl.kd
    public final /* synthetic */ kc a(VastRequestConfiguration vastRequestConfiguration) {
        HashMap map = new HashMap();
        String strB = this.a.b();
        String strC = this.a.c();
        if (TextUtils.isEmpty(strC)) {
            strC = "null";
        }
        map.put("page_id", strC);
        if (TextUtils.isEmpty(strB)) {
            strB = "null";
        }
        map.put("imp_id", strB);
        return new kc(kc.b.VAST_REQUEST, map);
    }
}
