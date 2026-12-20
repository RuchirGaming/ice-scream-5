package com.yandex.mobile.ads.impl;

import com.applovin.impl.adview.activity.FullscreenAdService;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dk implements df {
    private final aa a;

    public dk(aa aaVar) {
        this.a = aaVar;
    }

    @Override // com.yandex.mobile.ads.impl.df
    public final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        flVar.a(FullscreenAdService.DATA_KEY_AD_SOURCE, this.a.l());
        flVar.a("block_id", this.a.d());
        flVar.b("server_log_id", this.a.p());
        return flVar.a();
    }
}
