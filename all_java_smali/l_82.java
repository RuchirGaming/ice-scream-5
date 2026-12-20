package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.aj;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class l extends a {
    l(Map<String, String> map, com.fyber.inneractive.sdk.m.d dVar, aj ajVar) {
        super(map, dVar, ajVar);
    }

    @Override // com.fyber.inneractive.sdk.mraid.b
    public final void d() {
        String strB = b("url");
        IAlog.a("IAmraidActionOpen: opening Internal Browser For Url: %s", strB);
        if (this.c != null) {
            com.fyber.inneractive.sdk.util.u.a aVarC = this.c.c(strB, this.d);
            if (aVarC.a == com.fyber.inneractive.sdk.util.u.c.FAILED) {
                this.c.a(f.a.OPEN, aVarC.b == null ? "unknown error" : aVarC.b.getMessage());
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.a
    public final void c() {
        super.c();
        if (this.c != null) {
            this.c.a(f.a.OPEN, "No native click was detected in a timely fashion");
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.a
    public final String a() {
        return b("url");
    }
}
