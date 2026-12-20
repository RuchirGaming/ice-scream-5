package com.fyber.inneractive.sdk.player.c.j;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class t implements g {
    private final g a;
    private final f b;

    public t(g gVar, f fVar) {
        this.a = (g) com.fyber.inneractive.sdk.player.c.k.a.a(gVar);
        this.b = (f) com.fyber.inneractive.sdk.player.c.k.a.a(fVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(i iVar) throws IOException {
        long jA = this.a.a(iVar);
        if (iVar.e == -1 && jA != -1) {
            iVar = new i(iVar.a, iVar.c, iVar.d, jA, iVar.f, iVar.g);
        }
        this.b.a(iVar);
        return jA;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws IOException {
        int iA = this.a.a(bArr, i, i2);
        if (iA > 0) {
            this.b.a(bArr, i, iA);
        }
        return iA;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final Uri a() {
        return this.a.a();
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final void b() throws IOException {
        try {
            this.a.b();
        } finally {
            this.b.a();
        }
    }
}
