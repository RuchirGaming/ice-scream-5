package com.fyber.inneractive.sdk.player.c.d.c;

import android.util.Log;
import com.fyber.inneractive.sdk.player.c.d.f;
import com.fyber.inneractive.sdk.player.c.d.g;
import com.fyber.inneractive.sdk.player.c.d.h;
import com.fyber.inneractive.sdk.player.c.d.i;
import com.fyber.inneractive.sdk.player.c.d.j;
import com.fyber.inneractive.sdk.player.c.d.l;
import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.k;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class b implements f {
    public static final i a = new i() { // from class: com.fyber.inneractive.sdk.player.c.d.c.b.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final f[] a() {
            return new f[]{new b()};
        }
    };
    private static final int b = t.e("Xing");
    private static final int c = t.e("Info");
    private static final int d = t.e("VBRI");
    private final int e;
    private final long f;
    private final k g;
    private final com.fyber.inneractive.sdk.player.c.d.k h;
    private final j i;
    private h j;
    private n k;
    private int l;
    private com.fyber.inneractive.sdk.player.c.f.a m;
    private a n;
    private long o;
    private long p;
    private int q;

    interface a extends m {
        long b(long j);
    }

    private static boolean a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    public b() {
        this(0);
    }

    public b(int i) {
        this(i, (byte) 0);
    }

    private b(int i, byte b2) {
        this.e = i;
        this.f = C.TIME_UNSET;
        this.g = new k(10);
        this.h = new com.fyber.inneractive.sdk.player.c.d.k();
        this.i = new j();
        this.o = C.TIME_UNSET;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(g gVar) throws InterruptedException, IOException {
        return a(gVar, true);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(h hVar) {
        this.j = hVar;
        this.k = hVar.a(0);
        this.j.b();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        this.l = 0;
        this.o = C.TIME_UNSET;
        this.p = 0L;
        this.q = 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x0238  */
    /* JADX WARN: Code duplicated, block: B:105:0x023b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(g gVar, l lVar) throws Throwable {
        g gVar2;
        int iJ;
        int iJ2;
        int i;
        a dVar;
        a aVarB;
        int iN;
        com.fyber.inneractive.sdk.player.c.f.a aVar;
        int iD;
        b bVar = this;
        if (bVar.l == 0) {
            try {
                bVar.a(gVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (bVar.n == null) {
            k kVar = new k(bVar.h.c);
            gVar.c(kVar.a, 0, bVar.h.c);
            int i2 = 21;
            if ((bVar.h.a & 1) != 0) {
                if (bVar.h.e != 1) {
                    i2 = 36;
                }
            } else if (bVar.h.e == 1) {
                i2 = 13;
            }
            if (kVar.c >= i2 + 4) {
                kVar.c(i2);
                iJ = kVar.j();
                if (iJ != b && iJ != c) {
                    if (kVar.c >= 40) {
                        kVar.c(36);
                        iJ2 = kVar.j();
                        i = d;
                        if (iJ2 == i) {
                            iJ = i;
                        } else {
                            iJ = 0;
                        }
                    } else {
                        iJ = 0;
                    }
                }
            } else if (kVar.c >= 40) {
                kVar.c(36);
                iJ2 = kVar.j();
                i = d;
                if (iJ2 == i) {
                    iJ = i;
                } else {
                    iJ = 0;
                }
            } else {
                iJ = 0;
            }
            int i3 = 2;
            if (iJ == b || iJ == c) {
                gVar2 = gVar;
                com.fyber.inneractive.sdk.player.c.d.k kVar2 = bVar.h;
                long jC = gVar.c();
                long jD = gVar.d();
                int i4 = kVar2.g;
                int i5 = kVar2.d;
                long j = jC + ((long) kVar2.c);
                int iJ3 = kVar.j();
                if ((iJ3 & 1) != 1 || (iN = kVar.n()) == 0) {
                    dVar = null;
                } else {
                    long jA = t.a(iN, ((long) i4) * 1000000, i5);
                    if ((iJ3 & 6) != 6) {
                        dVar = new d(j, jA, jD);
                    } else {
                        long jN = kVar.n();
                        kVar.d(1);
                        long[] jArr = new long[99];
                        for (int i6 = 0; i6 < 99; i6++) {
                            jArr[i6] = kVar.d();
                        }
                        dVar = new d(j, jA, jD, jArr, jN, kVar2.c);
                    }
                }
                if (dVar != null && !bVar.i.a()) {
                    gVar.a();
                    gVar2.c(i2 + 141);
                    gVar2.c(bVar.g.a, 0, 3);
                    bVar.g.c(0);
                    j jVar = bVar.i;
                    int iG = bVar.g.g();
                    int i7 = iG >> 12;
                    int i8 = iG & 4095;
                    if (i7 > 0 || i8 > 0) {
                        jVar.b = i7;
                        jVar.c = i8;
                    }
                }
                gVar2.b(bVar.h.c);
                if (dVar != null && !dVar.d_() && iJ == c) {
                    aVarB = b(gVar);
                }
                bVar.n = aVarB;
                if (aVarB != null || (!aVarB.d_() && (bVar.e & 1) != 0)) {
                    bVar.n = b(gVar);
                }
                bVar.j.a(bVar.n);
                n nVar = bVar.k;
                String str = bVar.h.b;
                int i9 = bVar.h.e;
                int i10 = bVar.h.d;
                int i11 = bVar.i.b;
                int i12 = bVar.i.c;
                if ((bVar.e & 2) != 0) {
                    aVar = null;
                } else {
                    aVar = bVar.m;
                }
                nVar.a(com.fyber.inneractive.sdk.player.c.h.a(null, str, -1, 4096, i9, i10, -1, i11, i12, null, null, 0, null, aVar));
            } else if (iJ == d) {
                com.fyber.inneractive.sdk.player.c.d.k kVar3 = bVar.h;
                long jC2 = gVar.c();
                long jD2 = gVar.d();
                kVar.d(10);
                int iJ4 = kVar.j();
                if (iJ4 <= 0) {
                    dVar = null;
                    break;
                }
                int i13 = kVar3.d;
                long jA2 = t.a(iJ4, ((long) (i13 >= 32000 ? 1152 : 576)) * 1000000, i13);
                int iE = kVar.e();
                int iE2 = kVar.e();
                int iE3 = kVar.e();
                kVar.d(2);
                long j2 = jC2 + ((long) kVar3.c);
                int i14 = iE + 1;
                long[] jArr2 = new long[i14];
                long[] jArr3 = new long[i14];
                jArr2[0] = 0;
                jArr3[0] = j2;
                int i15 = 1;
                while (true) {
                    if (i15 < i14) {
                        if (iE3 == 1) {
                            iD = kVar.d();
                        } else if (iE3 == i3) {
                            iD = kVar.e();
                        } else if (iE3 == 3) {
                            iD = kVar.g();
                        } else {
                            if (iE3 != 4) {
                                bVar = this;
                                dVar = null;
                                break;
                            }
                            iD = kVar.n();
                        }
                        int i16 = iE2;
                        int i17 = iE3;
                        j2 += (long) (iD * iE2);
                        jArr2[i15] = (((long) i15) * jA2) / ((long) iE);
                        jArr3[i15] = jD2 == -1 ? j2 : Math.min(jD2, j2);
                        i15++;
                        iE2 = i16;
                        iE3 = i17;
                        i3 = 2;
                    } else {
                        dVar = new c(jArr2, jArr3, jA2);
                        bVar = this;
                        break;
                    }
                }
                gVar2 = gVar;
                gVar2.b(bVar.h.c);
            } else {
                gVar2 = gVar;
                gVar.a();
                dVar = null;
            }
            aVarB = dVar;
            bVar.n = aVarB;
            if (aVarB != null) {
                bVar.n = b(gVar);
            } else {
                bVar.n = b(gVar);
            }
            bVar.j.a(bVar.n);
            n nVar2 = bVar.k;
            String str2 = bVar.h.b;
            int i18 = bVar.h.e;
            int i19 = bVar.h.d;
            int i110 = bVar.i.b;
            int i111 = bVar.i.c;
            if ((bVar.e & 2) != 0) {
                aVar = null;
            } else {
                aVar = bVar.m;
            }
            nVar2.a(com.fyber.inneractive.sdk.player.c.h.a(null, str2, -1, 4096, i18, i19, -1, i110, i111, null, null, 0, null, aVar));
        } else {
            gVar2 = gVar;
        }
        if (bVar.q == 0) {
            gVar.a();
            if (!gVar2.b(bVar.g.a, 0, 4, true)) {
                return -1;
            }
            bVar.g.c(0);
            int iJ5 = bVar.g.j();
            if (!a(iJ5, bVar.l) || com.fyber.inneractive.sdk.player.c.d.k.a(iJ5) == -1) {
                gVar2.b(1);
                bVar.l = 0;
                return 0;
            }
            com.fyber.inneractive.sdk.player.c.d.k.a(iJ5, bVar.h);
            if (bVar.o == C.TIME_UNSET) {
                bVar.o = bVar.n.b(gVar.c());
                if (bVar.f != C.TIME_UNSET) {
                    bVar.o += bVar.f - bVar.n.b(0L);
                }
            }
            bVar.q = bVar.h.c;
        }
        int iA = bVar.k.a(gVar2, bVar.q, true);
        if (iA == -1) {
            return -1;
        }
        int i20 = bVar.q - iA;
        bVar.q = i20;
        if (i20 > 0) {
            return 0;
        }
        bVar.k.a(bVar.o + ((bVar.p * 1000000) / ((long) bVar.h.d)), 1, bVar.h.c, 0, null);
        bVar.p += (long) bVar.h.g;
        bVar.q = 0;
        return 0;
    }

    private boolean a(g gVar, boolean z) throws Throwable {
        int iB;
        int iA;
        boolean z2;
        com.fyber.inneractive.sdk.player.c.f.a aVar;
        int i = z ? 16384 : 131072;
        gVar.a();
        int i2 = 0;
        if (gVar.c() == 0) {
            while (true) {
                gVar.c(this.g.a, 0, 10);
                this.g.c(0);
                if (this.g.g() != com.fyber.inneractive.sdk.player.c.f.a.g.a) {
                    break;
                }
                this.g.d(3);
                int iM = this.g.m();
                int i3 = iM + 10;
                if (this.m == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(this.g.a, 0, bArr, 0, 10);
                    gVar.c(bArr, 10, iM);
                    com.fyber.inneractive.sdk.player.c.f.a.g gVar2 = new com.fyber.inneractive.sdk.player.c.f.a.g((this.e & 2) != 0 ? j.a : null);
                    ArrayList arrayList = new ArrayList();
                    k kVar = new k(bArr, i3);
                    com.fyber.inneractive.sdk.player.c.f.a.g.b bVarA = com.fyber.inneractive.sdk.player.c.f.a.g.a(kVar);
                    if (bVarA == null) {
                        aVar = null;
                    } else {
                        int i4 = kVar.b;
                        int i5 = bVarA.a == 2 ? 6 : 10;
                        int iA2 = bVarA.c;
                        if (bVarA.b) {
                            iA2 = com.fyber.inneractive.sdk.player.c.f.a.g.a(kVar, bVarA.c);
                        }
                        kVar.b(i4 + iA2);
                        if (com.fyber.inneractive.sdk.player.c.f.a.g.a(kVar, bVarA.a, i5, false)) {
                            z2 = false;
                        } else if (bVarA.a == 4 && com.fyber.inneractive.sdk.player.c.f.a.g.a(kVar, 4, i5, true)) {
                            z2 = true;
                        } else {
                            Log.w("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarA.a);
                            aVar = null;
                        }
                        while (kVar.b() >= i5) {
                            com.fyber.inneractive.sdk.player.c.f.a.h hVarA = com.fyber.inneractive.sdk.player.c.f.a.g.a(bVarA.a, kVar, z2, i5, gVar2.b);
                            if (hVarA != null) {
                                arrayList.add(hVarA);
                            }
                        }
                        aVar = new com.fyber.inneractive.sdk.player.c.f.a(arrayList);
                    }
                    this.m = aVar;
                    if (aVar != null) {
                        this.i.a(aVar);
                    }
                } else {
                    gVar.c(iM);
                }
                i2 += i3;
            }
            gVar.a();
            gVar.c(i2);
            iB = (int) gVar.b();
            if (!z) {
                gVar.b(iB);
            }
            i2 = 0;
        } else {
            iB = 0;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (!gVar.b(this.g.a, 0, 4, i2 > 0)) {
                break;
            }
            this.g.c(0);
            int iJ = this.g.j();
            if ((i6 == 0 || a(iJ, i6)) && (iA = com.fyber.inneractive.sdk.player.c.d.k.a(iJ)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    com.fyber.inneractive.sdk.player.c.d.k.a(iJ, this.h);
                    i6 = iJ;
                }
                gVar.c(iA - 4);
            } else {
                int i8 = i7 + 1;
                if (i7 == i) {
                    if (z) {
                        return false;
                    }
                    throw new com.fyber.inneractive.sdk.player.c.l("Searched too many bytes.");
                }
                if (z) {
                    gVar.a();
                    gVar.c(iB + i8);
                } else {
                    gVar.b(1);
                }
                i7 = i8;
                i2 = 0;
                i6 = 0;
            }
        }
        if (z) {
            gVar.b(iB + i7);
        } else {
            gVar.a();
        }
        this.l = i6;
        return true;
    }

    private a b(g gVar) throws InterruptedException, IOException {
        gVar.c(this.g.a, 0, 4);
        this.g.c(0);
        com.fyber.inneractive.sdk.player.c.d.k.a(this.g.j(), this.h);
        return new com.fyber.inneractive.sdk.player.c.d.c.a(gVar.c(), this.h.f, gVar.d());
    }
}
