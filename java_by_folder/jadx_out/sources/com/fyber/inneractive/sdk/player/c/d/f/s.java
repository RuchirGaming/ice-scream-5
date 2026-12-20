package com.fyber.inneractive.sdk.player.c.d.f;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class s {
    private final List<com.fyber.inneractive.sdk.player.c.h> a;
    private final com.fyber.inneractive.sdk.player.c.d.n[] b;

    public s(List<com.fyber.inneractive.sdk.player.c.h> list) {
        this.a = list;
        this.b = new com.fyber.inneractive.sdk.player.c.d.n[list.size()];
    }

    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            com.fyber.inneractive.sdk.player.c.d.n nVarA = hVar.a(dVar.b());
            com.fyber.inneractive.sdk.player.c.h hVar2 = this.a.get(i);
            String str = hVar2.f;
            com.fyber.inneractive.sdk.player.c.k.a.a(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            nVarA.a(com.fyber.inneractive.sdk.player.c.h.a(hVar2.a != null ? hVar2.a : dVar.c(), str, hVar2.x, hVar2.y, hVar2.z));
            this.b[i] = nVarA;
        }
    }

    public final void a(long j, com.fyber.inneractive.sdk.player.c.k.k kVar) {
        com.fyber.inneractive.sdk.player.c.h.a.a.a(j, kVar, this.b);
    }
}
