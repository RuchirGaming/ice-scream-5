package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.aj;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class e extends a {
    e(Map<String, String> map, com.fyber.inneractive.sdk.m.d dVar, aj ajVar) {
        super(map, dVar, ajVar);
    }

    @Override // com.fyber.inneractive.sdk.mraid.b
    public final void d() {
        int iA = a("w");
        int iA2 = a("h");
        this.c.a(b("url"), iA <= 0 ? -1 : iA, iA2 <= 0 ? -1 : iA2, c("shouldUseCustomClose"), c("lockOrientation"));
    }

    @Override // com.fyber.inneractive.sdk.mraid.a
    public final String a() {
        return b("url");
    }
}
