package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dl implements dd {
    private final com.yandex.mobile.ads.mediation.base.b a = new com.yandex.mobile.ads.mediation.base.b();
    private final bj b;

    public dl(bj bjVar) {
        this.b = bjVar;
    }

    @Override // com.yandex.mobile.ads.impl.dd
    public final Map<String, Object> a() {
        fl flVar = new fl(new HashMap());
        bj bjVar = this.b;
        if (bjVar != null) {
            bv bvVarB = bjVar.b();
            com.yandex.mobile.ads.mediation.base.a aVarA = this.b.a();
            flVar.a("adapter", bvVarB.a());
            flVar.a("adapter_parameters", bvVarB.b());
            flVar.a(new HashMap(com.yandex.mobile.ads.mediation.base.b.a(aVarA)));
        }
        return flVar.a();
    }
}
