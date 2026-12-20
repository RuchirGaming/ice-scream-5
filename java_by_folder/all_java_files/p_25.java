package com.fyber.inneractive.sdk.player.c.d.f;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class p implements com.fyber.inneractive.sdk.player.c.d.f {
    public static final com.fyber.inneractive.sdk.player.c.d.i a = new com.fyber.inneractive.sdk.player.c.d.i() { // from class: com.fyber.inneractive.sdk.player.c.d.f.p.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new p()};
        }
    };
    private final com.fyber.inneractive.sdk.player.c.k.r b;
    private final SparseArray<a> c;
    private final com.fyber.inneractive.sdk.player.c.k.k d;
    private boolean e;
    private boolean f;
    private boolean g;
    private com.fyber.inneractive.sdk.player.c.d.h h;

    public p() {
        this(new com.fyber.inneractive.sdk.player.c.k.r(0L));
    }

    private p(com.fyber.inneractive.sdk.player.c.k.r rVar) {
        this.b = rVar;
        this.d = new com.fyber.inneractive.sdk.player.c.k.k(4096);
        this.c = new SparseArray<>();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        byte[] bArr = new byte[14];
        gVar.c(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        gVar.c(bArr[13] & 7);
        gVar.c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar) {
        this.h = hVar;
        hVar.a(new com.fyber.inneractive.sdk.player.c.d.m.a(C.TIME_UNSET));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        this.b.b = C.TIME_UNSET;
        for (int i = 0; i < this.c.size(); i++) {
            a aVarValueAt = this.c.valueAt(i);
            aVarValueAt.f = false;
            aVarValueAt.a.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(com.fyber.inneractive.sdk.player.c.d.g gVar, com.fyber.inneractive.sdk.player.c.d.l lVar) throws InterruptedException, IOException {
        if (!gVar.b(this.d.a, 0, 4, true)) {
            return -1;
        }
        this.d.c(0);
        int iJ = this.d.j();
        if (iJ == 441) {
            return -1;
        }
        if (iJ == 442) {
            gVar.c(this.d.a, 0, 10);
            this.d.c(9);
            gVar.b((this.d.d() & 7) + 14);
            return 0;
        }
        if (iJ == 443) {
            gVar.c(this.d.a, 0, 2);
            this.d.c(0);
            gVar.b(this.d.e() + 6);
            return 0;
        }
        if (((iJ & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            gVar.b(1);
            return 0;
        }
        int i = iJ & 255;
        a aVar = this.c.get(i);
        if (!this.e) {
            if (aVar == null) {
                h iVar = null;
                if (!this.f && i == 189) {
                    iVar = new b();
                    this.f = true;
                } else if (!this.f && (i & 224) == 192) {
                    iVar = new m();
                    this.f = true;
                } else if (!this.g && (i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    iVar = new i();
                    this.g = true;
                }
                if (iVar != null) {
                    iVar.a(this.h, new v.d(i, 256));
                    aVar = new a(iVar, this.b);
                    this.c.put(i, aVar);
                }
            }
            if ((this.f && this.g) || gVar.c() > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                this.e = true;
                this.h.b();
            }
        }
        gVar.c(this.d.a, 0, 2);
        this.d.c(0);
        int iE = this.d.e() + 6;
        if (aVar == null) {
            gVar.b(iE);
        } else {
            this.d.a(iE);
            gVar.b(this.d.a, 0, iE);
            this.d.c(6);
            com.fyber.inneractive.sdk.player.c.k.k kVar = this.d;
            kVar.a(aVar.c.a, 0, 3);
            aVar.c.a(0);
            aVar.c.b(8);
            aVar.d = aVar.c.a();
            aVar.e = aVar.c.a();
            aVar.c.b(6);
            aVar.g = aVar.c.c(8);
            kVar.a(aVar.c.a, 0, aVar.g);
            aVar.c.a(0);
            aVar.h = 0L;
            if (aVar.d) {
                aVar.c.b(4);
                long jC = ((long) aVar.c.c(3)) << 30;
                aVar.c.b(1);
                long jC2 = jC | ((long) (aVar.c.c(15) << 15));
                aVar.c.b(1);
                long jC3 = jC2 | ((long) aVar.c.c(15));
                aVar.c.b(1);
                if (!aVar.f && aVar.e) {
                    aVar.c.b(4);
                    long jC4 = ((long) aVar.c.c(3)) << 30;
                    aVar.c.b(1);
                    long jC5 = jC4 | ((long) (aVar.c.c(15) << 15));
                    aVar.c.b(1);
                    long jC6 = ((long) aVar.c.c(15)) | jC5;
                    aVar.c.b(1);
                    aVar.b.a(jC6);
                    aVar.f = true;
                }
                aVar.h = aVar.b.a(jC3);
            }
            aVar.a.a(aVar.h, true);
            aVar.a.a(kVar);
            aVar.a.b();
            com.fyber.inneractive.sdk.player.c.k.k kVar2 = this.d;
            kVar2.b(kVar2.c());
        }
        return 0;
    }

    private static final class a {
        final h a;
        final com.fyber.inneractive.sdk.player.c.k.r b;
        final com.fyber.inneractive.sdk.player.c.k.j c = new com.fyber.inneractive.sdk.player.c.k.j(new byte[64]);
        boolean d;
        boolean e;
        boolean f;
        int g;
        long h;

        public a(h hVar, com.fyber.inneractive.sdk.player.c.k.r rVar) {
            this.a = hVar;
            this.b = rVar;
        }
    }
}
