package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.aj;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class n extends b {
    @Override // com.fyber.inneractive.sdk.mraid.b
    public final boolean b() {
        return true;
    }

    n(Map<String, String> map, com.fyber.inneractive.sdk.m.d dVar, aj ajVar) {
        super(map, dVar, ajVar);
    }

    @Override // com.fyber.inneractive.sdk.mraid.b
    public final void d() {
        int iA = a("w");
        int iA2 = a("h");
        int iA3 = a("offsetX");
        int iA4 = a("offsetY");
        boolean zC = c("allowOffscreen");
        b("customClosePosition");
        if (iA <= 0) {
            iA = this.c.y;
        }
        int i = iA;
        if (iA2 <= 0) {
            iA2 = this.c.z;
        }
        this.c.a(i, iA2, iA3, iA4, zC);
    }
}
