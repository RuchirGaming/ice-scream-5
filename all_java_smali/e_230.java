package com.fyber.inneractive.sdk.player.c.d.d;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.d.n;
import com.fyber.inneractive.sdk.player.c.k.r;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e implements com.fyber.inneractive.sdk.player.c.d.f {
    public static final com.fyber.inneractive.sdk.player.c.d.i a = new com.fyber.inneractive.sdk.player.c.d.i() { // from class: com.fyber.inneractive.sdk.player.c.d.d.e.1
        @Override // com.fyber.inneractive.sdk.player.c.d.i
        public final com.fyber.inneractive.sdk.player.c.d.f[] a() {
            return new com.fyber.inneractive.sdk.player.c.d.f[]{new e()};
        }
    };
    private static final int b = t.e("seig");
    private static final byte[] c = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private int A;
    private int B;
    private boolean C;
    private com.fyber.inneractive.sdk.player.c.d.h D;
    private n E;
    private n[] F;
    private boolean G;
    private final int d;
    private final i e;
    private final SparseArray<b> f;
    private final com.fyber.inneractive.sdk.player.c.k.k g;
    private final com.fyber.inneractive.sdk.player.c.k.k h;
    private final com.fyber.inneractive.sdk.player.c.k.k i;
    private final com.fyber.inneractive.sdk.player.c.k.k j;
    private final r k;
    private final com.fyber.inneractive.sdk.player.c.k.k l;
    private final byte[] m;
    private final Stack<com.fyber.inneractive.sdk.player.c.d.d.a.C0102a> n;
    private final LinkedList<a> o;
    private int p;
    private int q;
    private long r;
    private int s;
    private com.fyber.inneractive.sdk.player.c.k.k t;
    private long u;
    private int v;
    private long w;
    private long x;
    private b y;
    private int z;

    public e() {
        this(0);
    }

    public e(int i) {
        this(i, (byte) 0);
    }

    private e(int i, byte b2) {
        this(i, (char) 0);
    }

    private e(int i, char c2) {
        this.d = i | 0;
        this.k = null;
        this.e = null;
        this.l = new com.fyber.inneractive.sdk.player.c.k.k(16);
        this.g = new com.fyber.inneractive.sdk.player.c.k.k(com.fyber.inneractive.sdk.player.c.k.i.a);
        this.h = new com.fyber.inneractive.sdk.player.c.k.k(5);
        this.i = new com.fyber.inneractive.sdk.player.c.k.k();
        this.j = new com.fyber.inneractive.sdk.player.c.k.k(1);
        this.m = new byte[16];
        this.n = new Stack<>();
        this.o = new LinkedList<>();
        this.f = new SparseArray<>();
        this.w = C.TIME_UNSET;
        this.x = C.TIME_UNSET;
        a();
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final boolean a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
        return h.a(gVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar) {
        this.D = hVar;
        if (this.e != null) {
            b bVar = new b(hVar.a(0));
            bVar.a(this.e, new c(0, 0, 0, 0));
            this.f.put(0, bVar);
            b();
            this.D.b();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final void a(long j, long j2) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            this.f.valueAt(i).a();
        }
        this.o.clear();
        this.v = 0;
        this.n.clear();
        a();
    }

    /* JADX WARN: Code duplicated, block: B:151:0x046e  */
    /* JADX WARN: Code duplicated, block: B:154:0x048b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0499  */
    /* JADX WARN: Code duplicated, block: B:158:0x04a2 A[LOOP:1: B:157:0x04a0->B:158:0x04a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:163:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:166:0x04db  */
    /* JADX WARN: Code duplicated, block: B:186:0x0504  */
    /* JADX WARN: Code duplicated, block: B:188:0x0507  */
    /* JADX WARN: Code duplicated, block: B:190:0x0526  */
    /* JADX WARN: Code duplicated, block: B:191:0x052a  */
    /* JADX WARN: Code duplicated, block: B:192:0x052e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0583  */
    /* JADX WARN: Code duplicated, block: B:237:0x0589  */
    /* JADX WARN: Code duplicated, block: B:239:0x058d  */
    /* JADX WARN: Code duplicated, block: B:241:0x0593  */
    /* JADX WARN: Code duplicated, block: B:246:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:248:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:270:0x05d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x05ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x05cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x01eb A[EDGE_INSN: B:298:0x01eb->B:72:0x01eb BREAK  A[LOOP:7: B:69:0x01d9->B:71:0x01df], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0137  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0180  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d9 A[LOOP:7: B:69:0x01d9->B:71:0x01df, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:71:0x01df A[LOOP:7: B:69:0x01d9->B:71:0x01df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0207  */
    /* JADX WARN: Code duplicated, block: B:80:0x020b  */
    /* JADX WARN: Code duplicated, block: B:81:0x020e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0216  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x022e A[LOOP:6: B:88:0x0226->B:90:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x026a  */
    /* JADX WARN: Code duplicated, block: B:94:0x027a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.fyber.inneractive.sdk.player.c.d.f
    public final int a(com.fyber.inneractive.sdk.player.c.d.g gVar, com.fyber.inneractive.sdk.player.c.d.l lVar) throws InterruptedException, IOException {
        k kVar;
        i iVar;
        n nVar;
        int i;
        int i2;
        int i3;
        long jB;
        int i4;
        int i5;
        byte[] bArr;
        r rVar;
        int i6;
        boolean z;
        j jVar;
        byte[] bArr2;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int iA;
        int i10;
        long jP;
        long jP2;
        long jC;
        int i11;
        boolean z3;
        int i12;
        boolean z4;
        long j;
        long jC2;
        boolean z5;
        int size;
        int i13;
        com.fyber.inneractive.sdk.player.c.d.g gVar2 = gVar;
        while (true) {
            int i14 = this.p;
            int i15 = 1;
            int i16 = 0;
            if (i14 != 0) {
                int i17 = 4;
                if (i14 != 1) {
                    long j2 = Long.MAX_VALUE;
                    if (i14 != 2) {
                        if (i14 == 3) {
                            if (this.y == null) {
                                SparseArray<b> sparseArray = this.f;
                                int size2 = sparseArray.size();
                                b bVar = null;
                                for (int i18 = 0; i18 < size2; i18++) {
                                    b bVarValueAt = sparseArray.valueAt(i18);
                                    if (bVarValueAt.g != bVarValueAt.a.e) {
                                        long j3 = bVarValueAt.a.g[bVarValueAt.g];
                                        if (j3 < j2) {
                                            bVar = bVarValueAt;
                                            j2 = j3;
                                        }
                                    }
                                }
                                if (bVar == null) {
                                    int iC = (int) (this.u - gVar.c());
                                    if (iC < 0) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Offset to end of mdat was negative.");
                                    }
                                    gVar2.b(iC);
                                    a();
                                    i6 = 0;
                                    z = false;
                                } else {
                                    int iC2 = (int) (bVar.a.g[bVar.g] - gVar.c());
                                    if (iC2 < 0) {
                                        Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                        iC2 = 0;
                                    }
                                    gVar2.b(iC2);
                                    this.y = bVar;
                                }
                            }
                            this.z = this.y.a.i[this.y.e];
                            if (this.y.a.m) {
                                b bVar2 = this.y;
                                k kVar2 = bVar2.a;
                                com.fyber.inneractive.sdk.player.c.k.k kVar3 = kVar2.q;
                                int i19 = (kVar2.o != null ? kVar2.o : bVar2.c.h[kVar2.a.a]).b;
                                boolean z6 = kVar2.n[bVar2.e];
                                this.j.a[0] = (byte) ((z6 ? 128 : 0) | i19);
                                this.j.c(0);
                                n nVar2 = bVar2.b;
                                nVar2.a(this.j, 1);
                                nVar2.a(kVar3, i19);
                                if (z6) {
                                    int iE = kVar3.e();
                                    kVar3.d(-2);
                                    int i20 = (iE * 6) + 2;
                                    nVar2.a(kVar3, i20);
                                    i10 = i19 + 1 + i20;
                                } else {
                                    i10 = i19 + 1;
                                }
                                this.A = i10;
                                this.z += i10;
                            } else {
                                this.A = 0;
                            }
                            if (this.y.c.g == 1) {
                                this.z -= 8;
                                gVar2.b(8);
                            }
                            this.p = 4;
                            this.B = 0;
                            kVar = this.y.a;
                            iVar = this.y.c;
                            nVar = this.y.b;
                            i = this.y.e;
                            if (iVar.k != 0) {
                                while (true) {
                                    i2 = this.A;
                                    i3 = this.z;
                                    if (i2 < i3) {
                                        break;
                                        break;
                                    }
                                    this.A += nVar.a(gVar2, i3 - i2, false);
                                }
                            } else {
                                bArr2 = this.h.a;
                                bArr2[0] = 0;
                                bArr2[1] = 0;
                                bArr2[2] = 0;
                                i7 = iVar.k + 1;
                                i8 = 4 - iVar.k;
                                while (this.A < this.z) {
                                    i9 = this.B;
                                    if (i9 == 0) {
                                        gVar2.b(bArr2, i8, i7);
                                        this.h.c(i16);
                                        this.B = this.h.n() - i15;
                                        this.g.c(i16);
                                        nVar.a(this.g, i17);
                                        nVar.a(this.h, i15);
                                        if (this.F == null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        this.C = z2;
                                        this.A += 5;
                                        this.z += i8;
                                    } else {
                                        if (this.C) {
                                            this.i.a(i9);
                                            gVar2.b(this.i.a, i16, this.B);
                                            nVar.a(this.i, this.B);
                                            iA = this.B;
                                            int iA2 = com.fyber.inneractive.sdk.player.c.k.i.a(this.i.a, this.i.c);
                                            this.i.c(MimeTypes.VIDEO_H265.equals(iVar.f.f) ? 1 : 0);
                                            this.i.b(iA2);
                                            com.fyber.inneractive.sdk.player.c.h.a.a.a(kVar.b(i) * 1000, this.i, this.F);
                                        } else {
                                            iA = nVar.a(gVar2, i9, false);
                                        }
                                        this.A += iA;
                                        this.B -= iA;
                                        i15 = 1;
                                        i16 = 0;
                                        i17 = 4;
                                    }
                                }
                            }
                            jB = kVar.b(i) * 1000;
                            if (kVar.m) {
                                i4 = 1073741824;
                            } else {
                                i4 = 0;
                            }
                            int i21 = i4 | (kVar.l[i] ? 1 : 0);
                            i5 = kVar.a.a;
                            if (kVar.m) {
                                if (kVar.o != null) {
                                    jVar = kVar.o;
                                } else {
                                    jVar = iVar.h[i5];
                                }
                                bArr = jVar.c;
                            } else {
                                bArr = null;
                            }
                            rVar = this.k;
                            if (rVar != null) {
                                jB = rVar.b(jB);
                            }
                            nVar.a(jB, i21, this.z, 0, bArr);
                            while (!this.o.isEmpty()) {
                                a aVarRemoveFirst = this.o.removeFirst();
                                this.v -= aVarRemoveFirst.b;
                                this.E.a(jB + aVarRemoveFirst.a, 1, aVarRemoveFirst.b, this.v, null);
                            }
                            this.y.e++;
                            this.y.f++;
                            if (this.y.f == kVar.h[this.y.g]) {
                                this.y.g++;
                                i6 = 0;
                                this.y.f = 0;
                                this.y = null;
                            } else {
                                i6 = 0;
                            }
                            this.p = 3;
                            z = true;
                        } else {
                            kVar = this.y.a;
                            iVar = this.y.c;
                            nVar = this.y.b;
                            i = this.y.e;
                            if (iVar.k != 0) {
                                while (true) {
                                    i2 = this.A;
                                    i3 = this.z;
                                    if (i2 < i3) {
                                        break;
                                    }
                                    this.A += nVar.a(gVar2, i3 - i2, false);
                                }
                            } else {
                                bArr2 = this.h.a;
                                bArr2[0] = 0;
                                bArr2[1] = 0;
                                bArr2[2] = 0;
                                i7 = iVar.k + 1;
                                i8 = 4 - iVar.k;
                                while (this.A < this.z) {
                                    i9 = this.B;
                                    if (i9 == 0) {
                                        gVar2.b(bArr2, i8, i7);
                                        this.h.c(i16);
                                        this.B = this.h.n() - i15;
                                        this.g.c(i16);
                                        nVar.a(this.g, i17);
                                        nVar.a(this.h, i15);
                                        if (this.F == null && com.fyber.inneractive.sdk.player.c.k.i.a(iVar.f.f, bArr2[i17])) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.C = z2;
                                        this.A += 5;
                                        this.z += i8;
                                    } else {
                                        if (this.C) {
                                            this.i.a(i9);
                                            gVar2.b(this.i.a, i16, this.B);
                                            nVar.a(this.i, this.B);
                                            iA = this.B;
                                            int iA3 = com.fyber.inneractive.sdk.player.c.k.i.a(this.i.a, this.i.c);
                                            this.i.c(MimeTypes.VIDEO_H265.equals(iVar.f.f) ? 1 : 0);
                                            this.i.b(iA3);
                                            com.fyber.inneractive.sdk.player.c.h.a.a.a(kVar.b(i) * 1000, this.i, this.F);
                                        } else {
                                            iA = nVar.a(gVar2, i9, false);
                                        }
                                        this.A += iA;
                                        this.B -= iA;
                                        i15 = 1;
                                        i16 = 0;
                                        i17 = 4;
                                    }
                                }
                            }
                            jB = kVar.b(i) * 1000;
                            if (kVar.m) {
                                i4 = 1073741824;
                            } else {
                                i4 = 0;
                            }
                            int i22 = i4 | (kVar.l[i] ? 1 : 0);
                            i5 = kVar.a.a;
                            if (kVar.m) {
                                if (kVar.o != null) {
                                    jVar = kVar.o;
                                } else {
                                    jVar = iVar.h[i5];
                                }
                                bArr = jVar.c;
                            } else {
                                bArr = null;
                            }
                            rVar = this.k;
                            if (rVar != null) {
                                jB = rVar.b(jB);
                            }
                            nVar.a(jB, i22, this.z, 0, bArr);
                            while (!this.o.isEmpty()) {
                                a aVarRemoveFirst2 = this.o.removeFirst();
                                this.v -= aVarRemoveFirst2.b;
                                this.E.a(jB + aVarRemoveFirst2.a, 1, aVarRemoveFirst2.b, this.v, null);
                            }
                            this.y.e++;
                            this.y.f++;
                            if (this.y.f == kVar.h[this.y.g]) {
                                this.y.g++;
                                i6 = 0;
                                this.y.f = 0;
                                this.y = null;
                            } else {
                                i6 = 0;
                            }
                            this.p = 3;
                            z = true;
                        }
                        if (z) {
                            return i6;
                        }
                    } else {
                        int size3 = this.f.size();
                        b bVarValueAt2 = null;
                        for (int i23 = 0; i23 < size3; i23++) {
                            k kVar4 = this.f.valueAt(i23).a;
                            if (kVar4.r && kVar4.d < j2) {
                                j2 = kVar4.d;
                                bVarValueAt2 = this.f.valueAt(i23);
                            }
                        }
                        if (bVarValueAt2 == null) {
                            this.p = 3;
                        } else {
                            int iC3 = (int) (j2 - gVar.c());
                            if (iC3 < 0) {
                                throw new com.fyber.inneractive.sdk.player.c.l("Offset to encryption data was negative.");
                            }
                            gVar2.b(iC3);
                            k kVar5 = bVarValueAt2.a;
                            gVar2.b(kVar5.q.a, 0, kVar5.p);
                            kVar5.q.c(0);
                            kVar5.r = false;
                        }
                    }
                } else {
                    int i24 = ((int) this.r) - this.s;
                    com.fyber.inneractive.sdk.player.c.k.k kVar6 = this.t;
                    if (kVar6 != null) {
                        gVar2.b(kVar6.a, 8, i24);
                        com.fyber.inneractive.sdk.player.c.d.d.a.b bVar3 = new com.fyber.inneractive.sdk.player.c.d.d.a.b(this.q, this.t);
                        long jC3 = gVar.c();
                        if (!this.n.isEmpty()) {
                            this.n.peek().a(bVar3);
                        } else {
                            if (bVar3.aP == com.fyber.inneractive.sdk.player.c.d.d.a.A) {
                                com.fyber.inneractive.sdk.player.c.k.k kVar7 = bVar3.aQ;
                                kVar7.c(8);
                                int iA4 = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar7.j());
                                kVar7.d(4);
                                long jH = kVar7.h();
                                if (iA4 == 0) {
                                    jP = kVar7.h();
                                    jP2 = kVar7.h();
                                } else {
                                    jP = kVar7.p();
                                    jP2 = kVar7.p();
                                }
                                long j4 = jC3 + jP2;
                                long jA = t.a(jP, 1000000L, jH);
                                kVar7.d(2);
                                int iE2 = kVar7.e();
                                int[] iArr = new int[iE2];
                                long[] jArr = new long[iE2];
                                long[] jArr2 = new long[iE2];
                                long[] jArr3 = new long[iE2];
                                long jA2 = jA;
                                int i25 = 0;
                                while (i25 < iE2) {
                                    int iJ = kVar7.j();
                                    if ((iJ & Integer.MIN_VALUE) != 0) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Unhandled indirect reference");
                                    }
                                    long jH2 = kVar7.h();
                                    iArr[i25] = iJ & Integer.MAX_VALUE;
                                    jArr[i25] = j4;
                                    jArr3[i25] = jA2;
                                    long j5 = jP + jH2;
                                    int i26 = i25;
                                    int i27 = iE2;
                                    long[] jArr4 = jArr2;
                                    long[] jArr5 = jArr3;
                                    int[] iArr2 = iArr;
                                    jA2 = t.a(j5, 1000000L, jH);
                                    jArr4[i26] = jA2 - jArr5[i26];
                                    kVar7.d(4);
                                    j4 += (long) iArr2[i26];
                                    jArr = jArr;
                                    jArr2 = jArr4;
                                    jArr3 = jArr5;
                                    iArr = iArr2;
                                    i25 = i26 + 1;
                                    jP = j5;
                                    iE2 = i27;
                                }
                                Pair pairCreate = Pair.create(Long.valueOf(jA), new com.fyber.inneractive.sdk.player.c.d.a(iArr, jArr, jArr2, jArr3));
                                this.x = ((Long) pairCreate.first).longValue();
                                this.D.a((m) pairCreate.second);
                                this.G = true;
                            } else if (bVar3.aP == com.fyber.inneractive.sdk.player.c.d.d.a.aG) {
                                com.fyber.inneractive.sdk.player.c.k.k kVar8 = bVar3.aQ;
                                if (this.E != null) {
                                    kVar8.c(12);
                                    kVar8.q();
                                    kVar8.q();
                                    long jA3 = t.a(kVar8.h(), 1000000L, kVar8.h());
                                    kVar8.c(12);
                                    int iB = kVar8.b();
                                    this.E.a(kVar8, iB);
                                    long j6 = this.x;
                                    if (j6 != C.TIME_UNSET) {
                                        this.E.a(j6 + jA3, 1, iB, 0, null);
                                    } else {
                                        this.o.addLast(new a(jA3, iB));
                                        this.v += iB;
                                    }
                                }
                            }
                            gVar2 = gVar;
                        }
                    } else {
                        gVar2.b(i24);
                    }
                    a(gVar.c());
                }
            } else {
                if (this.s == 0) {
                    z5 = false;
                    if (gVar2.a(this.l.a, 0, 8, true)) {
                        this.s = 8;
                        this.l.c(0);
                        this.r = this.l.h();
                        this.q = this.l.j();
                        if (this.r == 1) {
                            gVar2.b(this.l.a, 8, 8);
                            this.s += 8;
                            this.r = this.l.p();
                        }
                        if (this.r >= this.s) {
                            throw new com.fyber.inneractive.sdk.player.c.l("Atom size less than header length (unsupported).");
                        }
                        jC = gVar.c() - ((long) this.s);
                        if (this.q == com.fyber.inneractive.sdk.player.c.d.d.a.K) {
                            size = this.f.size();
                            for (i13 = 0; i13 < size; i13++) {
                                k kVar9 = this.f.valueAt(i13).a;
                                kVar9.b = jC;
                                kVar9.d = jC;
                                kVar9.c = jC;
                            }
                        }
                        if (this.q == com.fyber.inneractive.sdk.player.c.d.d.a.h) {
                            this.y = null;
                            this.u = jC + this.r;
                            if (!this.G) {
                                this.D.a(new m.a(this.w));
                                this.G = true;
                            }
                            this.p = 2;
                        } else {
                            i11 = this.q;
                            if (i11 != com.fyber.inneractive.sdk.player.c.d.d.a.B || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.D || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.E || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.F || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.G || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.K || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.L || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.M || i11 == com.fyber.inneractive.sdk.player.c.d.d.a.P) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                jC2 = (gVar.c() + this.r) - 8;
                                this.n.add(new com.fyber.inneractive.sdk.player.c.d.d.a.C0102a(this.q, jC2));
                                if (this.r == this.s) {
                                    a(jC2);
                                } else {
                                    a();
                                }
                            } else {
                                i12 = this.q;
                                if (i12 != com.fyber.inneractive.sdk.player.c.d.d.a.S || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.R || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.C || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.A || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.T || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.w || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.x || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.O || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.y || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.z || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.U || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.ac || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.ad || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.ah || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.ag || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.ae || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.af || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.Q || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.N || i12 == com.fyber.inneractive.sdk.player.c.d.d.a.aG) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    if (this.s == 8) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    j = this.r;
                                    if (j <= 2147483647L) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    this.t = new com.fyber.inneractive.sdk.player.c.k.k((int) j);
                                    System.arraycopy(this.l.a, 0, this.t.a, 0, 8);
                                    this.p = 1;
                                } else {
                                    if (this.r <= 2147483647L) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Skipping atom with length > 2147483647 (unsupported).");
                                    }
                                    this.t = null;
                                    this.p = 1;
                                }
                            }
                            z5 = true;
                        }
                        z5 = true;
                    }
                } else {
                    if (this.r == 1) {
                        gVar2.b(this.l.a, 8, 8);
                        this.s += 8;
                        this.r = this.l.p();
                    }
                    if (this.r >= this.s) {
                        throw new com.fyber.inneractive.sdk.player.c.l("Atom size less than header length (unsupported).");
                    }
                    jC = gVar.c() - ((long) this.s);
                    if (this.q == com.fyber.inneractive.sdk.player.c.d.d.a.K) {
                        size = this.f.size();
                        while (i13 < size) {
                            k kVar10 = this.f.valueAt(i13).a;
                            kVar10.b = jC;
                            kVar10.d = jC;
                            kVar10.c = jC;
                        }
                    }
                    if (this.q == com.fyber.inneractive.sdk.player.c.d.d.a.h) {
                        this.y = null;
                        this.u = jC + this.r;
                        if (!this.G) {
                            this.D.a(new m.a(this.w));
                            this.G = true;
                        }
                        this.p = 2;
                    } else {
                        i11 = this.q;
                        if (i11 != com.fyber.inneractive.sdk.player.c.d.d.a.B) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            jC2 = (gVar.c() + this.r) - 8;
                            this.n.add(new com.fyber.inneractive.sdk.player.c.d.d.a.C0102a(this.q, jC2));
                            if (this.r == this.s) {
                                a(jC2);
                            } else {
                                a();
                            }
                        } else {
                            i12 = this.q;
                            if (i12 != com.fyber.inneractive.sdk.player.c.d.d.a.S) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                if (this.s == 8) {
                                    throw new com.fyber.inneractive.sdk.player.c.l("Leaf atom defines extended atom size (unsupported).");
                                }
                                j = this.r;
                                if (j <= 2147483647L) {
                                    throw new com.fyber.inneractive.sdk.player.c.l("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                this.t = new com.fyber.inneractive.sdk.player.c.k.k((int) j);
                                System.arraycopy(this.l.a, 0, this.t.a, 0, 8);
                                this.p = 1;
                            } else {
                                if (this.r <= 2147483647L) {
                                    throw new com.fyber.inneractive.sdk.player.c.l("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.t = null;
                                this.p = 1;
                            }
                        }
                        z5 = true;
                    }
                    z5 = true;
                }
                if (!z5) {
                    return -1;
                }
            }
        }
    }

    private void a() {
        this.p = 0;
        this.s = 0;
    }

    private void a(long j) throws com.fyber.inneractive.sdk.player.c.l {
        i iVarA;
        while (!this.n.isEmpty() && this.n.peek().aQ == j) {
            com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aPop = this.n.pop();
            if (c0102aPop.aP != com.fyber.inneractive.sdk.player.c.d.d.a.B) {
                if (c0102aPop.aP == com.fyber.inneractive.sdk.player.c.d.d.a.K) {
                    a(c0102aPop);
                } else if (!this.n.isEmpty()) {
                    this.n.peek().a(c0102aPop);
                }
            } else {
                com.fyber.inneractive.sdk.player.c.k.a.b(this.e == null, "Unexpected moov box.");
                com.fyber.inneractive.sdk.player.c.c.a aVarA = a(c0102aPop.aR);
                com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102aE = c0102aPop.e(com.fyber.inneractive.sdk.player.c.d.d.a.M);
                SparseArray sparseArray = new SparseArray();
                int size = c0102aE.aR.size();
                long jH = -9223372036854775807L;
                for (int i = 0; i < size; i++) {
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVar = c0102aE.aR.get(i);
                    if (bVar.aP == com.fyber.inneractive.sdk.player.c.d.d.a.y) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar = bVar.aQ;
                        kVar.c(12);
                        Pair pairCreate = Pair.create(Integer.valueOf(kVar.j()), new c(kVar.n() - 1, kVar.n(), kVar.n(), kVar.j()));
                        sparseArray.put(((Integer) pairCreate.first).intValue(), pairCreate.second);
                    } else if (bVar.aP == com.fyber.inneractive.sdk.player.c.d.d.a.N) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar2 = bVar.aQ;
                        kVar2.c(8);
                        jH = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar2.j()) == 0 ? kVar2.h() : kVar2.p();
                    }
                }
                SparseArray sparseArray2 = new SparseArray();
                int size2 = c0102aPop.aS.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a = c0102aPop.aS.get(i2);
                    if (c0102a.aP == com.fyber.inneractive.sdk.player.c.d.d.a.D && (iVarA = com.fyber.inneractive.sdk.player.c.d.d.b.a(c0102a, c0102aPop.d(com.fyber.inneractive.sdk.player.c.d.d.a.C), jH, aVarA, false)) != null) {
                        sparseArray2.put(iVarA.a, iVarA);
                    }
                }
                int size3 = sparseArray2.size();
                if (this.f.size() == 0) {
                    for (int i3 = 0; i3 < size3; i3++) {
                        i iVar = (i) sparseArray2.valueAt(i3);
                        b bVar2 = new b(this.D.a(i3));
                        bVar2.a(iVar, (c) sparseArray.get(iVar.a));
                        this.f.put(iVar.a, bVar2);
                        this.w = Math.max(this.w, iVar.e);
                    }
                    b();
                    this.D.b();
                } else {
                    com.fyber.inneractive.sdk.player.c.k.a.b(this.f.size() == size3);
                    for (int i4 = 0; i4 < size3; i4++) {
                        i iVar2 = (i) sparseArray2.valueAt(i4);
                        this.f.get(iVar2.a).a(iVar2, (c) sparseArray.get(iVar2.a));
                    }
                }
            }
        }
        a();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0215  */
    /* JADX WARN: Code duplicated, block: B:108:0x0222  */
    /* JADX WARN: Code duplicated, block: B:109:0x0225  */
    /* JADX WARN: Code duplicated, block: B:111:0x0229 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x022b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0230  */
    /* JADX WARN: Code duplicated, block: B:115:0x0234  */
    /* JADX WARN: Code duplicated, block: B:116:0x023f  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x024e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x025d  */
    /* JADX WARN: Code duplicated, block: B:125:0x026e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0292  */
    /* JADX WARN: Code duplicated, block: B:220:0x04a7  */
    private void a(com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a) throws com.fyber.inneractive.sdk.player.c.l {
        int i;
        int i2;
        int i3;
        k kVar;
        byte[] bArr;
        int i4;
        int i5;
        int i6;
        byte[] bArr2;
        long jA;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        boolean[] zArr;
        long j;
        boolean z;
        int i7;
        int i8;
        long j2;
        long j3;
        int iN;
        int iN2;
        int iJ;
        boolean z2;
        com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a2 = c0102a;
        SparseArray<b> sparseArray = this.f;
        int i9 = this.d;
        byte[] bArr3 = this.m;
        int size = c0102a2.aS.size();
        int i10 = 0;
        while (i10 < size) {
            com.fyber.inneractive.sdk.player.c.d.d.a.C0102a c0102a3 = c0102a2.aS.get(i10);
            if (c0102a3.aP == com.fyber.inneractive.sdk.player.c.d.d.a.L) {
                com.fyber.inneractive.sdk.player.c.k.k kVar2 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.x).aQ;
                kVar2.c(8);
                int iB = com.fyber.inneractive.sdk.player.c.d.d.a.b(kVar2.j());
                int iJ2 = kVar2.j();
                if ((i9 & 16) != 0) {
                    iJ2 = 0;
                }
                b bVar = sparseArray.get(iJ2);
                if (bVar == null) {
                    bVar = null;
                } else {
                    if ((iB & 1) != 0) {
                        long jP = kVar2.p();
                        bVar.a.c = jP;
                        bVar.a.d = jP;
                    }
                    c cVar = bVar.d;
                    bVar.a.a = new c((iB & 2) != 0 ? kVar2.n() - 1 : cVar.a, (iB & 8) != 0 ? kVar2.n() : cVar.b, (iB & 16) != 0 ? kVar2.n() : cVar.c, (iB & 32) != 0 ? kVar2.n() : cVar.d);
                }
                if (bVar != null) {
                    k kVar3 = bVar.a;
                    long jP2 = kVar3.s;
                    bVar.a();
                    if (c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.w) != null && (i9 & 2) == 0) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar4 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.w).aQ;
                        kVar4.c(8);
                        jP2 = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar4.j()) == 1 ? kVar4.p() : kVar4.h();
                    }
                    List<com.fyber.inneractive.sdk.player.c.d.d.a.b> list = c0102a3.aR;
                    int size2 = list.size();
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < size2) {
                        int i14 = size;
                        com.fyber.inneractive.sdk.player.c.d.d.a.b bVar2 = list.get(i13);
                        long j4 = jP2;
                        if (bVar2.aP == com.fyber.inneractive.sdk.player.c.d.d.a.z) {
                            com.fyber.inneractive.sdk.player.c.k.k kVar5 = bVar2.aQ;
                            kVar5.c(12);
                            int iN3 = kVar5.n();
                            if (iN3 > 0) {
                                i11 += iN3;
                                i12++;
                            }
                        }
                        i13++;
                        size = i14;
                        jP2 = j4;
                    }
                    i2 = size;
                    long j5 = jP2;
                    bVar.g = 0;
                    bVar.f = 0;
                    bVar.e = 0;
                    k kVar6 = bVar.a;
                    kVar6.e = i12;
                    kVar6.f = i11;
                    if (kVar6.h == null || kVar6.h.length < i12) {
                        kVar6.g = new long[i12];
                        kVar6.h = new int[i12];
                    }
                    if (kVar6.i == null || kVar6.i.length < i11) {
                        int i15 = (i11 * 125) / 100;
                        kVar6.i = new int[i15];
                        kVar6.j = new int[i15];
                        kVar6.k = new long[i15];
                        kVar6.l = new boolean[i15];
                        kVar6.n = new boolean[i15];
                    }
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    while (i16 < size2) {
                        com.fyber.inneractive.sdk.player.c.d.d.a.b bVar3 = list.get(i16);
                        if (bVar3.aP == com.fyber.inneractive.sdk.player.c.d.d.a.z) {
                            int i19 = i17 + 1;
                            com.fyber.inneractive.sdk.player.c.k.k kVar7 = bVar3.aQ;
                            kVar7.c(8);
                            int iB2 = com.fyber.inneractive.sdk.player.c.d.d.a.b(kVar7.j());
                            i iVar = bVar.c;
                            k kVar8 = bVar.a;
                            c cVar2 = kVar8.a;
                            kVar8.h[i17] = kVar7.n();
                            kVar8.g[i17] = kVar8.c;
                            if ((iB2 & 1) != 0) {
                                long[] jArr2 = kVar8.g;
                                jArr2[i17] = jArr2[i17] + ((long) kVar7.j());
                            }
                            boolean z3 = (iB2 & 4) != 0;
                            int iN4 = cVar2.d;
                            if (z3) {
                                iN4 = kVar7.n();
                            }
                            boolean z4 = (iB2 & 256) != 0;
                            boolean z5 = (iB2 & 512) != 0;
                            boolean z6 = (iB2 & 1024) != 0;
                            int i20 = iN4;
                            boolean z7 = (iB2 & 2048) != 0;
                            if (iVar.i != null) {
                                bArr2 = bArr3;
                                if (iVar.i.length == 1 && iVar.i[0] == 0) {
                                    jA = t.a(iVar.j[0], 1000L, iVar.c);
                                }
                                iArr = kVar8.i;
                                iArr2 = kVar8.j;
                                jArr = kVar8.k;
                                zArr = kVar8.l;
                                j = jA;
                                if (iVar.b == 2 || (i9 & 1) == 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                i7 = kVar8.h[i17] + i18;
                                i8 = i18;
                                j2 = iVar.c;
                                if (i17 > 0) {
                                    j3 = kVar8.s;
                                } else {
                                    j3 = j5;
                                }
                                while (i8 < i7) {
                                    if (z4) {
                                        iN = kVar7.n();
                                    } else {
                                        iN = cVar2.b;
                                    }
                                    if (z5) {
                                        iN2 = kVar7.n();
                                    } else {
                                        iN2 = cVar2.c;
                                    }
                                    if (i8 != 0 && z3) {
                                        iJ = i20;
                                    } else if (z6) {
                                        iJ = kVar7.j();
                                    } else {
                                        iJ = cVar2.d;
                                    }
                                    if (z7) {
                                        iArr2[i8] = (int) (((long) (kVar7.j() * 1000)) / j2);
                                    } else {
                                        iArr2[i8] = 0;
                                    }
                                    jArr[i8] = t.a(j3, 1000L, j2) - j;
                                    iArr[i8] = iN2;
                                    if (((iJ >> 16) & 1) == 0 || (z && i8 != 0)) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    zArr[i8] = z2;
                                    j3 += (long) iN;
                                    i8++;
                                    z4 = z4;
                                    z3 = z3;
                                    i9 = i9;
                                    z6 = z6;
                                }
                                i6 = i9;
                                kVar8.s = j3;
                                i18 = i7;
                                i17 = i19;
                            } else {
                                bArr2 = bArr3;
                            }
                            jA = 0;
                            iArr = kVar8.i;
                            iArr2 = kVar8.j;
                            jArr = kVar8.k;
                            zArr = kVar8.l;
                            j = jA;
                            if (iVar.b == 2) {
                                z = false;
                            } else {
                                z = false;
                            }
                            i7 = kVar8.h[i17] + i18;
                            i8 = i18;
                            j2 = iVar.c;
                            if (i17 > 0) {
                                j3 = kVar8.s;
                            } else {
                                j3 = j5;
                            }
                            while (i8 < i7) {
                                if (z4) {
                                    iN = kVar7.n();
                                } else {
                                    iN = cVar2.b;
                                }
                                if (z5) {
                                    iN2 = kVar7.n();
                                } else {
                                    iN2 = cVar2.c;
                                }
                                if (i8 != 0) {
                                    if (z6) {
                                        iJ = kVar7.j();
                                    } else {
                                        iJ = cVar2.d;
                                    }
                                } else if (z6) {
                                    iJ = kVar7.j();
                                } else {
                                    iJ = cVar2.d;
                                }
                                if (z7) {
                                    iArr2[i8] = (int) (((long) (kVar7.j() * 1000)) / j2);
                                } else {
                                    iArr2[i8] = 0;
                                }
                                jArr[i8] = t.a(j3, 1000L, j2) - j;
                                iArr[i8] = iN2;
                                if (((iJ >> 16) & 1) == 0) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                zArr[i8] = z2;
                                j3 += (long) iN;
                                i8++;
                                z4 = z4;
                                z3 = z3;
                                i9 = i9;
                                z6 = z6;
                            }
                            i6 = i9;
                            kVar8.s = j3;
                            i18 = i7;
                            i17 = i19;
                        } else {
                            i16 = i16;
                            i6 = i9;
                            bArr2 = bArr3;
                            bVar = bVar;
                        }
                        i16++;
                        list = list;
                        size2 = size2;
                        i10 = i10;
                        kVar3 = kVar3;
                        bArr3 = bArr2;
                        bVar = bVar;
                        c0102a3 = c0102a3;
                        i9 = i6;
                    }
                    i = i9;
                    byte[] bArr4 = bArr3;
                    k kVar9 = kVar3;
                    i3 = i10;
                    b bVar4 = bVar;
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.ac);
                    if (bVarD != null) {
                        kVar = kVar9;
                        j jVar = bVar4.c.h[kVar.a.a];
                        com.fyber.inneractive.sdk.player.c.k.k kVar10 = bVarD.aQ;
                        int i21 = jVar.b;
                        kVar10.c(8);
                        if ((com.fyber.inneractive.sdk.player.c.d.d.a.b(kVar10.j()) & 1) == 1) {
                            kVar10.d(8);
                        }
                        int iD = kVar10.d();
                        int iN5 = kVar10.n();
                        if (iN5 != kVar.f) {
                            throw new com.fyber.inneractive.sdk.player.c.l("Length mismatch: " + iN5 + ", " + kVar.f);
                        }
                        if (iD == 0) {
                            boolean[] zArr2 = kVar.n;
                            i5 = 0;
                            for (int i22 = 0; i22 < iN5; i22++) {
                                int iD2 = kVar10.d();
                                i5 += iD2;
                                zArr2[i22] = iD2 > i21;
                            }
                        } else {
                            i5 = (iD * iN5) + 0;
                            Arrays.fill(kVar.n, 0, iN5, iD > i21);
                        }
                        kVar.a(i5);
                    } else {
                        kVar = kVar9;
                    }
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD2 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.ad);
                    if (bVarD2 != null) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar11 = bVarD2.aQ;
                        kVar11.c(8);
                        int iJ3 = kVar11.j();
                        if ((com.fyber.inneractive.sdk.player.c.d.d.a.b(iJ3) & 1) == 1) {
                            kVar11.d(8);
                        }
                        int iN6 = kVar11.n();
                        if (iN6 != 1) {
                            throw new com.fyber.inneractive.sdk.player.c.l("Unexpected saio entry count: " + iN6);
                        }
                        kVar.d += com.fyber.inneractive.sdk.player.c.d.d.a.a(iJ3) == 0 ? kVar11.h() : kVar11.p();
                    }
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD3 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.ah);
                    if (bVarD3 != null) {
                        a(bVarD3.aQ, 0, kVar);
                    }
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD4 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.ae);
                    com.fyber.inneractive.sdk.player.c.d.d.a.b bVarD5 = c0102a3.d(com.fyber.inneractive.sdk.player.c.d.d.a.af);
                    if (bVarD4 != null && bVarD5 != null) {
                        com.fyber.inneractive.sdk.player.c.k.k kVar12 = bVarD4.aQ;
                        com.fyber.inneractive.sdk.player.c.k.k kVar13 = bVarD5.aQ;
                        kVar12.c(8);
                        int iJ4 = kVar12.j();
                        if (kVar12.j() == b) {
                            if (com.fyber.inneractive.sdk.player.c.d.d.a.a(iJ4) == 1) {
                                kVar12.d(4);
                            }
                            if (kVar12.j() != 1) {
                                throw new com.fyber.inneractive.sdk.player.c.l("Entry count in sbgp != 1 (unsupported).");
                            }
                            kVar13.c(8);
                            int iJ5 = kVar13.j();
                            if (kVar13.j() == b) {
                                int iA = com.fyber.inneractive.sdk.player.c.d.d.a.a(iJ5);
                                if (iA != 1) {
                                    i4 = 2;
                                    if (iA >= 2) {
                                        kVar13.d(4);
                                    }
                                } else {
                                    if (kVar13.h() == 0) {
                                        throw new com.fyber.inneractive.sdk.player.c.l("Variable length decription in sgpd found (unsupported)");
                                    }
                                    i4 = 2;
                                }
                                if (kVar13.h() != 1) {
                                    throw new com.fyber.inneractive.sdk.player.c.l("Entry count in sgpd != 1 (unsupported).");
                                }
                                kVar13.d(i4);
                                if (kVar13.d() == 1) {
                                    int iD3 = kVar13.d();
                                    byte[] bArr5 = new byte[16];
                                    kVar13.a(bArr5, 0, 16);
                                    kVar.m = true;
                                    kVar.o = new j(true, iD3, bArr5);
                                }
                            }
                        }
                    }
                    int size3 = c0102a3.aR.size();
                    int i23 = 0;
                    while (i23 < size3) {
                        com.fyber.inneractive.sdk.player.c.d.d.a.b bVar5 = c0102a3.aR.get(i23);
                        if (bVar5.aP == com.fyber.inneractive.sdk.player.c.d.d.a.ag) {
                            com.fyber.inneractive.sdk.player.c.k.k kVar14 = bVar5.aQ;
                            kVar14.c(8);
                            bArr = bArr4;
                            kVar14.a(bArr, 0, 16);
                            if (Arrays.equals(bArr, c)) {
                                a(kVar14, 16, kVar);
                            }
                        } else {
                            bArr = bArr4;
                        }
                        i23++;
                        bArr4 = bArr;
                    }
                    bArr3 = bArr4;
                } else {
                    i = i9;
                    i2 = size;
                    i3 = i10;
                }
            } else {
                i = i9;
                i2 = size;
                i3 = i10;
            }
            c0102a2 = c0102a;
            i10 = i3 + 1;
            sparseArray = sparseArray;
            size = i2;
            i9 = i;
        }
        com.fyber.inneractive.sdk.player.c.c.a aVarA = a(c0102a2.aR);
        if (aVarA != null) {
            e eVar = this;
            int i24 = 0;
            for (int size4 = eVar.f.size(); i24 < size4; size4 = size4) {
                b bVarValueAt = eVar.f.valueAt(i24);
                n nVar = bVarValueAt.b;
                com.fyber.inneractive.sdk.player.c.h hVar = bVarValueAt.c.f;
                nVar.a(new com.fyber.inneractive.sdk.player.c.h(hVar.a, hVar.e, hVar.f, hVar.c, hVar.b, hVar.g, hVar.j, hVar.k, hVar.l, hVar.m, hVar.n, hVar.p, hVar.o, hVar.q, hVar.r, hVar.s, hVar.t, hVar.u, hVar.v, hVar.x, hVar.y, hVar.z, hVar.w, hVar.h, aVarA, hVar.d));
                i24++;
                eVar = this;
            }
        }
    }

    private void b() {
        if ((this.d & 4) != 0 && this.E == null) {
            n nVarA = this.D.a(this.f.size());
            this.E = nVarA;
            nVarA.a(com.fyber.inneractive.sdk.player.c.h.a(MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE));
        }
        if ((this.d & 8) == 0 || this.F != null) {
            return;
        }
        n nVarA2 = this.D.a(this.f.size() + 1);
        nVarA2.a(com.fyber.inneractive.sdk.player.c.h.a((String) null, MimeTypes.APPLICATION_CEA608, 0, (String) null, (com.fyber.inneractive.sdk.player.c.c.a) null));
        this.F = new n[]{nVarA2};
    }

    private static void a(com.fyber.inneractive.sdk.player.c.k.k kVar, int i, k kVar2) throws com.fyber.inneractive.sdk.player.c.l {
        kVar.c(i + 8);
        int iB = com.fyber.inneractive.sdk.player.c.d.d.a.b(kVar.j());
        if ((iB & 1) != 0) {
            throw new com.fyber.inneractive.sdk.player.c.l("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iB & 2) != 0;
        int iN = kVar.n();
        if (iN != kVar2.f) {
            throw new com.fyber.inneractive.sdk.player.c.l("Length mismatch: " + iN + ", " + kVar2.f);
        }
        Arrays.fill(kVar2.n, 0, iN, z);
        kVar2.a(kVar.b());
        kVar.a(kVar2.q.a, 0, kVar2.p);
        kVar2.q.c(0);
        kVar2.r = false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    private static com.fyber.inneractive.sdk.player.c.c.a a(List<com.fyber.inneractive.sdk.player.c.d.d.a.b> list) {
        Pair pairCreate;
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            com.fyber.inneractive.sdk.player.c.d.d.a.b bVar = list.get(i);
            if (bVar.aP == com.fyber.inneractive.sdk.player.c.d.d.a.U) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.aQ.a;
                com.fyber.inneractive.sdk.player.c.k.k kVar = new com.fyber.inneractive.sdk.player.c.k.k(bArr);
                if (kVar.c < 32) {
                    pairCreate = null;
                } else {
                    kVar.c(0);
                    if (kVar.j() == kVar.b() + 4 && kVar.j() == com.fyber.inneractive.sdk.player.c.d.d.a.U) {
                        int iA = com.fyber.inneractive.sdk.player.c.d.d.a.a(kVar.j());
                        if (iA > 1) {
                            Log.w("PsshAtomUtil", "Unsupported pssh version: " + iA);
                        } else {
                            UUID uuid = new UUID(kVar.l(), kVar.l());
                            if (iA == 1) {
                                kVar.d(kVar.n() * 16);
                            }
                            int iN = kVar.n();
                            if (iN == kVar.b()) {
                                byte[] bArr2 = new byte[iN];
                                kVar.a(bArr2, 0, iN);
                                pairCreate = Pair.create(uuid, bArr2);
                            }
                        }
                        pairCreate = null;
                    } else {
                        pairCreate = null;
                    }
                }
                UUID uuid2 = pairCreate == null ? null : (UUID) pairCreate.first;
                if (uuid2 == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new com.fyber.inneractive.sdk.player.c.c.a.C0100a(uuid2, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new com.fyber.inneractive.sdk.player.c.c.a(arrayList);
    }

    private static final class a {
        public final long a;
        public final int b;

        public a(long j, int i) {
            this.a = j;
            this.b = i;
        }
    }

    private static final class b {
        public final k a = new k();
        public final n b;
        public i c;
        public c d;
        public int e;
        public int f;
        public int g;

        public b(n nVar) {
            this.b = nVar;
        }

        public final void a(i iVar, c cVar) {
            this.c = (i) com.fyber.inneractive.sdk.player.c.k.a.a(iVar);
            this.d = (c) com.fyber.inneractive.sdk.player.c.k.a.a(cVar);
            this.b.a(iVar.f);
            a();
        }

        public final void a() {
            k kVar = this.a;
            kVar.e = 0;
            kVar.s = 0L;
            kVar.m = false;
            kVar.r = false;
            kVar.o = null;
            this.e = 0;
            this.g = 0;
            this.f = 0;
        }
    }
}
