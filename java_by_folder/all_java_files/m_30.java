package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.aj;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class m extends a {
    public m(Map<String, String> map, com.fyber.inneractive.sdk.m.d dVar, aj ajVar) {
        super(map, dVar, ajVar);
    }

    @Override // com.fyber.inneractive.sdk.mraid.b
    public final void d() {
        String strB = b("uri");
        if (strB != null && !"".equals(strB)) {
            this.c.a(strB);
        } else {
            this.c.a(f.a.PLAY_VIDEO, "Video can't be played with null or empty URL");
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.a
    public final String a() {
        return b("uri");
    }
}
