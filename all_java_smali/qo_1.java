package com.yandex.mobile.ads.impl;

import android.util.Pair;
import androidx.core.view.MotionEventCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qo implements qs {
    private static final byte[] a = {73, 68, 51};
    private final boolean b;
    private final yj c;
    private final yk d;
    private final String e;
    private String f;
    private op g;
    private op h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private boolean q;
    private long r;
    private int s;
    private long t;
    private op u;
    private long v;

    public static boolean a(int i) {
        return (i & 65526) == 65520;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
    }

    public qo() {
        this(true, null);
    }

    public qo(boolean z, String str) {
        this.c = new yj(new byte[7]);
        this.d = new yk(Arrays.copyOf(a, 10));
        e();
        this.n = -1;
        this.o = -1;
        this.r = C.TIME_UNSET;
        this.b = z;
        this.e = str;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        d();
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        this.f = dVar.c();
        this.g = odVar.a(dVar.b());
        if (this.b) {
            dVar.a();
            op opVarA = odVar.a(dVar.b());
            this.h = opVarA;
            opVarA.a(le.a(dVar.c(), MimeTypes.APPLICATION_ID3));
            return;
        }
        this.h = new oa();
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        this.t = j;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x01df  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x022e  */
    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) throws lk {
        boolean z;
        int iC;
        int iC2;
        int i;
        int i2;
        int i3;
        int i4;
        while (ykVar.b() > 0) {
            int i5 = this.i;
            int i6 = 13;
            int i7 = 2;
            if (i5 == 0) {
                byte[] bArr = ykVar.a;
                int iD = ykVar.d();
                int iC3 = ykVar.c();
                while (true) {
                    if (iD < iC3) {
                        int i8 = iD + 1;
                        int i9 = bArr[iD] & 255;
                        if (this.k == 512 && a((byte) i9)) {
                            if (!this.m) {
                                int i10 = i8 - 2;
                                ykVar.c(i10 + 1);
                                if (b(ykVar, this.c.a, 1)) {
                                    this.c.a(4);
                                    int iC4 = this.c.c(1);
                                    int i11 = this.n;
                                    if (i11 != -1 && iC4 != i11) {
                                        z = false;
                                    } else if (this.o != -1) {
                                        if (b(ykVar, this.c.a, 1)) {
                                            this.c.a(i7);
                                            if (this.c.c(4) == this.o) {
                                                ykVar.c(i10 + 2);
                                                if (b(ykVar, this.c.a, 4)) {
                                                    this.c.a(14);
                                                    iC = this.c.c(i6);
                                                    if (iC >= 7) {
                                                        byte[] bArr2 = ykVar.a;
                                                        iC2 = ykVar.c();
                                                        i = i10 + iC;
                                                        if (i < iC2) {
                                                        }
                                                    }
                                                    z = false;
                                                }
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                        } else {
                                            z = true;
                                        }
                                    } else {
                                        if (b(ykVar, this.c.a, 4)) {
                                            this.c.a(14);
                                            iC = this.c.c(i6);
                                            if (iC >= 7) {
                                                byte[] bArr3 = ykVar.a;
                                                iC2 = ykVar.c();
                                                i = i10 + iC;
                                                if (i < iC2 && (bArr3[i] != -1 ? bArr3[i] != 73 || ((i2 = i + 1) != iC2 && (bArr3[i2] != 68 || ((i3 = i + 2) != iC2 && bArr3[i3] != 51))) : (i4 = i + 1) != iC2 && (!a(bArr3[i4]) || ((bArr3[i4] & 8) >> 3) != iC4))) {
                                                }
                                            }
                                            z = false;
                                        }
                                        z = true;
                                    }
                                } else {
                                    z = false;
                                }
                                if (z) {
                                }
                            }
                            this.p = (i9 & 8) >> 3;
                            this.l = (i9 & 1) == 0;
                            if (this.m) {
                                f();
                            } else {
                                this.i = 1;
                                this.j = 0;
                            }
                            ykVar.c(i8);
                        }
                        int i12 = this.k;
                        int i13 = i12 | i9;
                        if (i13 == 329) {
                            this.k = 768;
                        } else if (i13 != 511) {
                            if (i13 == 836) {
                                this.k = 1024;
                            } else if (i13 != 1075) {
                                if (i12 != 256) {
                                    this.k = 256;
                                    i8--;
                                }
                                iD = i8;
                                i6 = 13;
                            } else {
                                this.i = 2;
                                this.j = a.length;
                                this.s = 0;
                                this.d.c(0);
                                iD = i8;
                            }
                            i7 = 2;
                        } else {
                            this.k = 512;
                        }
                        iD = i8;
                        i6 = 13;
                        i7 = 2;
                    }
                    ykVar.c(iD);
                }
            } else if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (a(ykVar, this.c.a, this.l ? 7 : 5)) {
                            this.c.a(0);
                            if (!this.q) {
                                int iC5 = this.c.c(2) + 1;
                                if (iC5 != 2) {
                                    ye.c("AdtsReader", "Detected audio object type: " + iC5 + ", but assuming AAC LC.");
                                    iC5 = 2;
                                }
                                this.c.b(5);
                                byte[] bArrA = xx.a(iC5, this.o, this.c.c(3));
                                Pair<Integer, Integer> pairA = xx.a(bArrA);
                                le leVarA = le.a(this.f, MimeTypes.AUDIO_AAC, -1, -1, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArrA), null, this.e);
                                this.r = 1024000000 / ((long) leVarA.w);
                                this.g.a(leVarA);
                                this.q = true;
                            } else {
                                this.c.b(10);
                            }
                            this.c.b(4);
                            int iC6 = (this.c.c(13) - 2) - 5;
                            if (this.l) {
                                iC6 -= 2;
                            }
                            a(this.g, this.r, 0, iC6);
                        }
                    } else {
                        if (i5 != 4) {
                            throw new IllegalStateException();
                        }
                        int iMin = Math.min(ykVar.b(), this.s - this.j);
                        this.u.a(ykVar, iMin);
                        int i14 = this.j + iMin;
                        this.j = i14;
                        int i15 = this.s;
                        if (i14 == i15) {
                            this.u.a(this.t, 1, i15, 0, null);
                            this.t += this.v;
                            e();
                        }
                    }
                } else if (a(ykVar, this.d.a, 10)) {
                    this.h.a(this.d, 10);
                    this.d.c(6);
                    a(this.h, 0L, 10, this.d.t() + 10);
                }
            } else if (ykVar.b() != 0) {
                this.c.a[0] = ykVar.a[ykVar.d()];
                this.c.a(2);
                int iC7 = this.c.c(4);
                int i16 = this.o;
                if (i16 != -1 && iC7 != i16) {
                    d();
                } else {
                    if (!this.m) {
                        this.m = true;
                        this.n = this.p;
                        this.o = iC7;
                    }
                    f();
                }
            }
        }
    }

    public final long c() {
        return this.r;
    }

    private void d() {
        this.m = false;
        e();
    }

    private boolean a(yk ykVar, byte[] bArr, int i) {
        int iMin = Math.min(ykVar.b(), i - this.j);
        ykVar.a(bArr, this.j, iMin);
        int i2 = this.j + iMin;
        this.j = i2;
        return i2 == i;
    }

    private void e() {
        this.i = 0;
        this.j = 0;
        this.k = 256;
    }

    private void a(op opVar, long j, int i, int i2) {
        this.i = 4;
        this.j = i;
        this.u = opVar;
        this.v = j;
        this.s = i2;
    }

    private void f() {
        this.i = 3;
        this.j = 0;
    }

    private static boolean a(byte b) {
        return a((b & 255) | MotionEventCompat.ACTION_POINTER_INDEX_MASK);
    }

    private static boolean b(yk ykVar, byte[] bArr, int i) {
        if (ykVar.b() < i) {
            return false;
        }
        ykVar.a(bArr, 0, i);
        return true;
    }
}
