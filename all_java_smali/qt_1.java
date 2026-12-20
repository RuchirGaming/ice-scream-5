package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qt implements qs {
    private static final double[] c = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String a;
    private op b;
    private boolean d;
    private long e;
    private final rn f;
    private final yk g;
    private final boolean[] h;
    private final a i;
    private final qz j;
    private long k;
    private boolean l;
    private long m;
    private long n;
    private long o;
    private boolean p;
    private boolean q;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qt() {
        this(null);
    }

    qt(rn rnVar) {
        this.f = rnVar;
        this.h = new boolean[4];
        this.i = new a();
        if (rnVar != null) {
            this.j = new qz(178);
            this.g = new yk();
        } else {
            this.j = null;
            this.g = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        yi.a(this.h);
        this.i.a();
        if (this.f != null) {
            this.j.a();
        }
        this.k = 0L;
        this.l = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.a = dVar.c();
        this.b = odVar.a(dVar.b());
        rn rnVar = this.f;
        if (rnVar != null) {
            rnVar.a(odVar, dVar);
        }
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.m = j;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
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
    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        long j;
        double[] dArr;
        double d;
        int i4;
        int i5;
        int iD = ykVar.d();
        int iC = ykVar.c();
        byte[] bArr = ykVar.a;
        this.k += (long) ykVar.b();
        this.b.a(ykVar, ykVar.b());
        while (true) {
            int iA = yi.a(bArr, iD, iC, this.h);
            if (iA == iC) {
                break;
            }
            int i6 = iA + 3;
            int i7 = ykVar.a[i6] & 255;
            int i8 = iA - iD;
            if (!this.d) {
                if (i8 > 0) {
                    this.i.a(bArr, iD, iA);
                }
                if (this.i.a(i7, i8 < 0 ? -i8 : 0)) {
                    a aVar = this.i;
                    String str = this.a;
                    byte[] bArrCopyOf = Arrays.copyOf(aVar.c, aVar.a);
                    int i9 = bArrCopyOf[4] & 255;
                    int i10 = bArrCopyOf[5] & 255;
                    int i11 = (i9 << 4) | (i10 >> 4);
                    int i12 = ((i10 & 15) << 8) | (bArrCopyOf[6] & 255);
                    int i13 = (bArrCopyOf[7] & 240) >> 4;
                    if (i13 == 2) {
                        f = i12 * 4;
                        i2 = i11 * 3;
                    } else if (i13 != 3) {
                        if (i13 != 4) {
                            f2 = 1.0f;
                        } else {
                            f = i12 * 121;
                            i2 = i11 * 100;
                        }
                        le leVarA = le.a(str, MimeTypes.VIDEO_MPEG2, null, i11, i12, Collections.singletonList(bArrCopyOf), f2);
                        i3 = (bArrCopyOf[7] & Ascii.SI) - 1;
                        if (i3 >= 0) {
                            dArr = c;
                            if (i3 < dArr.length) {
                                d = dArr[i3];
                                int i14 = aVar.b + 9;
                                i4 = (bArrCopyOf[i14] & 96) >> 5;
                                i5 = bArrCopyOf[i14] & Ascii.US;
                                if (i4 != i5) {
                                    double d2 = i4;
                                    Double.isNaN(d2);
                                    double d3 = i5 + 1;
                                    Double.isNaN(d3);
                                    d *= (d2 + 1.0d) / d3;
                                }
                                j = (long) (1000000.0d / d);
                            } else {
                                j = 0;
                            }
                        } else {
                            j = 0;
                        }
                        Pair pairCreate = Pair.create(leVarA, Long.valueOf(j));
                        this.b.a((le) pairCreate.first);
                        this.e = ((Long) pairCreate.second).longValue();
                        this.d = true;
                    } else {
                        f = i12 * 16;
                        i2 = i11 * 9;
                    }
                    f2 = f / i2;
                    le leVarA2 = le.a(str, MimeTypes.VIDEO_MPEG2, null, i11, i12, Collections.singletonList(bArrCopyOf), f2);
                    i3 = (bArrCopyOf[7] & Ascii.SI) - 1;
                    if (i3 >= 0) {
                        dArr = c;
                        if (i3 < dArr.length) {
                            d = dArr[i3];
                            int i15 = aVar.b + 9;
                            i4 = (bArrCopyOf[i15] & 96) >> 5;
                            i5 = bArrCopyOf[i15] & Ascii.US;
                            if (i4 != i5) {
                                double d4 = i4;
                                Double.isNaN(d4);
                                double d5 = i5 + 1;
                                Double.isNaN(d5);
                                d *= (d4 + 1.0d) / d5;
                            }
                            j = (long) (1000000.0d / d);
                        } else {
                            j = 0;
                        }
                    } else {
                        j = 0;
                    }
                    Pair pairCreate2 = Pair.create(leVarA2, Long.valueOf(j));
                    this.b.a((le) pairCreate2.first);
                    this.e = ((Long) pairCreate2.second).longValue();
                    this.d = true;
                }
            }
            if (this.f != null) {
                if (i8 > 0) {
                    this.j.a(bArr, iD, iA);
                    i = 0;
                } else {
                    i = -i8;
                }
                if (this.j.b(i)) {
                    this.g.a(this.j.a, yi.a(this.j.a, this.j.b));
                    this.f.a(this.o, this.g);
                }
                if (i7 == 178 && ykVar.a[iA + 2] == 1) {
                    this.j.a(i7);
                }
            }
            if (i7 == 0 || i7 == 179) {
                int i16 = iC - iA;
                if (this.l && this.q && this.d) {
                    this.b.a(this.o, this.p ? 1 : 0, ((int) (this.k - this.n)) - i16, i16, null);
                }
                if (!this.l || this.q) {
                    this.n = this.k - ((long) i16);
                    long j2 = this.m;
                    if (j2 == C.TIME_UNSET) {
                        j2 = this.l ? this.o + this.e : 0L;
                    }
                    this.o = j2;
                    this.p = false;
                    this.m = C.TIME_UNSET;
                    this.l = true;
                }
                this.q = i7 == 0;
            } else if (i7 == 184) {
                this.p = true;
            }
            iD = i6;
        }
        if (!this.d) {
            this.i.a(bArr, iD, iC);
        }
        if (this.f != null) {
            this.j.a(bArr, iD, iC);
        }
    }

    private static final class a {
        private static final byte[] d = {0, 0, 1};
        public int a;
        public int b;
        public byte[] c = new byte[128];
        private boolean e;

        public final void a() {
            this.e = false;
            this.a = 0;
            this.b = 0;
        }

        public final boolean a(int i, int i2) {
            if (this.e) {
                int i3 = this.a - i2;
                this.a = i3;
                if (this.b == 0 && i == 181) {
                    this.b = i3;
                } else {
                    this.e = false;
                    return true;
                }
            } else if (i == 179) {
                this.e = true;
            }
            byte[] bArr = d;
            a(bArr, 0, bArr.length);
            return false;
        }

        public final void a(byte[] bArr, int i, int i2) {
            if (this.e) {
                int i3 = i2 - i;
                byte[] bArr2 = this.c;
                int length = bArr2.length;
                int i4 = this.a;
                if (length < i4 + i3) {
                    this.c = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.c, this.a, i3);
                this.a += i3;
            }
        }
    }
}
