package com.fyber.inneractive.sdk.player.c.d.a;

import android.util.Pair;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.h;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class a extends d {
    private static final int[] a = {5512, 11025, 22050, 44100};
    private boolean c;
    private boolean d;
    private int e;

    public a(n nVar) {
        super(nVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.a.d
    protected final boolean a(k kVar) throws d.a {
        if (!this.c) {
            int iD = kVar.d();
            int i = (iD >> 4) & 15;
            this.e = i;
            if (i == 2) {
                this.b.a(h.a(null, MimeTypes.AUDIO_MPEG, -1, -1, 1, a[(iD >> 2) & 3], null, null, null));
                this.d = true;
            } else if (i == 7 || i == 8) {
                this.b.a(h.a(null, this.e == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW, -1, -1, 1, 8000, (iD & 1) == 1 ? 2 : 3, null, null, 0, null));
                this.d = true;
            } else if (i != 10) {
                throw new d.a("Audio format not supported: " + this.e);
            }
            this.c = true;
        } else {
            kVar.d(1);
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.a.d
    protected final void a(k kVar, long j) {
        if (this.e == 2) {
            int iB = kVar.b();
            this.b.a(kVar, iB);
            this.b.a(j, 1, iB, 0, null);
            return;
        }
        int iD = kVar.d();
        if (iD == 0 && !this.d) {
            int iB2 = kVar.b();
            byte[] bArr = new byte[iB2];
            kVar.a(bArr, 0, iB2);
            Pair<Integer, Integer> pairA = com.fyber.inneractive.sdk.player.c.k.c.a(bArr);
            this.b.a(h.a(null, MimeTypes.AUDIO_AAC, -1, -1, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArr), null, null));
            this.d = true;
            return;
        }
        if (this.e != 10 || iD == 1) {
            int iB3 = kVar.b();
            this.b.a(kVar, iB3);
            this.b.a(j, 1, iB3, 0, null);
        }
    }
}
