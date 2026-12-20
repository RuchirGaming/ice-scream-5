package com.fyber.inneractive.sdk.player.c.d.f;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class t implements q {
    private com.fyber.inneractive.sdk.player.c.k.r a;
    private com.fyber.inneractive.sdk.player.c.d.n b;
    private boolean c;

    @Override // com.fyber.inneractive.sdk.player.c.d.f.q
    public final void a(com.fyber.inneractive.sdk.player.c.k.r rVar, com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        this.a = rVar;
        dVar.a();
        com.fyber.inneractive.sdk.player.c.d.n nVarA = hVar.a(dVar.b());
        this.b = nVarA;
        nVarA.a(com.fyber.inneractive.sdk.player.c.h.a(dVar.c(), MimeTypes.APPLICATION_SCTE35, (com.fyber.inneractive.sdk.player.c.c.a) null));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.q
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        boolean z = this.c;
        long j = C.TIME_UNSET;
        if (!z) {
            if (this.a.a() == C.TIME_UNSET) {
                return;
            }
            this.b.a(com.fyber.inneractive.sdk.player.c.h.a(MimeTypes.APPLICATION_SCTE35, this.a.a()));
            this.c = true;
        }
        int iB = kVar.b();
        this.b.a(kVar, iB);
        com.fyber.inneractive.sdk.player.c.d.n nVar = this.b;
        com.fyber.inneractive.sdk.player.c.k.r rVar = this.a;
        if (rVar.b != C.TIME_UNSET) {
            j = rVar.b;
        } else if (rVar.a != Long.MAX_VALUE) {
            j = rVar.a;
        }
        nVar.a(j, 1, iB, 0, null);
    }
}
