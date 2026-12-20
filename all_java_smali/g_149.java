package com.fyber.inneractive.sdk.player.c.d.d;

import android.support.v4.media.session.PlaybackStateCompat;
import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class g implements com.fyber.inneractive.sdk.player.c.d.f, m {
    public static final com.fyber.inneractive.sdk.player.c.d.i a = new com.fyber.inneractive.sdk.player.c.d.i() { // from class: com.fyber.inneractive.sdk.player.c.d.d.g.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new g()};
        }
    };
    private static final int b = t.e("qt  ");
    private int g;
    private int h;
    private long i;
    private int j;
    private com.fyber.inneractive.sdk.player.c.k.k k;
    private int l;
    private int m;
    private com.fyber.inneractive.sdk.player.c.d.h n;
    private a[] o;
    private long p;
    private boolean q;
    private final com.fyber.inneractive.sdk.player.c.k.k e = new com.fyber.inneractive.sdk.player.c.k.k(16);
    private final Stack<com.fyber.inneractive.sdk.player.c.d.d.a.C0102a> f = new Stack<>();
    private final com.fyber.inneractive.sdk.player.c.k.k c = new com.fyber.inneractive.sdk.player.c.k.k(com.fyber.inneractive.sdk.player.c.k.i.a);
    private final com.fyber.inneractive.sdk.player.c.k.k d = new com.fyber.inneractive.sdk.player.c.k.k(4);

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final boolean d_() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        return h.b(gVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar) {
        this.n = hVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        this.f.clear();
        this.j = 0;
        this.l = 0;
        this.m = 0;
        if (j == 0) {
            c();
            return;
        }
        a[] aVarArr = this.o;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                l lVar = aVar.b;
                int iA = lVar.a(j2);
                if (iA == -1) {
                    iA = lVar.b(j2);
                }
                aVar.d = iA;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:102:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:104:0x021e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:107:0x0228  */
    /* JADX WARN: Code duplicated, block: B:141:0x026d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0270  */
    /* JADX WARN: Code duplicated, block: B:145:0x0274  */
    /* JADX WARN: Code duplicated, block: B:146:0x0276  */
    /* JADX WARN: Code duplicated, block: B:149:0x0283  */
    /* JADX WARN: Code duplicated, block: B:150:0x0285  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:158:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0193  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(com.fyber.inneractive.sdk.player.c.d.g gVar, com.fyber.inneractive.sdk.player.c.d.l lVar) throws InterruptedException, IOException {
        a[] aVarArr;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        long jC;
        while (true) {
            int i3 = this.g;
            if (i3 == 0) {
                if (this.j == 0) {
                    if (gVar.a(this.e.a, 0, 8, true)) {
                        this.j = 8;
                        this.e.c(0);
                        this.i = this.e.h();
                        this.h = this.e.j();
                        if (this.i == 1) {
                            gVar.b(this.e.a, 8, 8);
                            this.j += 8;
                            this.i = this.e.p();
                        }
                        i = this.h;
                        if (i != com.fyber.inneractive.sdk.player.c.d.d.a.B) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            jC = (gVar.c() + this.i) - ((long) this.j);
                            this.f.add(new com.fyber.inneractive.sdk.player.c.d.d.a.C0102a(this.h, jC));
                            if (this.i == this.j) {
                                b(jC);
                            } else {
                                c();
                            }
                        } else {
                            i2 = this.h;
                            if (i2 != com.fyber.inneractive.sdk.player.c.d.d.a.R) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                if (this.j == 8) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                com.fyber.inneractive.sdk.player.c.k.a.b(z6);
                                if (this.i <= 2147483647L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                com.fyber.inneractive.sdk.player.c.k.a.b(z7);
                                this.k = new com.fyber.inneractive.sdk.player.c.k.k((int) this.i);
                                System.arraycopy(this.e.a, 0, this.k.a, 0, 8);
                                this.g = 1;
                            } else {
                                this.k = null;
                                this.g = 1;
                            }
                        }
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                } else {
                    if (this.i == 1) {
                        gVar.b(this.e.a, 8, 8);
                        this.j += 8;
                        this.i = this.e.p();
                    }
                    i = this.h;
                    if (i != com.fyber.inneractive.sdk.player.c.d.d.a.B || i == com.fyber.inneractive.sdk.player.c.d.d.a.D || i == com.fyber.inneractive.sdk.player.c.d.d.a.E || i == com.fyber.inneractive.sdk.player.c.d.d.a.F || i == com.fyber.inneractive.sdk.player.c.d.d.a.G || i == com.fyber.inneractive.sdk.player.c.d.d.a.P) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        jC = (gVar.c() + this.i) - ((long) this.j);
                        this.f.add(new com.fyber.inneractive.sdk.player.c.d.d.a.C0102a(this.h, jC));
                        if (this.i == this.j) {
                            b(jC);
                        } else {
                            c();
                        }
                    } else {
                        i2 = this.h;
                        if (i2 != com.fyber.inneractive.sdk.player.c.d.d.a.R || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.C || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.S || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.T || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.am || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.an || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.ao || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.Q || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.ap || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.aq || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.ar || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.as || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.at || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.O || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.a || i2 == com.fyber.inneractive.sdk.player.c.d.d.a.aA) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            if (this.j == 8) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            com.fyber.inneractive.sdk.player.c.k.a.b(z6);
                            if (this.i <= 2147483647L) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            com.fyber.inneractive.sdk.player.c.k.a.b(z7);
                            this.k = new com.fyber.inneractive.sdk.player.c.k.k((int) this.i);
                            System.arraycopy(this.e.a, 0, this.k.a, 0, 8);
                            this.g = 1;
                        } else {
                            this.k = null;
                            this.g = 1;
                        }
                    }
                    z8 = true;
                }
                if (!z8) {
                    return -1;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException();
                    }
                    long j = Long.MAX_VALUE;
                    int i4 = 0;
                    int i5 = -1;
                    while (true) {
                        aVarArr = this.o;
                        if (i4 >= aVarArr.length) {
                            break;
                        }
                        a aVar = aVarArr[i4];
                        int i6 = aVar.d;
                        if (i6 != aVar.b.a) {
                            long j2 = aVar.b.b[i6];
                            if (j2 < j) {
                                i5 = i4;
                                j = j2;
                            }
                        }
                        i4++;
                    }
                    if (i5 == -1) {
                        return -1;
                    }
                    a aVar2 = aVarArr[i5];
                    n nVar = aVar2.c;
                    int i7 = aVar2.d;
                    long j3 = aVar2.b.b[i7];
                    int i8 = aVar2.b.c[i7];
                    if (aVar2.a.g == 1) {
                        j3 += 8;
                        i8 -= 8;
                    }
                    long jC2 = (j3 - gVar.c()) + ((long) this.l);
                    if (jC2 < 0 || jC2 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        lVar.a = j3;
                        return 1;
                    }
                    gVar.b((int) jC2);
                    if (aVar2.a.k == 0) {
                        while (true) {
                            int i9 = this.l;
                            if (i9 >= i8) {
                                break;
                            }
                            int iA = nVar.a(gVar, i8 - i9, false);
                            this.l += iA;
                            this.m -= iA;
                        }
                    } else {
                        byte[] bArr = this.d.a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i10 = aVar2.a.k;
                        int i11 = 4 - aVar2.a.k;
                        while (this.l < i8) {
                            int i12 = this.m;
                            if (i12 == 0) {
                                gVar.b(this.d.a, i11, i10);
                                this.d.c(0);
                                this.m = this.d.n();
                                this.c.c(0);
                                nVar.a(this.c, 4);
                                this.l += 4;
                                i8 += i11;
                            } else {
                                int iA2 = nVar.a(gVar, i12, false);
                                this.l += iA2;
                                this.m -= iA2;
                            }
                        }
                    }
                    nVar.a(aVar2.b.e[i7], aVar2.b.f[i7], i8, 0, null);
                    aVar2.d++;
                    this.l = 0;
                    this.m = 0;
                    return 0;
                }
                long j4 = this.i - ((long) this.j);
                long jC3 = gVar.c() + j4;
                com.fyber.inneractive.sdk.player.c.k.k kVar = this.k;
                if (kVar != null) {
                    gVar.b(kVar.a, this.j, (int) j4);
                    if (this.h == com.fyber.inneractive.sdk.player.c.d.d.a.a) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar2 = this.k;
                        kVar2.c(8);
                        if (kVar2.j() != b) {
                            kVar2.d(4);
                            while (true) {
                                if (kVar2.b() <= 0) {
                                    z3 = false;
                                    break;
                                }
                                if (kVar2.j() == b) {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                        this.q = z3;
                    } else if (!this.f.isEmpty()) {
                        this.f.peek().a(new com.fyber.inneractive.sdk.player.c.d.d.a.b(this.h, this.k));
                    }
                } else {
                    if (j4 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        gVar.b((int) j4);
                    } else {
                        lVar.a = gVar.c() + j4;
                        z = true;
                    }
                    b(jC3);
                    if (z || this.g == 2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        return 1;
                    }
                }
                z = false;
                b(jC3);
                if (z) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return 1;
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final long b() {
        return this.p;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.m
    public final long a(long j) {
        long j2 = Long.MAX_VALUE;
        for (a aVar : this.o) {
            l lVar = aVar.b;
            int iA = lVar.a(j);
            if (iA == -1) {
                iA = lVar.b(j);
            }
            long j3 = lVar.b[iA];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    private void c() {
        this.g = 0;
        this.j = 0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0225  */
    private void b(long j) throws com.fyber.inneractive.sdk.player.c.l {
        i iVarA;
        g gVar = this;
        while (!gVar.f.isEmpty() && gVar.f.peek().aQ == j) {
            com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aPop = gVar.f.pop();
            if (c0102aPop.aP != com.fyber.inneractive.sdk.player.c.d.d.a.B) {
                if (!gVar.f.isEmpty()) {
                    gVar.f.peek().a(c0102aPop);
                }
            } else {
                long j2 = C.TIME_UNSET;
                ArrayList arrayList = new ArrayList();
                com.fyber.inneractive.sdk.player.c.f.a aVarA = null;
                com.fyber.inneractive.sdk.player.c.d.j jVar = new com.fyber.inneractive.sdk.player.c.d.j();
                com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD = c0102aPop.d(com.fyber.inneractive.sdk.player.c.d.d.a.aA);
                if (bVarD != null && (aVarA = b.a(bVarD, gVar.q)) != null) {
                    jVar.a(aVarA);
                }
                int i = 0;
                while (i < c0102aPop.aS.size()) {
                    com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a = c0102aPop.aS.get(i);
                    if (c0102a.aP != com.fyber.inneractive.sdk.player.c.d.d.a.D || (iVarA = b.a(c0102a, c0102aPop.d(com.fyber.inneractive.sdk.player.c.d.d.a.C), C.TIME_UNSET, (com.fyber.inneractive.sdk.player.c.c.a) null, gVar.q)) == null) {
                        c0102aPop = c0102aPop;
                        jVar = jVar;
                        i = i;
                        j2 = j2;
                    } else {
                        l lVarA = b.a(iVarA, c0102a.e(com.fyber.inneractive.sdk.player.c.d.d.a.E).e(com.fyber.inneractive.sdk.player.c.d.d.a.F).e(com.fyber.inneractive.sdk.player.c.d.d.a.G), jVar);
                        if (lVarA.a != 0) {
                            a aVar = new a(iVarA, lVarA, gVar.n.a(i));
                            int i2 = lVarA.d + 30;
                            com.fyber.inneractive.sdk.player.c.h hVar = iVarA.f;
                            com.fyber.inneractive.sdk.player.c.h hVar2 = new com.fyber.inneractive.sdk.player.c.h(hVar.a, hVar.e, hVar.f, hVar.c, hVar.b, i2, hVar.j, hVar.k, hVar.l, hVar.m, hVar.n, hVar.p, hVar.o, hVar.q, hVar.r, hVar.s, hVar.t, hVar.u, hVar.v, hVar.x, hVar.y, hVar.z, hVar.w, hVar.h, hVar.i, hVar.d);
                            if (iVarA.b == 1) {
                                com.fyber.inneractive.sdk.player.c.h hVar3 = jVar.a() ? new com.fyber.inneractive.sdk.player.c.h(hVar2.a, hVar2.e, hVar2.f, hVar2.c, hVar2.b, hVar2.g, hVar2.j, hVar2.k, hVar2.l, hVar2.m, hVar2.n, hVar2.p, hVar2.o, hVar2.q, hVar2.r, hVar2.s, hVar2.t, jVar.b, jVar.c, hVar2.x, hVar2.y, hVar2.z, hVar2.w, hVar2.h, hVar2.i, hVar2.d) : hVar2;
                                if (aVarA != null) {
                                    com.fyber.inneractive.sdk.player.c.h hVar4 = hVar3;
                                    hVar2 = new com.fyber.inneractive.sdk.player.c.h(hVar3.a, hVar3.e, hVar3.f, hVar3.c, hVar4.b, hVar4.g, hVar4.j, hVar4.k, hVar4.l, hVar4.m, hVar4.n, hVar4.p, hVar4.o, hVar4.q, hVar4.r, hVar4.s, hVar4.t, hVar4.u, hVar4.v, hVar4.x, hVar4.y, hVar4.z, hVar4.w, hVar4.h, hVar4.i, aVarA);
                                } else {
                                    hVar2 = hVar3;
                                }
                            }
                            aVar.c.a(hVar2);
                            long jMax = Math.max(j2, iVarA.e);
                            arrayList.add(aVar);
                            j2 = jMax;
                        } else {
                            c0102aPop = c0102aPop;
                            jVar = jVar;
                            i = i;
                            j2 = j2;
                        }
                    }
                    i++;
                    gVar = this;
                    jVar = jVar;
                    c0102aPop = c0102aPop;
                }
                gVar.p = j2;
                gVar.o = (a[]) arrayList.toArray(new a[arrayList.size()]);
                gVar.n.b();
                gVar.n.a(gVar);
                gVar.f.clear();
                gVar.g = 2;
            }
        }
        if (gVar.g != 2) {
            c();
        }
    }

    private static final class a {
        public final i a;
        public final l b;
        public final n c;
        public int d;

        public a(i iVar, l lVar, n nVar) {
            this.a = iVar;
            this.b = lVar;
            this.c = nVar;
        }
    }
}
