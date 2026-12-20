package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class in extends ik<Void> {
    private final fb c;
    private final ev d;
    private final fi e;
    private final String f;

    @Override // com.tapjoy.internal.bv
    public final String c() {
        return "api/v1/tokens";
    }

    private in(fb fbVar, ev evVar, fi fiVar, String str) {
        this.c = fbVar;
        this.d = evVar;
        this.e = fiVar;
        this.f = str;
    }

    public in(fc fcVar, String str) {
        this(fcVar.d, fcVar.e, fcVar.f, str);
    }

    @Override // com.tapjoy.internal.ik, com.tapjoy.internal.bv
    public final Map<String, Object> e() {
        Map<String, Object> mapE = super.e();
        mapE.put(TJAdUnitConstants.String.VIDEO_INFO, new bh(hr.a(this.c)));
        mapE.put(TapjoyConstants.TJC_APP_PLACEMENT, new bh(hr.a(this.d)));
        mapE.put("user", new bh(hr.a(this.e)));
        if (!ag.a(this.f)) {
            mapE.put("push_token", this.f);
        }
        return mapE;
    }
}
