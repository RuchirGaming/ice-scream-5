package com.yandex.mobile.ads.impl;

import android.util.Pair;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class pq implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$pq$PFlpjk6B16Tjk1QZkkQbieRZ86s
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return pq.c();
        }
    };
    private static final byte[] b = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final le c = le.a(null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
    private long A;
    private long B;
    private b C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private od H;
    private op[] I;
    private op[] J;
    private boolean K;
    private final int d;
    private final pw e;
    private final List<le> f;
    private final SparseArray<b> g;
    private final yk h;
    private final yk i;
    private final yk j;
    private final byte[] k;
    private final yk l;
    private final yu m;
    private final sf n;
    private final yk o;
    private final ArrayDeque<pm.a> p;
    private final ArrayDeque<a> q;
    private final op r;
    private int s;
    private int t;
    private long u;
    private int v;
    private yk w;
    private long x;
    private int y;
    private long z;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] c() {
        return new ob[]{new pq()};
    }

    public pq() {
        this(0);
    }

    public pq(int i) {
        this(i, (byte) 0);
    }

    private pq(int i, byte b2) {
        this(i, (List<le>) Collections.emptyList());
    }

    private pq(int i, List<le> list) {
        this(i, list, (byte) 0);
    }

    private pq(int i, List<le> list, byte b2) {
        this.d = i | 0;
        this.m = null;
        this.e = null;
        this.f = Collections.unmodifiableList(list);
        this.r = null;
        this.n = new sf();
        this.o = new yk(16);
        this.h = new yk(yi.a);
        this.i = new yk(5);
        this.j = new yk();
        byte[] bArr = new byte[16];
        this.k = bArr;
        this.l = new yk(bArr);
        this.p = new ArrayDeque<>();
        this.q = new ArrayDeque<>();
        this.g = new SparseArray<>();
        this.A = C.TIME_UNSET;
        this.z = C.TIME_UNSET;
        this.B = C.TIME_UNSET;
        a();
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        return pv.a(ocVar);
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.H = odVar;
        if (this.e != null) {
            b bVar = new b(odVar.a(0));
            bVar.a(this.e, new po(0, 0, 0, 0));
            this.g.put(0, bVar);
            b();
            this.H.a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.valueAt(i).a();
        }
        this.q.clear();
        this.y = 0;
        this.z = j2;
        this.p.clear();
        a();
    }

    /* JADX WARN: Code duplicated, block: B:168:0x053e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0553  */
    /* JADX WARN: Code duplicated, block: B:171:0x0559  */
    /* JADX WARN: Code duplicated, block: B:178:0x0579  */
    /* JADX WARN: Code duplicated, block: B:181:0x058d  */
    /* JADX WARN: Code duplicated, block: B:183:0x059c  */
    /* JADX WARN: Code duplicated, block: B:185:0x05a5 A[LOOP:1: B:184:0x05a3->B:185:0x05a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:190:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:193:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:212:0x060d  */
    /* JADX WARN: Code duplicated, block: B:214:0x0610  */
    /* JADX WARN: Code duplicated, block: B:216:0x062f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0633  */
    /* JADX WARN: Code duplicated, block: B:218:0x0637  */
    /* JADX WARN: Code duplicated, block: B:258:0x069a  */
    /* JADX WARN: Code duplicated, block: B:261:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:263:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:265:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:270:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:272:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:286:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x06ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x06c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x06e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x06eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x020d A[EDGE_INSN: B:328:0x020d->B:73:0x020d BREAK  A[LOOP:10: B:70:0x01fb->B:72:0x0201], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x012b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0133  */
    /* JADX WARN: Code duplicated, block: B:52:0x014d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0162  */
    /* JADX WARN: Code duplicated, block: B:58:0x017b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fb A[LOOP:10: B:70:0x01fb->B:72:0x0201, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:72:0x0201 A[LOOP:10: B:70:0x01fb->B:72:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0219  */
    /* JADX WARN: Code duplicated, block: B:76:0x0223  */
    /* JADX WARN: Code duplicated, block: B:80:0x023c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0252  */
    /* JADX WARN: Code duplicated, block: B:85:0x025c  */
    /* JADX WARN: Code duplicated, block: B:88:0x027a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        pw pwVar;
        op opVar;
        long jB;
        yu yuVar;
        int i;
        int i2;
        boolean z;
        px pxVarC;
        int i3;
        op.a aVar;
        a aVarRemoveFirst;
        long jC;
        yu yuVar2;
        int i4;
        byte[] bArr;
        int i5;
        int i6;
        int i7;
        int iO;
        boolean z2;
        int iA;
        int i8;
        long jB2;
        String str;
        long jB3;
        long jM;
        String str2;
        long jC2;
        long jW;
        long jW2;
        long j;
        long jD;
        long jC3;
        int i9;
        boolean z3;
        int i10;
        boolean z4;
        long j2;
        long jC4;
        boolean z5;
        int size;
        int i11;
        oc ocVar2 = ocVar;
        while (true) {
            int i12 = this.s;
            int i13 = 1;
            if (i12 == 0) {
                if (this.v == 0) {
                    if (ocVar2.a(this.o.a, 0, 8, true)) {
                        this.v = 8;
                        this.o.c(0);
                        this.u = this.o.m();
                        this.t = this.o.o();
                        j = this.u;
                        if (j == 1) {
                            ocVar2.b(this.o.a, 8, 8);
                            this.v += 8;
                            this.u = this.o.w();
                        } else if (j == 0) {
                            jD = ocVar.d();
                            if (jD == -1) {
                                jD = this.p.peek().b;
                            }
                            if (jD != -1) {
                                this.u = (jD - ocVar.c()) + ((long) this.v);
                            }
                        }
                        if (this.u >= this.v) {
                            throw new lk("Atom size less than header length (unsupported).");
                        }
                        jC3 = ocVar.c() - ((long) this.v);
                        if (this.t == 1836019558) {
                            size = this.g.size();
                            for (i11 = 0; i11 < size; i11++) {
                                py pyVar = this.g.valueAt(i11).b;
                                pyVar.b = jC3;
                                pyVar.d = jC3;
                                pyVar.c = jC3;
                            }
                        }
                        i9 = this.t;
                        if (i9 == 1835295092) {
                            this.C = null;
                            this.x = this.u + jC3;
                            if (!this.K) {
                                this.H.a(new on.b(this.A, jC3));
                                this.K = true;
                            }
                            this.s = 2;
                        } else {
                            if (i9 != 1836019574) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            if (z3) {
                                jC4 = (ocVar.c() + this.u) - 8;
                                this.p.push(new pm.a(this.t, jC4));
                                if (this.u == this.v) {
                                    a(jC4);
                                } else {
                                    a();
                                }
                            } else {
                                i10 = this.t;
                                if (i10 != 1751411826) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                if (z4) {
                                    if (this.v == 8) {
                                        throw new lk("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    j2 = this.u;
                                    if (j2 <= 2147483647L) {
                                        throw new lk("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    this.w = new yk((int) j2);
                                    System.arraycopy(this.o.a, 0, this.w.a, 0, 8);
                                    this.s = 1;
                                } else {
                                    if (this.u <= 2147483647L) {
                                        throw new lk("Skipping atom with length > 2147483647 (unsupported).");
                                    }
                                    this.w = null;
                                    this.s = 1;
                                }
                            }
                            z5 = true;
                        }
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    j = this.u;
                    if (j == 1) {
                        ocVar2.b(this.o.a, 8, 8);
                        this.v += 8;
                        this.u = this.o.w();
                    } else if (j == 0) {
                        jD = ocVar.d();
                        if (jD == -1 && !this.p.isEmpty()) {
                            jD = this.p.peek().b;
                        }
                        if (jD != -1) {
                            this.u = (jD - ocVar.c()) + ((long) this.v);
                        }
                    }
                    if (this.u >= this.v) {
                        throw new lk("Atom size less than header length (unsupported).");
                    }
                    jC3 = ocVar.c() - ((long) this.v);
                    if (this.t == 1836019558) {
                        size = this.g.size();
                        while (i11 < size) {
                            py pyVar2 = this.g.valueAt(i11).b;
                            pyVar2.b = jC3;
                            pyVar2.d = jC3;
                            pyVar2.c = jC3;
                        }
                    }
                    i9 = this.t;
                    if (i9 == 1835295092) {
                        this.C = null;
                        this.x = this.u + jC3;
                        if (!this.K) {
                            this.H.a(new on.b(this.A, jC3));
                            this.K = true;
                        }
                        this.s = 2;
                    } else {
                        if (i9 != 1836019574 || i9 == 1953653099 || i9 == 1835297121 || i9 == 1835626086 || i9 == 1937007212 || i9 == 1836019558 || i9 == 1953653094 || i9 == 1836475768 || i9 == 1701082227) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            jC4 = (ocVar.c() + this.u) - 8;
                            this.p.push(new pm.a(this.t, jC4));
                            if (this.u == this.v) {
                                a(jC4);
                            } else {
                                a();
                            }
                        } else {
                            i10 = this.t;
                            if (i10 != 1751411826 || i10 == 1835296868 || i10 == 1836476516 || i10 == 1936286840 || i10 == 1937011556 || i10 == 1952867444 || i10 == 1952868452 || i10 == 1953196132 || i10 == 1953654136 || i10 == 1953658222 || i10 == 1886614376 || i10 == 1935763834 || i10 == 1935763823 || i10 == 1936027235 || i10 == 1970628964 || i10 == 1935828848 || i10 == 1936158820 || i10 == 1701606260 || i10 == 1835362404 || i10 == 1701671783) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                if (this.v == 8) {
                                    throw new lk("Leaf atom defines extended atom size (unsupported).");
                                }
                                j2 = this.u;
                                if (j2 <= 2147483647L) {
                                    throw new lk("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                this.w = new yk((int) j2);
                                System.arraycopy(this.o.a, 0, this.w.a, 0, 8);
                                this.s = 1;
                            } else {
                                if (this.u <= 2147483647L) {
                                    throw new lk("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.w = null;
                                this.s = 1;
                            }
                        }
                        z5 = true;
                    }
                    z5 = true;
                }
                if (!z5) {
                    return -1;
                }
            } else if (i12 != 1) {
                long j3 = Long.MAX_VALUE;
                if (i12 != 2) {
                    if (i12 == 3) {
                        if (this.C == null) {
                            SparseArray<b> sparseArray = this.g;
                            int size2 = sparseArray.size();
                            b bVar = null;
                            for (int i14 = 0; i14 < size2; i14++) {
                                b bVarValueAt = sparseArray.valueAt(i14);
                                if (bVarValueAt.h != bVarValueAt.b.e) {
                                    long j4 = bVarValueAt.b.g[bVarValueAt.h];
                                    if (j4 < j3) {
                                        bVar = bVarValueAt;
                                        j3 = j4;
                                    }
                                }
                            }
                            if (bVar == null) {
                                int iC = (int) (this.x - ocVar.c());
                                if (iC < 0) {
                                    throw new lk("Offset to end of mdat was negative.");
                                }
                                ocVar2.b(iC);
                                a();
                                i13 = 0;
                            } else {
                                int iC2 = (int) (bVar.b.g[bVar.h] - ocVar.c());
                                if (iC2 < 0) {
                                    ye.c("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    iC2 = 0;
                                }
                                ocVar2.b(iC2);
                                this.C = bVar;
                                this.D = this.C.b.i[this.C.f];
                                if (this.C.f < this.C.i) {
                                    ocVar2.b(this.D);
                                    b.a(this.C);
                                    if (!this.C.b()) {
                                        this.C = null;
                                    }
                                    this.s = 3;
                                } else {
                                    if (this.C.d.g == 1) {
                                        this.D -= 8;
                                        ocVar2.b(8);
                                    }
                                    if (MimeTypes.AUDIO_AC4.equals(this.C.d.f.i)) {
                                        this.E = this.C.a(this.D, 7);
                                        mb.a(this.D, this.l);
                                        this.C.a.a(this.l, 7);
                                        this.E += 7;
                                        i8 = 0;
                                    } else {
                                        i8 = 0;
                                        this.E = this.C.a(this.D, 0);
                                    }
                                    this.D += this.E;
                                    this.s = 4;
                                    this.F = i8;
                                    py pyVar3 = this.C.b;
                                    pwVar = this.C.d;
                                    opVar = this.C.a;
                                    int i15 = this.C.f;
                                    jB = pyVar3.b(i15);
                                    yuVar = this.m;
                                    if (yuVar != null) {
                                        jB = yuVar.c(jB);
                                    }
                                    if (pwVar.j == 0) {
                                        while (true) {
                                            i = this.E;
                                            i2 = this.D;
                                            if (i >= i2) {
                                                break;
                                                break;
                                            }
                                            this.E += opVar.a(ocVar2, i2 - i, false);
                                        }
                                    } else {
                                        bArr = this.i.a;
                                        bArr[0] = 0;
                                        bArr[1] = 0;
                                        bArr[2] = 0;
                                        i5 = pwVar.j + 1;
                                        i6 = 4 - pwVar.j;
                                        while (this.E < this.D) {
                                            i7 = this.F;
                                            if (i7 == 0) {
                                                ocVar2.b(bArr, i6, i5);
                                                this.i.c(0);
                                                iO = this.i.o();
                                                if (iO <= 0) {
                                                    throw new lk("Invalid NAL length");
                                                }
                                                this.F = iO - 1;
                                                this.h.c(0);
                                                opVar.a(this.h, 4);
                                                opVar.a(this.i, i13);
                                                if (this.J.length > 0) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                                this.G = z2;
                                                this.E += 5;
                                                this.D += i6;
                                                i13 = 1;
                                            } else {
                                                if (this.G) {
                                                    this.j.a(i7);
                                                    ocVar2.b(this.j.a, 0, this.F);
                                                    opVar.a(this.j, this.F);
                                                    iA = this.F;
                                                    int iA2 = yi.a(this.j.a, this.j.c());
                                                    this.j.c(MimeTypes.VIDEO_H265.equals(pwVar.f.i) ? 1 : 0);
                                                    this.j.b(iA2);
                                                    uo.a(jB, this.j, this.J);
                                                } else {
                                                    iA = opVar.a(ocVar2, i7, false);
                                                }
                                                this.E += iA;
                                                this.F -= iA;
                                                i13 = 1;
                                            }
                                        }
                                    }
                                    z = pyVar3.l[i15];
                                    pxVarC = this.C.c();
                                    if (pxVarC != null) {
                                        i3 = (z ? 1 : 0) | 1073741824;
                                        aVar = pxVarC.c;
                                    } else {
                                        i3 = z ? 1 : 0;
                                        aVar = null;
                                    }
                                    opVar.a(jB, i3, this.D, 0, aVar);
                                    while (!this.q.isEmpty()) {
                                        aVarRemoveFirst = this.q.removeFirst();
                                        this.y -= aVarRemoveFirst.b;
                                        jC = aVarRemoveFirst.a + jB;
                                        yuVar2 = this.m;
                                        if (yuVar2 != null) {
                                            jC = yuVar2.c(jC);
                                        }
                                        for (op opVar2 : this.I) {
                                            opVar2.a(jC, 1, aVarRemoveFirst.b, this.y, null);
                                        }
                                    }
                                    if (!this.C.b()) {
                                        this.C = null;
                                    }
                                    this.s = 3;
                                    i13 = 1;
                                }
                            }
                        } else {
                            this.D = this.C.b.i[this.C.f];
                            if (this.C.f < this.C.i) {
                                ocVar2.b(this.D);
                                b.a(this.C);
                                if (!this.C.b()) {
                                    this.C = null;
                                }
                                this.s = 3;
                            } else {
                                if (this.C.d.g == 1) {
                                    this.D -= 8;
                                    ocVar2.b(8);
                                }
                                if (MimeTypes.AUDIO_AC4.equals(this.C.d.f.i)) {
                                    this.E = this.C.a(this.D, 7);
                                    mb.a(this.D, this.l);
                                    this.C.a.a(this.l, 7);
                                    this.E += 7;
                                    i8 = 0;
                                } else {
                                    i8 = 0;
                                    this.E = this.C.a(this.D, 0);
                                }
                                this.D += this.E;
                                this.s = 4;
                                this.F = i8;
                                py pyVar4 = this.C.b;
                                pwVar = this.C.d;
                                opVar = this.C.a;
                                int i16 = this.C.f;
                                jB = pyVar4.b(i16);
                                yuVar = this.m;
                                if (yuVar != null) {
                                    jB = yuVar.c(jB);
                                }
                                if (pwVar.j == 0) {
                                    while (true) {
                                        i = this.E;
                                        i2 = this.D;
                                        if (i >= i2) {
                                            break;
                                            break;
                                        }
                                        this.E += opVar.a(ocVar2, i2 - i, false);
                                    }
                                } else {
                                    bArr = this.i.a;
                                    bArr[0] = 0;
                                    bArr[1] = 0;
                                    bArr[2] = 0;
                                    i5 = pwVar.j + 1;
                                    i6 = 4 - pwVar.j;
                                    while (this.E < this.D) {
                                        i7 = this.F;
                                        if (i7 == 0) {
                                            ocVar2.b(bArr, i6, i5);
                                            this.i.c(0);
                                            iO = this.i.o();
                                            if (iO <= 0) {
                                                throw new lk("Invalid NAL length");
                                            }
                                            this.F = iO - 1;
                                            this.h.c(0);
                                            opVar.a(this.h, 4);
                                            opVar.a(this.i, i13);
                                            if (this.J.length > 0) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            this.G = z2;
                                            this.E += 5;
                                            this.D += i6;
                                            i13 = 1;
                                        } else {
                                            if (this.G) {
                                                this.j.a(i7);
                                                ocVar2.b(this.j.a, 0, this.F);
                                                opVar.a(this.j, this.F);
                                                iA = this.F;
                                                int iA3 = yi.a(this.j.a, this.j.c());
                                                this.j.c(MimeTypes.VIDEO_H265.equals(pwVar.f.i) ? 1 : 0);
                                                this.j.b(iA3);
                                                uo.a(jB, this.j, this.J);
                                            } else {
                                                iA = opVar.a(ocVar2, i7, false);
                                            }
                                            this.E += iA;
                                            this.F -= iA;
                                            i13 = 1;
                                        }
                                    }
                                }
                                z = pyVar4.l[i16];
                                pxVarC = this.C.c();
                                if (pxVarC != null) {
                                    i3 = (z ? 1 : 0) | 1073741824;
                                    aVar = pxVarC.c;
                                } else {
                                    i3 = z ? 1 : 0;
                                    aVar = null;
                                }
                                opVar.a(jB, i3, this.D, 0, aVar);
                                while (!this.q.isEmpty()) {
                                    aVarRemoveFirst = this.q.removeFirst();
                                    this.y -= aVarRemoveFirst.b;
                                    jC = aVarRemoveFirst.a + jB;
                                    yuVar2 = this.m;
                                    if (yuVar2 != null) {
                                        jC = yuVar2.c(jC);
                                    }
                                    while (i4 < r6) {
                                        opVar2.a(jC, 1, aVarRemoveFirst.b, this.y, null);
                                    }
                                }
                                if (!this.C.b()) {
                                    this.C = null;
                                }
                                this.s = 3;
                                i13 = 1;
                            }
                        }
                    } else {
                        py pyVar5 = this.C.b;
                        pwVar = this.C.d;
                        opVar = this.C.a;
                        int i17 = this.C.f;
                        jB = pyVar5.b(i17);
                        yuVar = this.m;
                        if (yuVar != null) {
                            jB = yuVar.c(jB);
                        }
                        if (pwVar.j == 0) {
                            while (true) {
                                i = this.E;
                                i2 = this.D;
                                if (i >= i2) {
                                    break;
                                }
                                this.E += opVar.a(ocVar2, i2 - i, false);
                            }
                        } else {
                            bArr = this.i.a;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            i5 = pwVar.j + 1;
                            i6 = 4 - pwVar.j;
                            while (this.E < this.D) {
                                i7 = this.F;
                                if (i7 == 0) {
                                    ocVar2.b(bArr, i6, i5);
                                    this.i.c(0);
                                    iO = this.i.o();
                                    if (iO <= 0) {
                                        throw new lk("Invalid NAL length");
                                    }
                                    this.F = iO - 1;
                                    this.h.c(0);
                                    opVar.a(this.h, 4);
                                    opVar.a(this.i, i13);
                                    if (this.J.length > 0 || !yi.a(pwVar.f.i, bArr[4])) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    this.G = z2;
                                    this.E += 5;
                                    this.D += i6;
                                    i13 = 1;
                                } else {
                                    if (this.G) {
                                        this.j.a(i7);
                                        ocVar2.b(this.j.a, 0, this.F);
                                        opVar.a(this.j, this.F);
                                        iA = this.F;
                                        int iA4 = yi.a(this.j.a, this.j.c());
                                        this.j.c(MimeTypes.VIDEO_H265.equals(pwVar.f.i) ? 1 : 0);
                                        this.j.b(iA4);
                                        uo.a(jB, this.j, this.J);
                                    } else {
                                        iA = opVar.a(ocVar2, i7, false);
                                    }
                                    this.E += iA;
                                    this.F -= iA;
                                    i13 = 1;
                                }
                            }
                        }
                        z = pyVar5.l[i17];
                        pxVarC = this.C.c();
                        if (pxVarC != null) {
                            i3 = (z ? 1 : 0) | 1073741824;
                            aVar = pxVarC.c;
                        } else {
                            i3 = z ? 1 : 0;
                            aVar = null;
                        }
                        opVar.a(jB, i3, this.D, 0, aVar);
                        while (!this.q.isEmpty()) {
                            aVarRemoveFirst = this.q.removeFirst();
                            this.y -= aVarRemoveFirst.b;
                            jC = aVarRemoveFirst.a + jB;
                            yuVar2 = this.m;
                            if (yuVar2 != null) {
                                jC = yuVar2.c(jC);
                            }
                            while (i4 < r6) {
                                opVar2.a(jC, 1, aVarRemoveFirst.b, this.y, null);
                            }
                        }
                        if (!this.C.b()) {
                            this.C = null;
                        }
                        this.s = 3;
                        i13 = 1;
                    }
                    if (i13 != 0) {
                        return 0;
                    }
                } else {
                    int size3 = this.g.size();
                    b bVarValueAt2 = null;
                    for (int i18 = 0; i18 < size3; i18++) {
                        py pyVar6 = this.g.valueAt(i18).b;
                        if (pyVar6.r && pyVar6.d < j3) {
                            j3 = pyVar6.d;
                            bVarValueAt2 = this.g.valueAt(i18);
                        }
                    }
                    if (bVarValueAt2 == null) {
                        this.s = 3;
                    } else {
                        int iC3 = (int) (j3 - ocVar.c());
                        if (iC3 < 0) {
                            throw new lk("Offset to encryption data was negative.");
                        }
                        ocVar2.b(iC3);
                        py pyVar7 = bVarValueAt2.b;
                        ocVar2.b(pyVar7.q.a, 0, pyVar7.p);
                        pyVar7.q.c(0);
                        pyVar7.r = false;
                    }
                }
            } else {
                int i19 = ((int) this.u) - this.v;
                yk ykVar = this.w;
                if (ykVar != null) {
                    ocVar2.b(ykVar.a, 8, i19);
                    pm.b bVar2 = new pm.b(this.t, this.w);
                    long jC5 = ocVar.c();
                    if (!this.p.isEmpty()) {
                        this.p.peek().a(bVar2);
                    } else {
                        if (bVar2.a == 1936286840) {
                            yk ykVar2 = bVar2.b;
                            ykVar2.c(8);
                            int iA5 = pm.a(ykVar2.o());
                            ykVar2.d(4);
                            long jM2 = ykVar2.m();
                            if (iA5 == 0) {
                                jW = ykVar2.m();
                                jW2 = ykVar2.m();
                            } else {
                                jW = ykVar2.w();
                                jW2 = ykVar2.w();
                            }
                            long j5 = jC5 + jW2;
                            long jB4 = yw.b(jW, 1000000L, jM2);
                            ykVar2.d(2);
                            int iH = ykVar2.h();
                            int[] iArr = new int[iH];
                            long[] jArr = new long[iH];
                            long[] jArr2 = new long[iH];
                            long[] jArr3 = new long[iH];
                            long jB5 = jB4;
                            int i20 = 0;
                            while (i20 < iH) {
                                int iO2 = ykVar2.o();
                                if ((iO2 & Integer.MIN_VALUE) != 0) {
                                    throw new lk("Unhandled indirect reference");
                                }
                                long jM3 = ykVar2.m();
                                iArr[i20] = iO2 & Integer.MAX_VALUE;
                                jArr[i20] = j5;
                                jArr3[i20] = jB5;
                                long j6 = jW + jM3;
                                int i21 = i20;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int i22 = iH;
                                int[] iArr2 = iArr;
                                jB5 = yw.b(j6, 1000000L, jM2);
                                jArr4[i21] = jB5 - jArr5[i21];
                                ykVar2.d(4);
                                j5 += (long) iArr2[i21];
                                jArr = jArr;
                                jArr2 = jArr4;
                                jArr3 = jArr5;
                                i20 = i21 + 1;
                                iArr = iArr2;
                                jW = j6;
                                iH = i22;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jB4), new nw(iArr, jArr, jArr2, jArr3));
                            this.B = ((Long) pairCreate.first).longValue();
                            this.H.a((on) pairCreate.second);
                            this.K = true;
                        } else if (bVar2.a == 1701671783) {
                            yk ykVar3 = bVar2.b;
                            op[] opVarArr = this.I;
                            if (opVarArr != null && opVarArr.length != 0) {
                                ykVar3.c(8);
                                int iA6 = pm.a(ykVar3.o());
                                if (iA6 == 0) {
                                    String str3 = (String) xu.b(ykVar3.x());
                                    String str4 = (String) xu.b(ykVar3.x());
                                    long jM4 = ykVar3.m();
                                    jB2 = yw.b(ykVar3.m(), 1000000L, jM4);
                                    long j7 = this.B;
                                    long j8 = j7 != C.TIME_UNSET ? j7 + jB2 : -9223372036854775807L;
                                    str = str3;
                                    jB3 = yw.b(ykVar3.m(), 1000L, jM4);
                                    jM = ykVar3.m();
                                    str2 = str4;
                                    jC2 = j8;
                                } else if (iA6 == 1) {
                                    long jM5 = ykVar3.m();
                                    jC2 = yw.b(ykVar3.w(), 1000000L, jM5);
                                    long jB6 = yw.b(ykVar3.m(), 1000L, jM5);
                                    long jM6 = ykVar3.m();
                                    str = (String) xu.b(ykVar3.x());
                                    jB2 = -9223372036854775807L;
                                    jB3 = jB6;
                                    jM = jM6;
                                    str2 = (String) xu.b(ykVar3.x());
                                } else {
                                    ye.c("FragmentedMp4Extractor", "Skipping unsupported emsg version: ".concat(String.valueOf(iA6)));
                                }
                                byte[] bArr2 = new byte[ykVar3.b()];
                                ykVar3.a(bArr2, 0, ykVar3.b());
                                yk ykVar4 = new yk(this.n.a(new sd(str, str2, jB3, jM, bArr2)));
                                int iB = ykVar4.b();
                                for (op opVar3 : this.I) {
                                    ykVar4.c(0);
                                    opVar3.a(ykVar4, iB);
                                }
                                if (jC2 == C.TIME_UNSET) {
                                    this.q.addLast(new a(jB2, iB));
                                    this.y += iB;
                                } else {
                                    yu yuVar3 = this.m;
                                    if (yuVar3 != null) {
                                        jC2 = yuVar3.c(jC2);
                                    }
                                    for (op opVar4 : this.I) {
                                        opVar4.a(jC2, 1, iB, 0, null);
                                    }
                                }
                            }
                        }
                        ocVar2 = ocVar;
                    }
                } else {
                    ocVar2.b(i19);
                }
                a(ocVar.c());
            }
        }
    }

    private void a() {
        this.s = 0;
        this.v = 0;
    }

    private void a(long j) throws lk {
        while (!this.p.isEmpty() && this.p.peek().b == j) {
            a(this.p.pop());
        }
        a();
    }

    private void a(pm.a aVar) throws lk {
        if (aVar.a == 1836019574) {
            b(aVar);
        } else if (aVar.a == 1836019558) {
            c(aVar);
        } else {
            if (this.p.isEmpty()) {
                return;
            }
            this.p.peek().a(aVar);
        }
    }

    private void b(pm.a aVar) throws lk {
        int i;
        int i2;
        int i3 = 0;
        xu.b(this.e == null, "Unexpected moov box.");
        nk nkVarA = a(aVar.c);
        pm.a aVarD = aVar.d(Atom.TYPE_mvex);
        SparseArray sparseArray = new SparseArray();
        int size = aVarD.c.size();
        long jB = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            pm.b bVar = aVarD.c.get(i4);
            if (bVar.a == 1953654136) {
                Pair<Integer, po> pairA = a(bVar.b);
                sparseArray.put(((Integer) pairA.first).intValue(), pairA.second);
            } else if (bVar.a == 1835362404) {
                jB = b(bVar.b);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.d.size();
        int i5 = 0;
        while (i5 < size2) {
            pm.a aVar2 = aVar.d.get(i5);
            if (aVar2.a == 1953653099) {
                i = i5;
                i2 = size2;
                pw pwVarA = pn.a(aVar2, aVar.c(Atom.TYPE_mvhd), jB, nkVarA, (this.d & 16) != 0, false);
                if (pwVarA != null) {
                    sparseArray2.put(pwVarA.a, pwVarA);
                }
            } else {
                i = i5;
                i2 = size2;
            }
            i5 = i + 1;
            size2 = i2;
        }
        int size3 = sparseArray2.size();
        if (this.g.size() == 0) {
            while (i3 < size3) {
                pw pwVar = (pw) sparseArray2.valueAt(i3);
                b bVar2 = new b(this.H.a(i3));
                bVar2.a(pwVar, a((SparseArray<po>) sparseArray, pwVar.a));
                this.g.put(pwVar.a, bVar2);
                this.A = Math.max(this.A, pwVar.e);
                i3++;
            }
            b();
            this.H.a();
            return;
        }
        xu.b(this.g.size() == size3);
        while (i3 < size3) {
            pw pwVar2 = (pw) sparseArray2.valueAt(i3);
            this.g.get(pwVar2.a).a(pwVar2, a((SparseArray<po>) sparseArray, pwVar2.a));
            i3++;
        }
    }

    private static po a(SparseArray<po> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (po) xu.b(sparseArray.get(i));
    }

    private void c(pm.a aVar) throws lk {
        a(aVar, this.g, this.d, this.k);
        nk nkVarA = a(aVar.c);
        if (nkVarA != null) {
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                this.g.valueAt(i).a(nkVarA);
            }
        }
        if (this.z != C.TIME_UNSET) {
            int size2 = this.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.g.valueAt(i2).a(this.z);
            }
            this.z = C.TIME_UNSET;
        }
    }

    private void b() {
        int i;
        if (this.I == null) {
            op[] opVarArr = new op[2];
            this.I = opVarArr;
            op opVar = this.r;
            if (opVar != null) {
                opVarArr[0] = opVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.d & 4) != 0) {
                this.I[i] = this.H.a(this.g.size());
                i++;
            }
            op[] opVarArr2 = (op[]) Arrays.copyOf(this.I, i);
            this.I = opVarArr2;
            for (op opVar2 : opVarArr2) {
                opVar2.a(c);
            }
        }
        if (this.J == null) {
            this.J = new op[this.f.size()];
            for (int i2 = 0; i2 < this.J.length; i2++) {
                op opVarA = this.H.a(this.g.size() + 1 + i2);
                opVarA.a(this.f.get(i2));
                this.J[i2] = opVarA;
            }
        }
    }

    private static Pair<Integer, po> a(yk ykVar) {
        ykVar.c(12);
        return Pair.create(Integer.valueOf(ykVar.o()), new po(ykVar.o() - 1, ykVar.o(), ykVar.o(), ykVar.o()));
    }

    private static long b(yk ykVar) {
        ykVar.c(8);
        return pm.a(ykVar.o()) == 0 ? ykVar.m() : ykVar.w();
    }

    private static void a(pm.a aVar, SparseArray<b> sparseArray, int i, byte[] bArr) throws lk {
        int size = aVar.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            pm.a aVar2 = aVar.d.get(i2);
            if (aVar2.a == 1953653094) {
                b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    private static void b(pm.a aVar, SparseArray<b> sparseArray, int i, byte[] bArr) throws lk {
        b bVarA = a(aVar.c(Atom.TYPE_tfhd).b, sparseArray);
        if (bVarA == null) {
            return;
        }
        py pyVar = bVarA.b;
        long jC = pyVar.s;
        bVarA.a();
        if (aVar.c(Atom.TYPE_tfdt) != null && (i & 2) == 0) {
            jC = c(aVar.c(Atom.TYPE_tfdt).b);
        }
        a(aVar, bVarA, jC, i);
        px pxVarA = bVarA.d.a(pyVar.a.a);
        pm.b bVarC = aVar.c(Atom.TYPE_saiz);
        if (bVarC != null) {
            a(pxVarA, bVarC.b, pyVar);
        }
        pm.b bVarC2 = aVar.c(Atom.TYPE_saio);
        if (bVarC2 != null) {
            a(bVarC2.b, pyVar);
        }
        pm.b bVarC3 = aVar.c(Atom.TYPE_senc);
        if (bVarC3 != null) {
            a(bVarC3.b, 0, pyVar);
        }
        pm.b bVarC4 = aVar.c(Atom.TYPE_sbgp);
        pm.b bVarC5 = aVar.c(Atom.TYPE_sgpd);
        if (bVarC4 != null && bVarC5 != null) {
            a(bVarC4.b, bVarC5.b, pxVarA != null ? pxVarA.b : null, pyVar);
        }
        int size = aVar.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            pm.b bVar = aVar.c.get(i2);
            if (bVar.a == 1970628964) {
                a(bVar.b, pyVar, bArr);
            }
        }
    }

    private static void a(pm.a aVar, b bVar, long j, int i) throws lk {
        List<pm.b> list = aVar.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            pm.b bVar2 = list.get(i4);
            if (bVar2.a == 1953658222) {
                yk ykVar = bVar2.b;
                ykVar.c(12);
                int iU = ykVar.u();
                if (iU > 0) {
                    i3 += iU;
                    i2++;
                }
            }
        }
        bVar.h = 0;
        bVar.g = 0;
        bVar.f = 0;
        bVar.b.a(i2, i3);
        int i5 = 0;
        int iA = 0;
        for (int i6 = 0; i6 < size; i6++) {
            pm.b bVar3 = list.get(i6);
            if (bVar3.a == 1953658222) {
                iA = a(bVar, i5, j, i, bVar3.b, iA);
                i5++;
            }
        }
    }

    private static void a(px pxVar, yk ykVar, py pyVar) throws lk {
        int i;
        int i2 = pxVar.d;
        ykVar.c(8);
        if ((ykVar.o() & ViewCompat.MEASURED_SIZE_MASK & 1) == 1) {
            ykVar.d(8);
        }
        int iG = ykVar.g();
        int iU = ykVar.u();
        if (iU != pyVar.f) {
            throw new lk("Length mismatch: " + iU + ", " + pyVar.f);
        }
        if (iG == 0) {
            boolean[] zArr = pyVar.n;
            i = 0;
            for (int i3 = 0; i3 < iU; i3++) {
                int iG2 = ykVar.g();
                i += iG2;
                zArr[i3] = iG2 > i2;
            }
        } else {
            i = (iG * iU) + 0;
            Arrays.fill(pyVar.n, 0, iU, iG > i2);
        }
        pyVar.a(i);
    }

    private static void a(yk ykVar, py pyVar) throws lk {
        ykVar.c(8);
        int iO = ykVar.o();
        if ((16777215 & iO & 1) == 1) {
            ykVar.d(8);
        }
        int iU = ykVar.u();
        if (iU != 1) {
            throw new lk("Unexpected saio entry count: ".concat(String.valueOf(iU)));
        }
        pyVar.d += pm.a(iO) == 0 ? ykVar.m() : ykVar.w();
    }

    private static b a(yk ykVar, SparseArray<b> sparseArray) {
        ykVar.c(8);
        int iO = ykVar.o() & ViewCompat.MEASURED_SIZE_MASK;
        b bVarB = b(sparseArray, ykVar.o());
        if (bVarB == null) {
            return null;
        }
        if ((iO & 1) != 0) {
            long jW = ykVar.w();
            bVarB.b.c = jW;
            bVarB.b.d = jW;
        }
        po poVar = bVarB.e;
        bVarB.b.a = new po((iO & 2) != 0 ? ykVar.o() - 1 : poVar.a, (iO & 8) != 0 ? ykVar.o() : poVar.b, (iO & 16) != 0 ? ykVar.o() : poVar.c, (iO & 32) != 0 ? ykVar.o() : poVar.d);
        return bVarB;
    }

    private static b b(SparseArray<b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    private static long c(yk ykVar) {
        ykVar.c(8);
        return pm.a(ykVar.o()) == 1 ? ykVar.w() : ykVar.m();
    }

    private static int a(b bVar, int i, long j, int i2, yk ykVar, int i3) throws lk {
        int iO;
        ykVar.c(8);
        int iO2 = ykVar.o() & ViewCompat.MEASURED_SIZE_MASK;
        pw pwVar = bVar.d;
        py pyVar = bVar.b;
        po poVar = pyVar.a;
        pyVar.h[i] = ykVar.u();
        pyVar.g[i] = pyVar.c;
        if ((iO2 & 1) != 0) {
            long[] jArr = pyVar.g;
            jArr[i] = jArr[i] + ((long) ykVar.o());
        }
        boolean z = (iO2 & 4) != 0;
        int iO3 = poVar.d;
        if (z) {
            iO3 = ykVar.o();
        }
        boolean z2 = (iO2 & 256) != 0;
        boolean z3 = (iO2 & 512) != 0;
        boolean z4 = (iO2 & 1024) != 0;
        boolean z5 = (iO2 & 2048) != 0;
        long jB = 0;
        if (pwVar.h != null && pwVar.h.length == 1 && pwVar.h[0] == 0) {
            jB = yw.b(pwVar.i[0], 1000000L, pwVar.c);
        }
        int[] iArr = pyVar.i;
        int[] iArr2 = pyVar.j;
        long[] jArr2 = pyVar.k;
        boolean[] zArr = pyVar.l;
        int i4 = iO3;
        boolean z6 = pwVar.b == 2 && (i2 & 1) != 0;
        int i5 = i3 + pyVar.h[i];
        long j2 = pwVar.c;
        long j3 = jB;
        long j4 = i > 0 ? pyVar.s : j;
        int i6 = i3;
        while (i6 < i5) {
            int iA = a(z2 ? ykVar.o() : poVar.b);
            int iA2 = a(z3 ? ykVar.o() : poVar.c);
            if (i6 == 0 && z) {
                iO = i4;
            } else {
                iO = z4 ? ykVar.o() : poVar.d;
            }
            if (z5) {
                iArr2[i6] = (int) ((((long) ykVar.o()) * 1000000) / j2);
            } else {
                iArr2[i6] = 0;
            }
            jArr2[i6] = yw.b(j4, 1000000L, j2) - j3;
            iArr[i6] = iA2;
            zArr[i6] = ((iO >> 16) & 1) == 0 && (!z6 || i6 == 0);
            i6++;
            j4 += (long) iA;
            j2 = j2;
            z2 = z2;
            z = z;
            z5 = z5;
            z3 = z3;
            z4 = z4;
        }
        pyVar.s = j4;
        return i5;
    }

    private static int a(int i) throws lk {
        if (i >= 0) {
            return i;
        }
        throw new lk("Unexpected negtive value: ".concat(String.valueOf(i)));
    }

    private static void a(yk ykVar, py pyVar, byte[] bArr) throws lk {
        ykVar.c(8);
        ykVar.a(bArr, 0, 16);
        if (Arrays.equals(bArr, b)) {
            a(ykVar, 16, pyVar);
        }
    }

    private static void a(yk ykVar, int i, py pyVar) throws lk {
        ykVar.c(i + 8);
        int iO = ykVar.o() & ViewCompat.MEASURED_SIZE_MASK;
        if ((iO & 1) != 0) {
            throw new lk("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iO & 2) != 0;
        int iU = ykVar.u();
        if (iU != pyVar.f) {
            throw new lk("Length mismatch: " + iU + ", " + pyVar.f);
        }
        Arrays.fill(pyVar.n, 0, iU, z);
        pyVar.a(ykVar.b());
        pyVar.a(ykVar);
    }

    private static void a(yk ykVar, yk ykVar2, String str, py pyVar) throws lk {
        byte[] bArr;
        ykVar.c(8);
        int iO = ykVar.o();
        if (ykVar.o() != 1936025959) {
            return;
        }
        if (pm.a(iO) == 1) {
            ykVar.d(4);
        }
        if (ykVar.o() != 1) {
            throw new lk("Entry count in sbgp != 1 (unsupported).");
        }
        ykVar2.c(8);
        int iO2 = ykVar2.o();
        if (ykVar2.o() != 1936025959) {
            return;
        }
        int iA = pm.a(iO2);
        if (iA == 1) {
            if (ykVar2.m() == 0) {
                throw new lk("Variable length description in sgpd found (unsupported)");
            }
        } else if (iA >= 2) {
            ykVar2.d(4);
        }
        if (ykVar2.m() != 1) {
            throw new lk("Entry count in sgpd != 1 (unsupported).");
        }
        ykVar2.d(1);
        int iG = ykVar2.g();
        int i = (iG & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        int i2 = iG & 15;
        if (ykVar2.g() == 1) {
            int iG2 = ykVar2.g();
            byte[] bArr2 = new byte[16];
            ykVar2.a(bArr2, 0, 16);
            if (iG2 == 0) {
                int iG3 = ykVar2.g();
                byte[] bArr3 = new byte[iG3];
                ykVar2.a(bArr3, 0, iG3);
                bArr = bArr3;
            } else {
                bArr = null;
            }
            pyVar.m = true;
            pyVar.o = new px(true, str, iG2, bArr2, i, i2, bArr);
        }
    }

    private static nk a(List<pm.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            pm.b bVar = list.get(i);
            if (bVar.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.b.a;
                UUID uuidA = pu.a(bArr);
                if (uuidA == null) {
                    ye.c("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new nk.a(uuidA, MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new nk(arrayList);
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
        public final op a;
        public pw d;
        public po e;
        public int f;
        public int g;
        public int h;
        public int i;
        public final py b = new py();
        public final yk c = new yk();
        private final yk j = new yk(1);
        private final yk k = new yk();

        public b(op opVar) {
            this.a = opVar;
        }

        public final void a(pw pwVar, po poVar) {
            this.d = (pw) xu.b(pwVar);
            this.e = (po) xu.b(poVar);
            this.a.a(pwVar.f);
            a();
        }

        public final void a(nk nkVar) {
            px pxVarA = this.d.a(this.b.a.a);
            this.a.a(this.d.f.a(nkVar.a(pxVarA != null ? pxVarA.b : null)));
        }

        public final void a() {
            this.b.a();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
        }

        public final void a(long j) {
            for (int i = this.f; i < this.b.f && this.b.b(i) < j; i++) {
                if (this.b.l[i]) {
                    this.i = i;
                }
            }
        }

        public final boolean b() {
            this.f++;
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public final int a(int i, int i2) {
            yk ykVar;
            int length;
            px pxVarC = c();
            if (pxVarC == null) {
                return 0;
            }
            if (pxVarC.d != 0) {
                ykVar = this.b.q;
                length = pxVarC.d;
            } else {
                byte[] bArr = pxVarC.e;
                this.k.a(bArr, bArr.length);
                ykVar = this.k;
                length = bArr.length;
            }
            boolean zC = this.b.c(this.f);
            boolean z = zC || i2 != 0;
            this.j.a[0] = (byte) ((z ? 128 : 0) | length);
            this.j.c(0);
            this.a.a(this.j, 1);
            this.a.a(ykVar, length);
            if (!z) {
                return length + 1;
            }
            if (!zC) {
                this.c.a(8);
                this.c.a[0] = 0;
                this.c.a[1] = 1;
                this.c.a[2] = (byte) ((i2 >> 8) & 255);
                this.c.a[3] = (byte) (i2 & 255);
                this.c.a[4] = (byte) ((i >> 24) & 255);
                this.c.a[5] = (byte) ((i >> 16) & 255);
                this.c.a[6] = (byte) ((i >> 8) & 255);
                this.c.a[7] = (byte) (i & 255);
                this.a.a(this.c, 8);
                return length + 1 + 8;
            }
            yk ykVar2 = this.b.q;
            int iH = ykVar2.h();
            ykVar2.d(-2);
            int i3 = (iH * 6) + 2;
            if (i2 != 0) {
                this.c.a(i3);
                this.c.a(ykVar2.a, 0, i3);
                ykVar2.d(i3);
                int i4 = (((this.c.a[2] & 255) << 8) | (this.c.a[3] & 255)) + i2;
                this.c.a[2] = (byte) ((i4 >> 8) & 255);
                this.c.a[3] = (byte) (i4 & 255);
                ykVar2 = this.c;
            }
            this.a.a(ykVar2, i3);
            return length + 1 + i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public px c() {
            px pxVarA = this.b.o != null ? this.b.o : this.d.a(this.b.a.a);
            if (pxVarA == null || !pxVarA.a) {
                return null;
            }
            return pxVarA;
        }

        static /* synthetic */ void a(b bVar) {
            px pxVarC = bVar.c();
            if (pxVarC != null) {
                yk ykVar = bVar.b.q;
                if (pxVarC.d != 0) {
                    ykVar.d(pxVarC.d);
                }
                if (bVar.b.c(bVar.f)) {
                    ykVar.d(ykVar.h() * 6);
                }
            }
        }
    }
}
