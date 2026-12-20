package com.fyber.inneractive.sdk.player.c.d.f;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class k implements h {
    private final s a;
    private String b;
    private com.fyber.inneractive.sdk.player.c.d.n c;
    private a d;
    private boolean e;
    private long l;
    private long m;
    private final boolean[] f = new boolean[3];
    private final n g = new n(32);
    private final n h = new n(33);
    private final n i = new n(34);
    private final n j = new n(39);
    private final n k = new n(40);
    private final com.fyber.inneractive.sdk.player.c.k.k n = new com.fyber.inneractive.sdk.player.c.k.k();

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void b() {
    }

    public k(s sVar) {
        this.a = sVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a() {
        com.fyber.inneractive.sdk.player.c.k.i.a(this.f);
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
        this.k.a();
        a aVar = this.d;
        aVar.e = false;
        aVar.f = false;
        aVar.g = false;
        aVar.h = false;
        aVar.i = false;
        this.l = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        dVar.a();
        this.b = dVar.c();
        com.fyber.inneractive.sdk.player.c.d.n nVarA = hVar.a(dVar.b());
        this.c = nVarA;
        this.d = new a(nVarA);
        this.a.a(hVar, dVar);
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(long j, boolean z) {
        this.m = j;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0374  */
    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        long j;
        float f;
        long j2;
        while (kVar.b() > 0) {
            int i = kVar.b;
            int i2 = kVar.c;
            byte[] bArr = kVar.a;
            this.l += (long) kVar.b();
            this.c.a(kVar, kVar.b());
            while (i < i2) {
                int iA = com.fyber.inneractive.sdk.player.c.k.i.a(bArr, i, i2, this.f);
                if (iA == i2) {
                    a(bArr, i, i2);
                    return;
                }
                int iC = com.fyber.inneractive.sdk.player.c.k.i.c(bArr, iA);
                int i3 = iA - i;
                if (i3 > 0) {
                    a(bArr, i, iA);
                }
                int i4 = i2 - iA;
                long j3 = this.l - ((long) i4);
                int i5 = i3 < 0 ? -i3 : 0;
                long j4 = this.m;
                if (this.e) {
                    a aVar = this.d;
                    if (aVar.i && aVar.f) {
                        aVar.l = aVar.b;
                        aVar.i = false;
                        j = j4;
                    } else if (aVar.g || aVar.f) {
                        j = j4;
                        if (aVar.h) {
                            aVar.a(((int) (j3 - aVar.a)) + i4);
                        }
                        aVar.j = aVar.a;
                        aVar.k = aVar.d;
                        aVar.h = true;
                        aVar.l = aVar.b;
                    } else {
                        j = j4;
                    }
                } else {
                    j = j4;
                    this.g.b(i5);
                    this.h.b(i5);
                    this.i.b(i5);
                    if (this.g.a && this.h.a && this.i.a) {
                        com.fyber.inneractive.sdk.player.c.d.n nVar = this.c;
                        String str = this.b;
                        n nVar2 = this.g;
                        n nVar3 = this.h;
                        n nVar4 = this.i;
                        byte[] bArr2 = new byte[nVar2.c + nVar3.c + nVar4.c];
                        System.arraycopy(nVar2.b, 0, bArr2, 0, nVar2.c);
                        System.arraycopy(nVar3.b, 0, bArr2, nVar2.c, nVar3.c);
                        System.arraycopy(nVar4.b, 0, bArr2, nVar2.c + nVar3.c, nVar4.c);
                        com.fyber.inneractive.sdk.player.c.k.l lVar = new com.fyber.inneractive.sdk.player.c.k.l(nVar3.b, 0, nVar3.c);
                        lVar.a(44);
                        int i6 = 3;
                        int iC2 = lVar.c(3);
                        lVar.a();
                        lVar.a(88);
                        lVar.a(8);
                        int i7 = 0;
                        for (int i8 = 0; i8 < iC2; i8++) {
                            if (lVar.b()) {
                                i7 += 89;
                            }
                            if (lVar.b()) {
                                i7 += 8;
                            }
                        }
                        lVar.a(i7);
                        if (iC2 > 0) {
                            lVar.a((8 - iC2) * 2);
                        }
                        lVar.e();
                        int iE = lVar.e();
                        if (iE == 3) {
                            lVar.a();
                        }
                        int iE2 = lVar.e();
                        int iE3 = lVar.e();
                        if (lVar.b()) {
                            int iE4 = lVar.e();
                            int iE5 = lVar.e();
                            int iE6 = lVar.e();
                            int iE7 = lVar.e();
                            iE2 -= ((iE == 1 || iE == 2) ? 2 : 1) * (iE4 + iE5);
                            iE3 -= (iE == 1 ? 2 : 1) * (iE6 + iE7);
                        }
                        int i9 = iE2;
                        int i10 = iE3;
                        lVar.e();
                        lVar.e();
                        int iE8 = lVar.e();
                        for (int i11 = lVar.b() ? 0 : iC2; i11 <= iC2; i11++) {
                            lVar.e();
                            lVar.e();
                            lVar.e();
                        }
                        lVar.e();
                        lVar.e();
                        lVar.e();
                        lVar.e();
                        lVar.e();
                        lVar.e();
                        if (lVar.b() && lVar.b()) {
                            int i12 = 0;
                            for (int i13 = 4; i12 < i13; i13 = 4) {
                                for (int i14 = 0; i14 < 6; i14 += i12 == i6 ? 3 : 1) {
                                    if (lVar.b()) {
                                        int iMin = Math.min(64, 1 << ((i12 << 1) + 4));
                                        if (i12 > 1) {
                                            lVar.d();
                                        }
                                        for (int i15 = 0; i15 < iMin; i15++) {
                                            lVar.d();
                                        }
                                        i6 = 3;
                                    } else {
                                        lVar.e();
                                    }
                                }
                                i12++;
                            }
                        }
                        lVar.a(2);
                        if (lVar.b()) {
                            lVar.a(8);
                            lVar.e();
                            lVar.e();
                            lVar.a();
                        }
                        int i16 = 0;
                        boolean zB = false;
                        int i17 = 0;
                        for (int iE9 = lVar.e(); i16 < iE9; iE9 = iE9) {
                            if (i16 != 0) {
                                zB = lVar.b();
                            }
                            if (zB) {
                                lVar.a();
                                lVar.e();
                                for (int i18 = 0; i18 <= i17; i18++) {
                                    if (lVar.b()) {
                                        lVar.a();
                                    }
                                }
                            } else {
                                int iE10 = lVar.e();
                                int iE11 = lVar.e();
                                int i19 = iE10 + iE11;
                                for (int i20 = 0; i20 < iE10; i20++) {
                                    lVar.e();
                                    lVar.a();
                                }
                                for (int i21 = 0; i21 < iE11; i21++) {
                                    lVar.e();
                                    lVar.a();
                                }
                                i17 = i19;
                            }
                            i16++;
                        }
                        if (lVar.b()) {
                            for (int i22 = 0; i22 < lVar.e(); i22++) {
                                lVar.a(iE8 + 4 + 1);
                            }
                        }
                        lVar.a(2);
                        float f2 = 1.0f;
                        if (lVar.b() && lVar.b()) {
                            int iC3 = lVar.c(8);
                            if (iC3 == 255) {
                                int iC4 = lVar.c(16);
                                int iC5 = lVar.c(16);
                                if (iC4 != 0 && iC5 != 0) {
                                    f2 = iC4 / iC5;
                                }
                                f = f2;
                            } else if (iC3 < com.fyber.inneractive.sdk.player.c.k.i.b.length) {
                                f = com.fyber.inneractive.sdk.player.c.k.i.b[iC3];
                            } else {
                                Log.w("H265Reader", "Unexpected aspect_ratio_idc value: " + iC3);
                                f = 1.0f;
                            }
                        } else {
                            f = 1.0f;
                        }
                        nVar.a(com.fyber.inneractive.sdk.player.c.h.a(str, MimeTypes.VIDEO_H265, i9, i10, Collections.singletonList(bArr2), f));
                        this.e = true;
                    }
                }
                if (this.j.b(i5)) {
                    this.n.a(this.j.b, com.fyber.inneractive.sdk.player.c.k.i.a(this.j.b, this.j.c));
                    this.n.d(5);
                    j2 = j;
                    this.a.a(j2, this.n);
                } else {
                    j2 = j;
                }
                if (this.k.b(i5)) {
                    this.n.a(this.k.b, com.fyber.inneractive.sdk.player.c.k.i.a(this.k.b, this.k.c));
                    this.n.d(5);
                    this.a.a(j2, this.n);
                }
                long j5 = this.m;
                if (this.e) {
                    a aVar2 = this.d;
                    aVar2.f = false;
                    aVar2.g = false;
                    aVar2.d = j5;
                    aVar2.c = 0;
                    aVar2.a = j3;
                    if (iC >= 32) {
                        if (!aVar2.i && aVar2.h) {
                            aVar2.a(i4);
                            aVar2.h = false;
                        }
                        if (iC <= 34) {
                            aVar2.g = !aVar2.i;
                            aVar2.i = true;
                        }
                    }
                    aVar2.b = iC >= 16 && iC <= 21;
                    aVar2.e = aVar2.b || iC <= 9;
                } else {
                    this.g.a(iC);
                    this.h.a(iC);
                    this.i.a(iC);
                }
                this.j.a(iC);
                this.k.a(iC);
                i = iA + 3;
                i2 = i2;
                bArr = bArr;
            }
        }
    }

    private void a(byte[] bArr, int i, int i2) {
        if (this.e) {
            a aVar = this.d;
            if (aVar.e) {
                int i3 = (i + 2) - aVar.c;
                if (i3 < i2) {
                    aVar.f = (bArr[i3] & 128) != 0;
                    aVar.e = false;
                } else {
                    aVar.c += i2 - i;
                }
            }
        } else {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    private static final class a {
        long a;
        boolean b;
        int c;
        long d;
        boolean e;
        boolean f;
        boolean g;
        boolean h;
        boolean i;
        long j;
        long k;
        boolean l;
        private final com.fyber.inneractive.sdk.player.c.d.n m;

        public a(com.fyber.inneractive.sdk.player.c.d.n nVar) {
            this.m = nVar;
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
        final void a(int i) {
            boolean z = this.l;
            this.m.a(this.k, z ? 1 : 0, (int) (this.a - this.j), i, null);
        }
    }
}
