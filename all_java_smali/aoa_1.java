package com.yandex.mobile.ads.impl;

import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aoa implements kc.a {
    private final aod a = new aod();
    private aa<alf> b;

    public final void a(aa<alf> aaVar) {
        this.b = aaVar;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        aa<alf> aaVar = this.b;
        if (aaVar != null) {
            List<String> listA = aod.a(aaVar);
            if (!listA.isEmpty()) {
                flVar.b("image_sizes", listA);
            }
            List<String> listB = aod.b(this.b);
            if (!listB.isEmpty()) {
                flVar.b("native_ad_types", listB);
            }
            List<String> listC = aod.c(this.b);
            if (!listC.isEmpty()) {
                flVar.b("ad_id", listC);
            }
            flVar.b("server_log_id", this.b.p());
            flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.b.l());
            if (!this.b.B()) {
                flVar.a("ad_type_format", this.b.b());
                flVar.a("product_type", this.b.c());
            }
        }
        return flVar.a();
    }
}
