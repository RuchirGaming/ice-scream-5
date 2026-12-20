package com.fyber.inneractive.sdk.player.c.d.f;

import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements com.fyber.inneractive.sdk.player.c.d.f {
    public static final com.fyber.inneractive.sdk.player.c.d.i a = new com.fyber.inneractive.sdk.player.c.d.i() { // from class: com.fyber.inneractive.sdk.player.c.d.f.c.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new c()};
        }
    };
    private static final int b = com.fyber.inneractive.sdk.player.c.k.t.e("ID3");
    private final long c;
    private final com.fyber.inneractive.sdk.player.c.k.k d;
    private d e;
    private boolean f;

    public c() {
        this((byte) 0);
    }

    private c(byte b2) {
        this.c = 0L;
        this.d = new com.fyber.inneractive.sdk.player.c.k.k(200);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        com.fyber.inneractive.sdk.player.c.k.k kVar = new com.fyber.inneractive.sdk.player.c.k.k(10);
        com.fyber.inneractive.sdk.player.c.k.j jVar = new com.fyber.inneractive.sdk.player.c.k.j(kVar.a);
        int i = 0;
        while (true) {
            gVar.c(kVar.a, 0, 10);
            kVar.c(0);
            if (kVar.g() != b) {
                break;
            }
            kVar.d(3);
            int iM = kVar.m();
            i += iM + 10;
            gVar.c(iM);
        }
        gVar.a();
        gVar.c(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                gVar.c(kVar.a, 0, 2);
                kVar.c(0);
                if ((kVar.e() & 65526) != 65520) {
                    break;
                }
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                gVar.c(kVar.a, 0, 4);
                jVar.a(14);
                int iC = jVar.c(13);
                if (iC <= 6) {
                    return false;
                }
                gVar.c(iC - 6);
                i4 += iC;
            }
            gVar.a();
            i2++;
            if (i2 - i >= 8192) {
                return false;
            }
            gVar.c(i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar) {
        d dVar = new d();
        this.e = dVar;
        dVar.a(hVar, new v.d(0, 1));
        hVar.b();
        hVar.a(new com.fyber.inneractive.sdk.player.c.d.m.a(C.TIME_UNSET));
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        this.f = false;
        this.e.c();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(com.fyber.inneractive.sdk.player.c.d.g gVar, com.fyber.inneractive.sdk.player.c.d.l lVar) throws InterruptedException, IOException {
        int iA = gVar.a(this.d.a, 0, 200);
        if (iA == -1) {
            return -1;
        }
        this.d.c(0);
        this.d.b(iA);
        if (!this.f) {
            this.e.a = this.c;
            this.f = true;
        }
        this.e.a(this.d);
        return 0;
    }
}
