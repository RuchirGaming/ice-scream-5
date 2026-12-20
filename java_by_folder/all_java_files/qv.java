package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qv implements qs {
    private final rg a;
    private String b;
    private op c;
    private a d;
    private boolean e;
    private long l;
    private long m;
    private final boolean[] f = new boolean[3];
    private final qz g = new qz(32);
    private final qz h = new qz(33);
    private final qz i = new qz(34);
    private final qz j = new qz(39);
    private final qz k = new qz(40);
    private final yk n = new yk();

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qv(rg rgVar) {
        this.a = rgVar;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        yi.a(this.f);
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
        this.k.a();
        this.d.a();
        this.l = 0L;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.b = dVar.c();
        op opVarA = odVar.a(dVar.b());
        this.c = opVarA;
        this.d = new a(opVarA);
        this.a.a(odVar, dVar);
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.m = j;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x02ad  */
    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        int i;
        float f;
        while (ykVar.b() > 0) {
            int iD = ykVar.d();
            int iC = ykVar.c();
            byte[] bArr = ykVar.a;
            this.l += (long) ykVar.b();
            this.c.a(ykVar, ykVar.b());
            while (iD < iC) {
                int iA = yi.a(bArr, iD, iC, this.f);
                if (iA == iC) {
                    a(bArr, iD, iC);
                    return;
                }
                int iC2 = yi.c(bArr, iA);
                int i2 = iA - iD;
                if (i2 > 0) {
                    a(bArr, iD, iA);
                }
                int i3 = iC - iA;
                long j = this.l - ((long) i3);
                int i4 = i2 < 0 ? -i2 : 0;
                long j2 = this.m;
                this.d.a(j, i3, this.e);
                if (!this.e) {
                    this.g.b(i4);
                    this.h.b(i4);
                    this.i.b(i4);
                    if (this.g.b() && this.h.b() && this.i.b()) {
                        op opVar = this.c;
                        String str = this.b;
                        qz qzVar = this.g;
                        qz qzVar2 = this.h;
                        qz qzVar3 = this.i;
                        byte[] bArr2 = new byte[qzVar.b + qzVar2.b + qzVar3.b];
                        System.arraycopy(qzVar.a, 0, bArr2, 0, qzVar.b);
                        System.arraycopy(qzVar2.a, 0, bArr2, qzVar.b, qzVar2.b);
                        System.arraycopy(qzVar3.a, 0, bArr2, qzVar.b + qzVar2.b, qzVar3.b);
                        yl ylVar = new yl(qzVar2.a, 0, qzVar2.b);
                        ylVar.a(44);
                        int iC3 = ylVar.c(3);
                        ylVar.a();
                        ylVar.a(88);
                        ylVar.a(8);
                        int i5 = 0;
                        for (int i6 = 0; i6 < iC3; i6++) {
                            if (ylVar.b()) {
                                i5 += 89;
                            }
                            if (ylVar.b()) {
                                i5 += 8;
                            }
                        }
                        ylVar.a(i5);
                        if (iC3 > 0) {
                            ylVar.a((8 - iC3) * 2);
                        }
                        ylVar.d();
                        int iD2 = ylVar.d();
                        if (iD2 == 3) {
                            ylVar.a();
                        }
                        int iD3 = ylVar.d();
                        int iD4 = ylVar.d();
                        if (ylVar.b()) {
                            int iD5 = ylVar.d();
                            int iD6 = ylVar.d();
                            int iD7 = ylVar.d();
                            int iD8 = ylVar.d();
                            iD3 -= ((iD2 == 1 || iD2 == 2) ? 2 : 1) * (iD5 + iD6);
                            iD4 -= (iD2 == 1 ? 2 : 1) * (iD7 + iD8);
                        }
                        int i7 = iD3;
                        int i8 = iD4;
                        ylVar.d();
                        ylVar.d();
                        int iD9 = ylVar.d();
                        for (int i9 = ylVar.b() ? 0 : iC3; i9 <= iC3; i9++) {
                            ylVar.d();
                            ylVar.d();
                            ylVar.d();
                        }
                        ylVar.d();
                        ylVar.d();
                        ylVar.d();
                        ylVar.d();
                        ylVar.d();
                        ylVar.d();
                        if (ylVar.b() && ylVar.b()) {
                            int i10 = 0;
                            for (int i11 = 4; i10 < i11; i11 = 4) {
                                for (int i12 = 0; i12 < 6; i12 += i10 == 3 ? 3 : 1) {
                                    if (!ylVar.b()) {
                                        ylVar.d();
                                    } else {
                                        int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                                        if (i10 > 1) {
                                            ylVar.e();
                                        }
                                        for (int i13 = 0; i13 < iMin; i13++) {
                                            ylVar.e();
                                        }
                                    }
                                }
                                i10++;
                            }
                        }
                        ylVar.a(2);
                        if (ylVar.b()) {
                            ylVar.a(8);
                            ylVar.d();
                            ylVar.d();
                            ylVar.a();
                        }
                        int i14 = 0;
                        boolean zB = false;
                        int i15 = 0;
                        for (int iD10 = ylVar.d(); i14 < iD10; iD10 = iD10) {
                            if (i14 != 0) {
                                zB = ylVar.b();
                            }
                            if (zB) {
                                ylVar.a();
                                ylVar.d();
                                for (int i16 = 0; i16 <= i15; i16++) {
                                    if (ylVar.b()) {
                                        ylVar.a();
                                    }
                                }
                            } else {
                                int iD11 = ylVar.d();
                                int iD12 = ylVar.d();
                                int i17 = iD11 + iD12;
                                for (int i18 = 0; i18 < iD11; i18++) {
                                    ylVar.d();
                                    ylVar.a();
                                }
                                for (int i19 = 0; i19 < iD12; i19++) {
                                    ylVar.d();
                                    ylVar.a();
                                }
                                i15 = i17;
                            }
                            i14++;
                        }
                        if (ylVar.b()) {
                            for (int i20 = 0; i20 < ylVar.d(); i20++) {
                                ylVar.a(iD9 + 4 + 1);
                            }
                        }
                        ylVar.a(2);
                        float f2 = 1.0f;
                        if (ylVar.b() && ylVar.b()) {
                            int iC4 = ylVar.c(8);
                            if (iC4 == 255) {
                                int iC5 = ylVar.c(16);
                                int iC6 = ylVar.c(16);
                                if (iC5 != 0 && iC6 != 0) {
                                    f2 = iC5 / iC6;
                                }
                                f = f2;
                            } else if (iC4 < yi.b.length) {
                                f = yi.b[iC4];
                            } else {
                                ye.c("H265Reader", "Unexpected aspect_ratio_idc value: ".concat(String.valueOf(iC4)));
                                f = 1.0f;
                            }
                        } else {
                            f = 1.0f;
                        }
                        opVar.a(le.a(str, MimeTypes.VIDEO_H265, null, i7, i8, Collections.singletonList(bArr2), f));
                        this.e = true;
                    }
                }
                if (this.j.b(i4)) {
                    this.n.a(this.j.a, yi.a(this.j.a, this.j.b));
                    this.n.d(5);
                    this.a.a(j2, this.n);
                }
                if (this.k.b(i4)) {
                    this.n.a(this.k.a, yi.a(this.k.a, this.k.b));
                    this.n.d(5);
                    this.a.a(j2, this.n);
                }
                this.d.a(j, i3, iC2, this.m, this.e);
                if (this.e) {
                    i = iC2;
                } else {
                    i = iC2;
                    this.g.a(i);
                    this.h.a(i);
                    this.i.a(i);
                }
                this.j.a(i);
                this.k.a(i);
                iD = iA + 3;
                iC = iC;
                bArr = bArr;
            }
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        this.d.a(bArr, i, i2);
        if (!this.e) {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private static final class a {
        private final op a;
        private long b;
        private boolean c;
        private int d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private long k;
        private long l;
        private boolean m;

        public a(op opVar) {
            this.a = opVar;
        }

        public final void a() {
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public final void a(long j, int i, int i2, long j2, boolean z) {
            this.g = false;
            this.h = false;
            this.e = j2;
            this.d = 0;
            this.b = j;
            if (!(i2 < 32 || i2 == 40)) {
                if (this.i && !this.j) {
                    if (z) {
                        a(i);
                    }
                    this.i = false;
                }
                if ((32 <= i2 && i2 <= 35) || i2 == 39) {
                    this.h = !this.j;
                    this.j = true;
                }
            }
            boolean z2 = i2 >= 16 && i2 <= 21;
            this.c = z2;
            this.f = z2 || i2 <= 9;
        }

        public final void a(byte[] bArr, int i, int i2) {
            if (this.f) {
                int i3 = this.d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.g = (bArr[i4] & 128) != 0;
                    this.f = false;
                } else {
                    this.d = i3 + (i2 - i);
                }
            }
        }

        public final void a(long j, int i, boolean z) {
            if (this.j && this.g) {
                this.m = this.c;
                this.j = false;
            } else if (this.h || this.g) {
                if (z && this.i) {
                    a(i + ((int) (j - this.b)));
                }
                this.k = this.b;
                this.l = this.e;
                this.m = this.c;
                this.i = true;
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
        private void a(int i) {
            boolean z = this.m;
            this.a.a(this.l, z ? 1 : 0, (int) (this.b - this.k), i, null);
        }
    }
}
