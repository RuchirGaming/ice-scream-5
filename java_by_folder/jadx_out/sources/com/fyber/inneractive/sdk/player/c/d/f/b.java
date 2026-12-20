package com.fyber.inneractive.sdk.player.c.d.f;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b implements h {
    long a;
    private final com.fyber.inneractive.sdk.player.c.k.j b;
    private final com.fyber.inneractive.sdk.player.c.k.k c;
    private final String d;
    private String e;
    private com.fyber.inneractive.sdk.player.c.d.n f;
    private int g;
    private int h;
    private boolean i;
    private long j;
    private com.fyber.inneractive.sdk.player.c.h k;
    private int l;

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void b() {
    }

    public b() {
        this(null);
    }

    public b(String str) {
        com.fyber.inneractive.sdk.player.c.k.j jVar = new com.fyber.inneractive.sdk.player.c.k.j(new byte[8]);
        this.b = jVar;
        this.c = new com.fyber.inneractive.sdk.player.c.k.k(jVar.a);
        this.g = 0;
        this.d = str;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a() {
        this.g = 0;
        this.h = 0;
        this.i = false;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        dVar.a();
        this.e = dVar.c();
        this.f = hVar.a(dVar.b());
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(long j, boolean z) {
        this.a = j;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        boolean z;
        while (kVar.b() > 0) {
            int i = this.g;
            if (i == 0) {
                while (true) {
                    if (kVar.b() <= 0) {
                        z = false;
                        break;
                    }
                    if (!this.i) {
                        this.i = kVar.d() == 11;
                    } else {
                        int iD = kVar.d();
                        if (iD == 119) {
                            this.i = false;
                            z = true;
                            break;
                        }
                        this.i = iD == 11;
                    }
                }
                if (z) {
                    this.g = 1;
                    this.c.a[0] = Ascii.VT;
                    this.c.a[1] = 119;
                    this.h = 2;
                }
            } else if (i == 1) {
                byte[] bArr = this.c.a;
                int iMin = Math.min(kVar.b(), 8 - this.h);
                kVar.a(bArr, this.h, iMin);
                int i2 = this.h + iMin;
                this.h = i2;
                if (i2 == 8) {
                    this.b.a(0);
                    com.fyber.inneractive.sdk.player.c.a.a.C0098a c0098aA = com.fyber.inneractive.sdk.player.c.a.a.a(this.b);
                    if (this.k == null || c0098aA.c != this.k.r || c0098aA.b != this.k.s || c0098aA.a != this.k.f) {
                        com.fyber.inneractive.sdk.player.c.h hVarA = com.fyber.inneractive.sdk.player.c.h.a(this.e, c0098aA.a, -1, -1, c0098aA.c, c0098aA.b, null, null, this.d);
                        this.k = hVarA;
                        this.f.a(hVarA);
                    }
                    this.l = c0098aA.d;
                    this.j = (((long) c0098aA.e) * 1000000) / ((long) this.k.s);
                    this.c.c(0);
                    this.f.a(this.c, 8);
                    this.g = 2;
                }
            } else if (i == 2) {
                int iMin2 = Math.min(kVar.b(), this.l - this.h);
                this.f.a(kVar, iMin2);
                int i3 = this.h + iMin2;
                this.h = i3;
                int i4 = this.l;
                if (i3 == i4) {
                    this.f.a(this.a, 1, i4, 0, null);
                    this.a += this.j;
                    this.g = 0;
                }
            }
        }
    }
}
