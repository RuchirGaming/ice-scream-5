package com.fyber.inneractive.sdk.player.c.d.f;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class l implements h {
    private final com.fyber.inneractive.sdk.player.c.k.k a = new com.fyber.inneractive.sdk.player.c.k.k(10);
    private com.fyber.inneractive.sdk.player.c.d.n b;
    private boolean c;
    private long d;
    private int e;
    private int f;

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a() {
        this.c = false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        dVar.a();
        com.fyber.inneractive.sdk.player.c.d.n nVarA = hVar.a(dVar.b());
        this.b = nVarA;
        nVarA.a(com.fyber.inneractive.sdk.player.c.h.a(dVar.c(), MimeTypes.APPLICATION_ID3, (com.fyber.inneractive.sdk.player.c.c.a) null));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(long j, boolean z) {
        if (z) {
            this.c = true;
            this.d = j;
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        if (this.c) {
            int iB = kVar.b();
            int i = this.f;
            if (i < 10) {
                int iMin = Math.min(iB, 10 - i);
                System.arraycopy(kVar.a, kVar.b, this.a.a, this.f, iMin);
                if (this.f + iMin == 10) {
                    this.a.c(0);
                    if (73 != this.a.d() || 68 != this.a.d() || 51 != this.a.d()) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.c = false;
                        return;
                    } else {
                        this.a.d(3);
                        this.e = this.a.m() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iB, this.e - this.f);
            this.b.a(kVar, iMin2);
            this.f += iMin2;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void b() {
        int i;
        if (this.c && (i = this.e) != 0 && this.f == i) {
            this.b.a(this.d, 1, i, 0, null);
            this.c = false;
        }
    }
}
