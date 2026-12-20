package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pt implements ob, on {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$pt$M8ZTU7h6AWB-M1rGXnuCO51lVN0
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return pt.d();
        }
    };
    private final int b;
    private final yk c;
    private final yk d;
    private final yk e;
    private final yk f;
    private final ArrayDeque<pm.a> g;
    private int h;
    private int i;
    private long j;
    private int k;
    private yk l;
    private int m;
    private int n;
    private int o;
    private int p;
    private od q;
    private a[] r;
    private long[][] s;
    private int t;
    private long u;
    private boolean v;

    @Override // com.yandex.mobile.ads.impl.on
    public final boolean a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] d() {
        return new ob[]{new pt()};
    }

    public pt() {
        this(0);
    }

    public pt(int i) {
        this.b = i;
        this.f = new yk(16);
        this.g = new ArrayDeque<>();
        this.c = new yk(yi.a);
        this.d = new yk(4);
        this.e = new yk();
        this.m = -1;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return pv.b(ocVar);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.q = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        this.g.clear();
        this.k = 0;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        if (j == 0) {
            c();
            return;
        }
        a[] aVarArr = this.r;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                pz pzVar = aVar.b;
                int iA = pzVar.a(j2);
                if (iA == -1) {
                    iA = pzVar.b(j2);
                }
                aVar.d = iA;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x022d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0264  */
    /* JADX WARN: Code duplicated, block: B:120:0x0279  */
    /* JADX WARN: Code duplicated, block: B:122:0x027d  */
    /* JADX WARN: Code duplicated, block: B:129:0x029d  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:150:0x02df  */
    /* JADX WARN: Code duplicated, block: B:156:0x030e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0312  */
    /* JADX WARN: Code duplicated, block: B:160:0x032a  */
    /* JADX WARN: Code duplicated, block: B:161:0x032e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0334  */
    /* JADX WARN: Code duplicated, block: B:199:0x038d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0390  */
    /* JADX WARN: Code duplicated, block: B:203:0x0394  */
    /* JADX WARN: Code duplicated, block: B:204:0x0396  */
    /* JADX WARN: Code duplicated, block: B:207:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:208:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:210:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:220:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0006 A[SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long jD;
        int i;
        boolean z4;
        int i2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        long j2;
        int i3;
        long j3;
        while (true) {
            int i4 = this.h;
            if (i4 == 0) {
                if (this.k == 0) {
                    if (ocVar.a(this.f.a, 0, 8, true)) {
                        this.k = 8;
                        this.f.c(0);
                        this.j = this.f.m();
                        this.i = this.f.o();
                        j = this.j;
                        if (j == 1) {
                            ocVar.b(this.f.a, 8, 8);
                            this.k += 8;
                            this.j = this.f.w();
                        } else if (j == 0) {
                            jD = ocVar.d();
                            if (jD == -1) {
                                jD = this.g.peek().b;
                            }
                            if (jD != -1) {
                                this.j = (jD - ocVar.c()) + ((long) this.k);
                            }
                        }
                        if (this.j >= this.k) {
                            throw new lk("Atom size less than header length (unsupported).");
                        }
                        i = this.i;
                        if (i != 1836019574) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            long jC = ocVar.c();
                            j2 = this.j;
                            i3 = this.k;
                            j3 = (jC + j2) - ((long) i3);
                            if (j2 != i3) {
                                this.e.a(8);
                                ocVar.d(this.e.a, 0, 8);
                                this.e.d(4);
                                if (this.e.o() == 1751411826) {
                                    ocVar.a();
                                } else {
                                    ocVar.b(4);
                                }
                            }
                            this.g.push(new pm.a(this.i, j3));
                            if (this.j == this.k) {
                                b(j3);
                            } else {
                                c();
                            }
                        } else {
                            i2 = this.i;
                            if (i2 != 1835296868) {
                                z5 = true;
                            } else {
                                z5 = true;
                            }
                            if (z5) {
                                if (this.k == 8) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                xu.b(z6);
                                if (this.j <= 2147483647L) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                xu.b(z7);
                                this.l = new yk((int) this.j);
                                System.arraycopy(this.f.a, 0, this.l.a, 0, 8);
                                this.h = 1;
                            } else {
                                this.l = null;
                                this.h = 1;
                            }
                        }
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                } else {
                    j = this.j;
                    if (j == 1) {
                        ocVar.b(this.f.a, 8, 8);
                        this.k += 8;
                        this.j = this.f.w();
                    } else if (j == 0) {
                        jD = ocVar.d();
                        if (jD == -1 && !this.g.isEmpty()) {
                            jD = this.g.peek().b;
                        }
                        if (jD != -1) {
                            this.j = (jD - ocVar.c()) + ((long) this.k);
                        }
                    }
                    if (this.j >= this.k) {
                        throw new lk("Atom size less than header length (unsupported).");
                    }
                    i = this.i;
                    if (i != 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        long jC2 = ocVar.c();
                        j2 = this.j;
                        i3 = this.k;
                        j3 = (jC2 + j2) - ((long) i3);
                        if (j2 != i3 && this.i == 1835365473) {
                            this.e.a(8);
                            ocVar.d(this.e.a, 0, 8);
                            this.e.d(4);
                            if (this.e.o() == 1751411826) {
                                ocVar.a();
                            } else {
                                ocVar.b(4);
                            }
                        }
                        this.g.push(new pm.a(this.i, j3));
                        if (this.j == this.k) {
                            b(j3);
                        } else {
                            c();
                        }
                    } else {
                        i2 = this.i;
                        if (i2 != 1835296868 || i2 == 1836476516 || i2 == 1751411826 || i2 == 1937011556 || i2 == 1937011827 || i2 == 1937011571 || i2 == 1668576371 || i2 == 1701606260 || i2 == 1937011555 || i2 == 1937011578 || i2 == 1937013298 || i2 == 1937007471 || i2 == 1668232756 || i2 == 1953196132 || i2 == 1718909296 || i2 == 1969517665 || i2 == 1801812339 || i2 == 1768715124) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            if (this.k == 8) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            xu.b(z6);
                            if (this.j <= 2147483647L) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            xu.b(z7);
                            this.l = new yk((int) this.j);
                            System.arraycopy(this.f.a, 0, this.l.a, 0, 8);
                            this.h = 1;
                        } else {
                            this.l = null;
                            this.h = 1;
                        }
                    }
                    z8 = true;
                }
                if (!z8) {
                    return -1;
                }
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException();
                    }
                    long jC3 = ocVar.c();
                    if (this.m == -1) {
                        long j4 = Long.MAX_VALUE;
                        long j5 = Long.MAX_VALUE;
                        long j6 = Long.MAX_VALUE;
                        boolean z9 = true;
                        int i5 = 0;
                        boolean z10 = true;
                        int i6 = -1;
                        int i7 = -1;
                        while (true) {
                            a[] aVarArr = this.r;
                            if (i5 >= aVarArr.length) {
                                break;
                            }
                            a aVar = aVarArr[i5];
                            int i8 = aVar.d;
                            if (i8 != aVar.b.b) {
                                long j7 = aVar.b.c[i8];
                                long j8 = this.s[i5][i8];
                                long j9 = j7 - jC3;
                                boolean z11 = j9 < 0 || j9 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                                if ((!z11 && z9) || (z11 == z9 && j9 < j6)) {
                                    i7 = i5;
                                    z9 = z11;
                                    j6 = j9;
                                    j5 = j8;
                                }
                                if (j8 < j4) {
                                    i6 = i5;
                                    z10 = z11;
                                    j4 = j8;
                                }
                            }
                            i5++;
                        }
                        int i9 = (j4 == Long.MAX_VALUE || !z10 || j5 < j4 + 10485760) ? i7 : i6;
                        this.m = i9;
                        if (i9 == -1) {
                            return -1;
                        }
                    }
                    a aVar2 = this.r[this.m];
                    op opVar = aVar2.c;
                    int i10 = aVar2.d;
                    long j10 = aVar2.b.c[i10];
                    int i11 = aVar2.b.d[i10];
                    long j11 = (j10 - jC3) + ((long) this.n);
                    if (j11 < 0 || j11 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        omVar.a = j10;
                        return 1;
                    }
                    if (aVar2.a.g == 1) {
                        j11 += 8;
                        i11 -= 8;
                    }
                    ocVar.b((int) j11);
                    if (aVar2.a.j != 0) {
                        byte[] bArr = this.d.a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i12 = aVar2.a.j;
                        int i13 = 4 - aVar2.a.j;
                        while (this.o < i11) {
                            int i14 = this.p;
                            if (i14 == 0) {
                                ocVar.b(bArr, i13, i12);
                                this.n += i12;
                                this.d.c(0);
                                int iO = this.d.o();
                                if (iO < 0) {
                                    throw new lk("Invalid NAL length");
                                }
                                this.p = iO;
                                this.c.c(0);
                                opVar.a(this.c, 4);
                                this.o += 4;
                                i11 += i13;
                            } else {
                                int iA = opVar.a(ocVar, i14, false);
                                this.n += iA;
                                this.o += iA;
                                this.p -= iA;
                            }
                        }
                    } else {
                        if (MimeTypes.AUDIO_AC4.equals(aVar2.a.f.i)) {
                            if (this.o == 0) {
                                mb.a(i11, this.e);
                                opVar.a(this.e, 7);
                                this.o += 7;
                            }
                            i11 += 7;
                        }
                        while (true) {
                            int i15 = this.o;
                            if (i15 >= i11) {
                                break;
                            }
                            int iA2 = opVar.a(ocVar, i11 - i15, false);
                            this.n += iA2;
                            this.o += iA2;
                            this.p -= iA2;
                        }
                    }
                    opVar.a(aVar2.b.f[i10], aVar2.b.g[i10], i11, 0, null);
                    aVar2.d++;
                    this.m = -1;
                    this.n = 0;
                    this.o = 0;
                    this.p = 0;
                    return 0;
                }
                long j12 = this.j - ((long) this.k);
                long jC4 = ocVar.c() + j12;
                yk ykVar = this.l;
                if (ykVar != null) {
                    ocVar.b(ykVar.a, this.k, (int) j12);
                    if (this.i == 1718909296) {
                        yk ykVar2 = this.l;
                        ykVar2.c(8);
                        if (ykVar2.o() != 1903435808) {
                            ykVar2.d(4);
                            while (true) {
                                if (ykVar2.b() <= 0) {
                                    z3 = false;
                                    break;
                                }
                                if (ykVar2.o() == 1903435808) {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = true;
                            break;
                        }
                        this.v = z3;
                    } else if (!this.g.isEmpty()) {
                        this.g.peek().a(new pm.b(this.i, this.l));
                    }
                } else {
                    if (j12 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        ocVar.b((int) j12);
                    } else {
                        omVar.a = ocVar.c() + j12;
                        z = true;
                    }
                    b(jC4);
                    if (z || this.h == 2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        return 1;
                    }
                }
                z = false;
                b(jC4);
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

    @Override // com.yandex.mobile.ads.impl.on
    public final long b() {
        return this.u;
    }

    @Override // com.yandex.mobile.ads.impl.on
    public final on.a a(long j) {
        long j2;
        long jA;
        long j3;
        long j4;
        int iB;
        a[] aVarArr = this.r;
        if (aVarArr.length == 0) {
            return new on.a(oo.a);
        }
        int i = this.t;
        if (i != -1) {
            pz pzVar = aVarArr[i].b;
            int iA = a(pzVar, j);
            if (iA == -1) {
                return new on.a(oo.a);
            }
            long j5 = pzVar.f[iA];
            j2 = pzVar.c[iA];
            if (j5 >= j || iA >= pzVar.b - 1 || (iB = pzVar.b(j)) == -1 || iB == iA) {
                j4 = -1;
                j3 = -9223372036854775807L;
            } else {
                j3 = pzVar.f[iB];
                j4 = pzVar.c[iB];
            }
            jA = j4;
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            jA = -1;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr2 = this.r;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.t) {
                pz pzVar2 = aVarArr2[i2].b;
                long jA2 = a(pzVar2, j, j2);
                if (j3 != C.TIME_UNSET) {
                    jA = a(pzVar2, j3, jA);
                }
                j2 = jA2;
            }
            i2++;
        }
        oo ooVar = new oo(j, j2);
        if (j3 == C.TIME_UNSET) {
            return new on.a(ooVar);
        }
        return new on.a(ooVar, new oo(j3, jA));
    }

    private void c() {
        this.h = 0;
        this.k = 0;
    }

    private void b(long j) throws lk {
        while (!this.g.isEmpty() && this.g.peek().b == j) {
            pm.a aVarPop = this.g.pop();
            if (aVarPop.a == 1836019574) {
                a(aVarPop);
                this.g.clear();
                this.h = 2;
            } else if (!this.g.isEmpty()) {
                this.g.peek().a(aVarPop);
            }
        }
        if (this.h != 2) {
            c();
        }
    }

    private void a(pm.a aVar) throws lk {
        rx rxVarA;
        pz pzVar;
        long j;
        ArrayList arrayList = new ArrayList();
        oj ojVar = new oj();
        pm.b bVarC = aVar.c(Atom.TYPE_udta);
        if (bVarC != null) {
            rxVarA = pn.a(bVarC, this.v);
            if (rxVarA != null) {
                ojVar.a(rxVarA);
            }
        } else {
            rxVarA = null;
        }
        pm.a aVarD = aVar.d(Atom.TYPE_meta);
        rx rxVarA2 = aVarD != null ? pn.a(aVarD) : null;
        ArrayList<pz> arrayListA = a(aVar, ojVar, (this.b & 1) != 0);
        int size = arrayListA.size();
        long j2 = C.TIME_UNSET;
        long j3 = -9223372036854775807L;
        int i = 0;
        int size2 = -1;
        while (i < size) {
            pz pzVar2 = arrayListA.get(i);
            pw pwVar = pzVar2.a;
            if (pwVar.e != j2) {
                j = pwVar.e;
                pzVar = pzVar2;
            } else {
                pzVar = pzVar2;
                j = pzVar.h;
            }
            long jMax = Math.max(j3, j);
            ArrayList<pz> arrayList2 = arrayListA;
            a aVar2 = new a(pwVar, pzVar, this.q.a(i));
            int i2 = size;
            le leVarA = pwVar.f.a(pzVar.e + 30);
            if (pwVar.b == 2 && j > 0) {
                if (pzVar.b > 1) {
                    leVarA = leVarA.a(pzVar.b / (j / 1000000.0f));
                }
            }
            aVar2.c.a(ps.a(pwVar.b, leVarA, rxVarA, rxVarA2, ojVar));
            if (pwVar.b == 2 && size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(aVar2);
            i++;
            arrayListA = arrayList2;
            size = i2;
            j3 = jMax;
            j2 = C.TIME_UNSET;
        }
        this.t = size2;
        this.u = j3;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.r = aVarArr;
        this.s = a(aVarArr);
        this.q.a();
        this.q.a(this);
    }

    private ArrayList<pz> a(pm.a aVar, oj ojVar, boolean z) throws lk {
        pw pwVarA;
        ArrayList<pz> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.d.size(); i++) {
            pm.a aVar2 = aVar.d.get(i);
            if (aVar2.a == 1953653099 && (pwVarA = pn.a(aVar2, aVar.c(Atom.TYPE_mvhd), C.TIME_UNSET, (nk) null, z, this.v)) != null) {
                pz pzVarA = pn.a(pwVarA, aVar2.d(Atom.TYPE_mdia).d(Atom.TYPE_minf).d(Atom.TYPE_stbl), ojVar);
                if (pzVarA.b != 0) {
                    arrayList.add(pzVarA);
                }
            }
        }
        return arrayList;
    }

    private static long[][] a(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].b.b];
            jArr2[i] = aVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += (long) aVarArr[i3].b.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = aVarArr[i3].b.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private static long a(pz pzVar, long j, long j2) {
        int iA = a(pzVar, j);
        return iA == -1 ? j2 : Math.min(pzVar.c[iA], j2);
    }

    private static int a(pz pzVar, long j) {
        int iA = pzVar.a(j);
        return iA == -1 ? pzVar.b(j) : iA;
    }

    private static final class a {
        public final pw a;
        public final pz b;
        public final op c;
        public int d;

        public a(pw pwVar, pz pzVar, op opVar) {
            this.a = pwVar;
            this.b = pzVar;
            this.c = opVar;
        }
    }
}
