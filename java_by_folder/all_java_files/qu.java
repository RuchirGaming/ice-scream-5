package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qu implements qs {
    private final rg a;
    private final boolean b;
    private final boolean c;
    private long g;
    private String i;
    private op j;
    private a k;
    private boolean l;
    private long m;
    private boolean n;
    private final boolean[] h = new boolean[3];
    private final qz d = new qz(7);
    private final qz e = new qz(8);
    private final qz f = new qz(6);
    private final yk o = new yk();

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qu(rg rgVar, boolean z, boolean z2) {
        this.a = rgVar;
        this.b = z;
        this.c = z2;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        yi.a(this.h);
        this.d.a();
        this.e.a();
        this.f.a();
        this.k.b();
        this.g = 0L;
        this.n = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.i = dVar.c();
        op opVarA = odVar.a(dVar.b());
        this.j = opVarA;
        this.k = new a(opVarA, this.b, this.c);
        this.a.a(odVar, dVar);
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        int iD = ykVar.d();
        int iC = ykVar.c();
        byte[] bArr2 = ykVar.a;
        this.g += (long) ykVar.b();
        this.j.a(ykVar, ykVar.b());
        while (true) {
            int iA = yi.a(bArr2, iD, iC, this.h);
            if (iA == iC) {
                a(bArr2, iD, iC);
                return;
            }
            int iB = yi.b(bArr2, iA);
            int i5 = iA - iD;
            if (i5 > 0) {
                a(bArr2, iD, iA);
            }
            int i6 = iC - iA;
            long j = this.g - ((long) i6);
            int i7 = i5 < 0 ? -i5 : 0;
            long j2 = this.m;
            if (!this.l || this.k.a()) {
                this.d.b(i7);
                this.e.b(i7);
                if (!this.l) {
                    if (this.d.b() && this.e.b()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Arrays.copyOf(this.d.a, this.d.b));
                        arrayList.add(Arrays.copyOf(this.e.a, this.e.b));
                        yi.b bVarA = yi.a(this.d.a, 3, this.d.b);
                        yi.a aVarD = yi.d(this.e.a, this.e.b);
                        i2 = iC;
                        bArr = bArr2;
                        i = iA;
                        i3 = iB;
                        this.j.a(le.a(this.i, MimeTypes.VIDEO_H264, xx.b(bVarA.a, bVarA.b, bVarA.c), bVarA.e, bVarA.f, arrayList, bVarA.g));
                        this.l = true;
                        this.k.a(bVarA);
                        this.k.a(aVarD);
                        this.d.a();
                        this.e.a();
                    } else {
                        i = iA;
                        i2 = iC;
                        bArr = bArr2;
                        i3 = iB;
                    }
                } else {
                    i = iA;
                    i2 = iC;
                    bArr = bArr2;
                    i3 = iB;
                    if (this.d.b()) {
                        this.k.a(yi.a(this.d.a, 3, this.d.b));
                        this.d.a();
                    } else if (this.e.b()) {
                        this.k.a(yi.d(this.e.a, this.e.b));
                        this.e.a();
                    }
                }
            } else {
                i = iA;
                i2 = iC;
                bArr = bArr2;
                i3 = iB;
            }
            if (this.f.b(i7)) {
                this.o.a(this.f.a, yi.a(this.f.a, this.f.b));
                this.o.c(4);
                this.a.a(j2, this.o);
            }
            if (this.k.a(j, i6, this.l, this.n)) {
                this.n = false;
            }
            long j3 = this.m;
            if (!this.l || this.k.a()) {
                i4 = i3;
                this.d.a(i4);
                this.e.a(i4);
            } else {
                i4 = i3;
            }
            this.f.a(i4);
            this.k.a(j, i4, j3);
            iD = i + 3;
            iC = i2;
            bArr2 = bArr;
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.a()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private static final class a {
        private final op a;
        private final boolean b;
        private final boolean c;
        private final SparseArray<yi.b> d = new SparseArray<>();
        private final SparseArray<yi.a> e = new SparseArray<>();
        private final yl f;
        private byte[] g;
        private int h;
        private int i;
        private long j;
        private boolean k;
        private long l;
        private C0203a m;
        private C0203a n;
        private boolean o;
        private long p;
        private long q;
        private boolean r;

        public a(op opVar, boolean z, boolean z2) {
            this.a = opVar;
            this.b = z;
            this.c = z2;
            byte b = 0;
            this.m = new C0203a(b);
            this.n = new C0203a(b);
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new yl(bArr, 0, 0);
            b();
        }

        public final boolean a() {
            return this.c;
        }

        public final void a(yi.b bVar) {
            this.d.append(bVar.d, bVar);
        }

        public final void a(yi.a aVar) {
            this.e.append(aVar.a, aVar);
        }

        public final void b() {
            this.k = false;
            this.o = false;
            this.n.a();
        }

        public final void a(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.b || i != 1) {
                if (!this.c) {
                    return;
                }
                int i2 = this.i;
                if (i2 != 5 && i2 != 1 && i2 != 2) {
                    return;
                }
            }
            C0203a c0203a = this.m;
            this.m = this.n;
            this.n = c0203a;
            c0203a.a();
            this.h = 0;
            this.k = true;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:54:0x0102  */
        /* JADX WARN: Code duplicated, block: B:56:0x0106  */
        /* JADX WARN: Code duplicated, block: B:58:0x010e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:59:0x010f  */
        /* JADX WARN: Code duplicated, block: B:60:0x0118  */
        /* JADX WARN: Code duplicated, block: B:63:0x011e  */
        /* JADX WARN: Code duplicated, block: B:65:0x0128 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x0129  */
        /* JADX WARN: Code duplicated, block: B:74:0x014e  */
        public final void a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean zB;
            boolean z3;
            int iD;
            int i3;
            int i4;
            int iE;
            int iE2;
            int iC;
            if (this.k) {
                int i5 = i2 - i;
                byte[] bArr2 = this.g;
                int length = bArr2.length;
                int i6 = this.h;
                if (length < i6 + i5) {
                    this.g = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i5);
                int i7 = this.h + i5;
                this.h = i7;
                this.f.a(this.g, 0, i7);
                if (this.f.b(8)) {
                    this.f.a();
                    int iC2 = this.f.c(2);
                    this.f.a(5);
                    if (this.f.c()) {
                        this.f.d();
                        if (this.f.c()) {
                            int iD2 = this.f.d();
                            if (!this.c) {
                                this.k = false;
                                this.n.a(iD2);
                                return;
                            }
                            if (this.f.c()) {
                                int iD3 = this.f.d();
                                if (this.e.indexOfKey(iD3) < 0) {
                                    this.k = false;
                                    return;
                                }
                                yi.a aVar = this.e.get(iD3);
                                yi.b bVar = this.d.get(aVar.b);
                                if (bVar.h) {
                                    if (!this.f.b(2)) {
                                        return;
                                    } else {
                                        this.f.a(2);
                                    }
                                }
                                if (this.f.b(bVar.j)) {
                                    int iC3 = this.f.c(bVar.j);
                                    if (!bVar.i) {
                                        if (this.f.b(1)) {
                                            boolean zB2 = this.f.b();
                                            if (!zB2) {
                                                z = zB2;
                                            } else {
                                                if (!this.f.b(1)) {
                                                    return;
                                                }
                                                z = zB2;
                                                zB = this.f.b();
                                                z2 = true;
                                            }
                                            if (this.i == 5) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                iD = 0;
                                            } else if (!this.f.c()) {
                                                return;
                                            } else {
                                                iD = this.f.d();
                                            }
                                            if (bVar.k == 0) {
                                                if (this.f.b(bVar.l)) {
                                                    iC = this.f.c(bVar.l);
                                                    if (aVar.c || z) {
                                                        i3 = iC;
                                                    } else {
                                                        if (!this.f.c()) {
                                                            return;
                                                        }
                                                        iE = this.f.e();
                                                        i3 = iC;
                                                    }
                                                    i4 = 0;
                                                    iE2 = 0;
                                                    this.n.a(bVar, iC2, iD2, iC3, iD3, z, z2, zB, z3, iD, i3, iE, i4, iE2);
                                                    this.k = false;
                                                }
                                                return;
                                            }
                                            if (bVar.k == 1 || bVar.m) {
                                                i3 = 0;
                                            } else {
                                                if (!this.f.c()) {
                                                    return;
                                                }
                                                int iE3 = this.f.e();
                                                if (!aVar.c || z) {
                                                    i4 = iE3;
                                                    i3 = 0;
                                                    iE = 0;
                                                    iE2 = 0;
                                                } else {
                                                    if (!this.f.c()) {
                                                        return;
                                                    }
                                                    iE2 = this.f.e();
                                                    i4 = iE3;
                                                    i3 = 0;
                                                    iE = 0;
                                                }
                                            }
                                            this.n.a(bVar, iC2, iD2, iC3, iD3, z, z2, zB, z3, iD, i3, iE, i4, iE2);
                                            this.k = false;
                                            iE = 0;
                                            i4 = 0;
                                            iE2 = 0;
                                            this.n.a(bVar, iC2, iD2, iC3, iD3, z, z2, zB, z3, iD, i3, iE, i4, iE2);
                                            this.k = false;
                                        }
                                        return;
                                    }
                                    z = false;
                                    z2 = false;
                                    zB = false;
                                    if (this.i == 5) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        iD = 0;
                                    } else if (!this.f.c()) {
                                        return;
                                    } else {
                                        iD = this.f.d();
                                    }
                                    if (bVar.k == 0) {
                                        if (this.f.b(bVar.l)) {
                                            return;
                                        }
                                        iC = this.f.c(bVar.l);
                                        if (aVar.c) {
                                        }
                                        i3 = iC;
                                    } else {
                                        if (bVar.k == 1) {
                                        }
                                        i3 = 0;
                                    }
                                    iE = 0;
                                    i4 = 0;
                                    iE2 = 0;
                                    this.n.a(bVar, iC2, iD2, iC3, iD3, z, z2, zB, z3, iD, i3, iE, i4, iE2);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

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
        public final boolean a(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.i == 9 || (this.c && C0203a.a(this.n, this.m))) {
                if (z && this.o) {
                    long j2 = this.j;
                    boolean z4 = this.r;
                    this.a.a(this.q, z4 ? 1 : 0, (int) (j2 - this.p), i + ((int) (j - j2)), null);
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            boolean zB = this.b ? this.n.b() : z2;
            boolean z5 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (zB && i2 == 1)) {
                z3 = true;
            }
            boolean z6 = z5 | z3;
            this.r = z6;
            return z6;
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qu$a$a, reason: collision with other inner class name */
        private static final class C0203a {
            private boolean a;
            private boolean b;
            private yi.b c;
            private int d;
            private int e;
            private int f;
            private int g;
            private boolean h;
            private boolean i;
            private boolean j;
            private boolean k;
            private int l;
            private int m;
            private int n;
            private int o;
            private int p;

            private C0203a() {
            }

            /* synthetic */ C0203a(byte b) {
                this();
            }

            public final void a() {
                this.b = false;
                this.a = false;
            }

            public final void a(int i) {
                this.e = i;
                this.b = true;
            }

            public final void a(yi.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.c = bVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z4;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.a = true;
                this.b = true;
            }

            public final boolean b() {
                if (!this.b) {
                    return false;
                }
                int i = this.e;
                return i == 7 || i == 2;
            }

            static /* synthetic */ boolean a(C0203a c0203a, C0203a c0203a2) {
                int i;
                int i2;
                boolean z;
                boolean z2;
                if (c0203a.a) {
                    return (c0203a2.a && c0203a.f == c0203a2.f && c0203a.g == c0203a2.g && c0203a.h == c0203a2.h && (!c0203a.i || !c0203a2.i || c0203a.j == c0203a2.j) && (((i = c0203a.d) == (i2 = c0203a2.d) || (i != 0 && i2 != 0)) && ((c0203a.c.k != 0 || c0203a2.c.k != 0 || (c0203a.m == c0203a2.m && c0203a.n == c0203a2.n)) && ((c0203a.c.k != 1 || c0203a2.c.k != 1 || (c0203a.o == c0203a2.o && c0203a.p == c0203a2.p)) && (z = c0203a.k) == (z2 = c0203a2.k) && (!z || !z2 || c0203a.l == c0203a2.l))))) ? false : true;
                }
                return false;
            }
        }
    }
}
