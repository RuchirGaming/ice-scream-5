package com.yandex.mobile.ads.impl;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dg {
    private final dd a;
    private final com.yandex.mobile.ads.b b;
    private final df c;
    private kc.a d;
    private final String e;

    public dg(de deVar, com.yandex.mobile.ads.b bVar, String str) {
        this.a = deVar.a();
        this.c = deVar.b();
        this.b = bVar;
        this.e = str;
    }

    public final void a(kc.a aVar) {
        this.d = aVar;
    }

    final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        flVar.a("ad_type", this.b.a());
        flVar.a(IronSourceConstants.EVENTS_ERROR_REASON, "no_view_for_asset");
        flVar.b("ad_id", this.e);
        flVar.a(this.a.a());
        flVar.a(this.c.a());
        flVar.a(this.d.a());
        return flVar.a();
    }
}
