package com.yandex.mobile.ads.impl;

import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class abv implements kc.a {
    private aa<String> a;

    public final void a(aa<String> aaVar) {
        this.a = aaVar;
    }

    @Override // com.yandex.mobile.ads.impl.kc.a
    public final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        aa<String> aaVar = this.a;
        if (aaVar != null) {
            String strN = aaVar.n();
            flVar.b("ad_id", strN != null ? Collections.singletonList(strN) : null);
            flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.a.l());
            flVar.b("server_log_id", this.a.p());
            if (!this.a.B()) {
                flVar.a("ad_type_format", this.a.b());
                flVar.a("product_type", this.a.c());
            }
        }
        return flVar.a();
    }
}
