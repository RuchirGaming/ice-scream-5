package com.yandex.mobile.ads.impl;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class el implements ek {
    private final kc.c a;
    private final String b;

    public el(kc.c cVar, String str) {
        this.a = cVar;
        this.b = str;
    }

    @Override // com.yandex.mobile.ads.impl.ek
    public final Map<String, Object> a(long j) {
        fl flVar = new fl(new HashMap());
        flVar.a("adapter", this.b);
        flVar.a("status", this.a.a());
        flVar.a(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
        return flVar.a();
    }
}
