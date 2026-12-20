package com.fyber.inneractive.sdk.player.c.d.f;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i implements h {
    private static final double[] c = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String a;
    private com.fyber.inneractive.sdk.player.c.d.n b;
    private boolean d;
    private long e;
    private final boolean[] f = new boolean[4];
    private final a g = new a();
    private boolean h;
    private long i;
    private long j;
    private boolean k;
    private boolean l;
    private long m;
    private long n;

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a() {
        com.fyber.inneractive.sdk.player.c.k.i.a(this.f);
        a aVar = this.g;
        aVar.a = false;
        aVar.b = 0;
        aVar.c = 0;
        this.k = false;
        this.h = false;
        this.i = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.d.h hVar, v.d dVar) {
        dVar.a();
        this.a = dVar.c();
        this.b = hVar.a(dVar.b());
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(long j, boolean z) {
        boolean z2 = j != C.TIME_UNSET;
        this.k = z2;
        if (z2) {
            this.j = j;
        }
    }

    private static final class a {
        boolean a;
        public int b;
        public int c;
        public byte[] d = new byte[128];

        public final void a(byte[] bArr, int i, int i2) {
            if (this.a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i4 = this.b;
                if (length < i4 + i3) {
                    this.d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.d, this.b, i3);
                this.b += i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.fyber.inneractive.sdk.player.c.d.f.h
    public final void a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        boolean z;
        boolean z2;
        a aVar;
        byte[] bArrCopyOf;
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        float f2;
        long j;
        int i5;
        double[] dArr;
        double d;
        int i6;
        int i7;
        int i8 = kVar.b;
        int i9 = kVar.c;
        byte[] bArr = kVar.a;
        this.i += (long) kVar.b();
        this.b.a(kVar, kVar.b());
        int i10 = i8;
        while (true) {
            int iA = com.fyber.inneractive.sdk.player.c.k.i.a(bArr, i8, i9, this.f);
            if (iA == i9) {
                break;
            }
            int i11 = iA + 3;
            boolean z3 = kVar.a[i11] & 255;
            if (!this.d) {
                int i12 = iA - i10;
                if (i12 > 0) {
                    this.g.a(bArr, i10, iA);
                }
                int i13 = i12 < 0 ? -i12 : 0;
                a aVar2 = this.g;
                if (aVar2.a) {
                    if (aVar2.c == 0 && z3 == 181) {
                        aVar2.c = aVar2.b;
                    } else {
                        aVar2.b -= i13;
                        aVar2.a = false;
                        z2 = true;
                    }
                    if (z2) {
                        aVar = this.g;
                        String str = this.a;
                        bArrCopyOf = Arrays.copyOf(aVar.d, aVar.b);
                        int i14 = bArrCopyOf[4] & 255;
                        int i15 = bArrCopyOf[5] & 255;
                        i = (i14 << 4) | (i15 >> 4);
                        i2 = ((i15 & 15) << 8) | (bArrCopyOf[6] & 255);
                        i3 = (bArrCopyOf[7] & 240) >> 4;
                        if (i3 != 2) {
                            f = i2 * 4;
                            i4 = i * 3;
                        } else if (i3 != 3) {
                            if (i3 != 4) {
                                f2 = 1.0f;
                            } else {
                                f = i2 * 121;
                                i4 = i * 100;
                            }
                            com.fyber.inneractive.sdk.player.c.h hVarA = com.fyber.inneractive.sdk.player.c.h.a(str, MimeTypes.VIDEO_MPEG2, i, i2, Collections.singletonList(bArrCopyOf), f2);
                            j = 0;
                            i5 = (bArrCopyOf[7] & Ascii.SI) - 1;
                            if (i5 >= 0) {
                                dArr = c;
                                if (i5 < dArr.length) {
                                    d = dArr[i5];
                                    int i16 = aVar.c + 9;
                                    i6 = (bArrCopyOf[i16] & 96) >> 5;
                                    i7 = bArrCopyOf[i16] & Ascii.US;
                                    if (i6 != i7) {
                                        double d2 = i6;
                                        Double.isNaN(d2);
                                        double d3 = i7 + 1;
                                        Double.isNaN(d3);
                                        d *= (d2 + 1.0d) / d3;
                                    }
                                    j = (long) (1000000.0d / d);
                                }
                            }
                            Pair pairCreate = Pair.create(hVarA, Long.valueOf(j));
                            this.b.a((com.fyber.inneractive.sdk.player.c.h) pairCreate.first);
                            this.e = ((Long) pairCreate.second).longValue();
                            this.d = true;
                        } else {
                            f = i2 * 16;
                            i4 = i * 9;
                        }
                        f2 = f / i4;
                        com.fyber.inneractive.sdk.player.c.h hVarA2 = com.fyber.inneractive.sdk.player.c.h.a(str, MimeTypes.VIDEO_MPEG2, i, i2, Collections.singletonList(bArrCopyOf), f2);
                        j = 0;
                        i5 = (bArrCopyOf[7] & Ascii.SI) - 1;
                        if (i5 >= 0) {
                            dArr = c;
                            if (i5 < dArr.length) {
                                d = dArr[i5];
                                int i17 = aVar.c + 9;
                                i6 = (bArrCopyOf[i17] & 96) >> 5;
                                i7 = bArrCopyOf[i17] & Ascii.US;
                                if (i6 != i7) {
                                    double d4 = i6;
                                    Double.isNaN(d4);
                                    double d5 = i7 + 1;
                                    Double.isNaN(d5);
                                    d *= (d4 + 1.0d) / d5;
                                }
                                j = (long) (1000000.0d / d);
                            }
                        }
                        Pair pairCreate2 = Pair.create(hVarA2, Long.valueOf(j));
                        this.b.a((com.fyber.inneractive.sdk.player.c.h) pairCreate2.first);
                        this.e = ((Long) pairCreate2.second).longValue();
                        this.d = true;
                    }
                } else if (z3 == 179) {
                    aVar2.a = true;
                }
                z2 = false;
                if (z2) {
                    aVar = this.g;
                    String str2 = this.a;
                    bArrCopyOf = Arrays.copyOf(aVar.d, aVar.b);
                    int i18 = bArrCopyOf[4] & 255;
                    int i19 = bArrCopyOf[5] & 255;
                    i = (i18 << 4) | (i19 >> 4);
                    i2 = ((i19 & 15) << 8) | (bArrCopyOf[6] & 255);
                    i3 = (bArrCopyOf[7] & 240) >> 4;
                    if (i3 != 2) {
                        f = i2 * 4;
                        i4 = i * 3;
                    } else if (i3 != 3) {
                        if (i3 != 4) {
                            f2 = 1.0f;
                        } else {
                            f = i2 * 121;
                            i4 = i * 100;
                        }
                        com.fyber.inneractive.sdk.player.c.h hVarA3 = com.fyber.inneractive.sdk.player.c.h.a(str2, MimeTypes.VIDEO_MPEG2, i, i2, Collections.singletonList(bArrCopyOf), f2);
                        j = 0;
                        i5 = (bArrCopyOf[7] & Ascii.SI) - 1;
                        if (i5 >= 0) {
                            dArr = c;
                            if (i5 < dArr.length) {
                                d = dArr[i5];
                                int i110 = aVar.c + 9;
                                i6 = (bArrCopyOf[i110] & 96) >> 5;
                                i7 = bArrCopyOf[i110] & Ascii.US;
                                if (i6 != i7) {
                                    double d6 = i6;
                                    Double.isNaN(d6);
                                    double d7 = i7 + 1;
                                    Double.isNaN(d7);
                                    d *= (d6 + 1.0d) / d7;
                                }
                                j = (long) (1000000.0d / d);
                            }
                        }
                        Pair pairCreate3 = Pair.create(hVarA3, Long.valueOf(j));
                        this.b.a((com.fyber.inneractive.sdk.player.c.h) pairCreate3.first);
                        this.e = ((Long) pairCreate3.second).longValue();
                        this.d = true;
                    } else {
                        f = i2 * 16;
                        i4 = i * 9;
                    }
                    f2 = f / i4;
                    com.fyber.inneractive.sdk.player.c.h hVarA4 = com.fyber.inneractive.sdk.player.c.h.a(str2, MimeTypes.VIDEO_MPEG2, i, i2, Collections.singletonList(bArrCopyOf), f2);
                    j = 0;
                    i5 = (bArrCopyOf[7] & Ascii.SI) - 1;
                    if (i5 >= 0) {
                        dArr = c;
                        if (i5 < dArr.length) {
                            d = dArr[i5];
                            int i111 = aVar.c + 9;
                            i6 = (bArrCopyOf[i111] & 96) >> 5;
                            i7 = bArrCopyOf[i111] & Ascii.US;
                            if (i6 != i7) {
                                double d8 = i6;
                                Double.isNaN(d8);
                                double d9 = i7 + 1;
                                Double.isNaN(d9);
                                d *= (d8 + 1.0d) / d9;
                            }
                            j = (long) (1000000.0d / d);
                        }
                    }
                    Pair pairCreate4 = Pair.create(hVarA4, Long.valueOf(j));
                    this.b.a((com.fyber.inneractive.sdk.player.c.h) pairCreate4.first);
                    this.e = ((Long) pairCreate4.second).longValue();
                    this.d = true;
                }
            }
            if (this.d && (z3 == 184 || z3 == 0)) {
                int i20 = i9 - iA;
                if (this.h) {
                    this.b.a(this.n, this.l ? 1 : 0, ((int) (this.i - this.m)) - i20, i20, null);
                    z = false;
                    this.l = false;
                } else {
                    z = false;
                }
                if (z3 == 184) {
                    this.h = z;
                    this.l = true;
                } else {
                    this.n = this.k ? this.j : this.n + this.e;
                    this.m = this.i - ((long) i20);
                    this.k = false;
                    this.h = true;
                }
            }
            i10 = iA;
            i8 = i11;
        }
        if (this.d) {
            return;
        }
        this.g.a(bArr, i10, i9);
    }
}
