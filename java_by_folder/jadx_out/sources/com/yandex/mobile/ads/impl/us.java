package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class us extends tz {
    private final yk a;
    private final yk b;
    private final a c;
    private Inflater d;

    public us() {
        super("PgsDecoder");
        this.a = new yk();
        this.b = new yk();
        this.c = new a();
    }

    @Override // com.yandex.mobile.ads.impl.tz
    protected final ub a(byte[] bArr, int i, boolean z) throws ud {
        this.a.a(bArr, i);
        yk ykVar = this.a;
        if (ykVar.b() > 0 && ykVar.e() == 120) {
            if (this.d == null) {
                this.d = new Inflater();
            }
            if (yw.a(ykVar, this.b, this.d)) {
                ykVar.a(this.b.a, this.b.c());
            }
        }
        this.c.b();
        ArrayList arrayList = new ArrayList();
        while (this.a.b() >= 3) {
            yk ykVar2 = this.a;
            a aVar = this.c;
            int iC = ykVar2.c();
            int iG = ykVar2.g();
            int iH = ykVar2.h();
            int iD = ykVar2.d() + iH;
            ty tyVarA = null;
            if (iD > iC) {
                ykVar2.c(iC);
            } else {
                if (iG != 128) {
                    switch (iG) {
                        case 20:
                            a.a(aVar, ykVar2, iH);
                            break;
                        case 21:
                            a.b(aVar, ykVar2, iH);
                            break;
                        case 22:
                            a.c(aVar, ykVar2, iH);
                            break;
                    }
                } else {
                    tyVarA = aVar.a();
                    aVar.b();
                }
                ykVar2.c(iD);
            }
            if (tyVarA != null) {
                arrayList.add(tyVarA);
            }
        }
        return new ut(Collections.unmodifiableList(arrayList));
    }

    private static final class a {
        private final yk a = new yk();
        private final int[] b = new int[256];
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        public final ty a() {
            int iG;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.a.c() == 0 || this.a.d() != this.a.c() || !this.c) {
                return null;
            }
            this.a.c(0);
            int i = this.h * this.i;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int iG2 = this.a.g();
                if (iG2 != 0) {
                    iG = i2 + 1;
                    iArr[i2] = this.b[iG2];
                } else {
                    int iG3 = this.a.g();
                    if (iG3 != 0) {
                        iG = ((iG3 & 64) == 0 ? iG3 & 63 : ((iG3 & 63) << 8) | this.a.g()) + i2;
                        Arrays.fill(iArr, i2, iG, (iG3 & 128) == 0 ? 0 : this.b[this.a.g()]);
                    }
                }
                i2 = iG;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888);
            float f = this.f;
            int i3 = this.d;
            float f2 = f / i3;
            float f3 = this.g;
            int i4 = this.e;
            return new ty(bitmapCreateBitmap, f2, f3 / i4, 0, this.h / i3, this.i / i4);
        }

        public final void b() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.a.a(0);
            this.c = false;
        }

        static /* synthetic */ void a(a aVar, yk ykVar, int i) {
            if (i % 5 == 2) {
                ykVar.d(2);
                Arrays.fill(aVar.b, 0);
                int i2 = i / 5;
                int i3 = 0;
                while (i3 < i2) {
                    int iG = ykVar.g();
                    int iG2 = ykVar.g();
                    int iG3 = ykVar.g();
                    int iG4 = ykVar.g();
                    int iG5 = ykVar.g();
                    double d = iG2;
                    double d2 = iG3 - 128;
                    Double.isNaN(d2);
                    Double.isNaN(d);
                    int i4 = (int) ((1.402d * d2) + d);
                    int i5 = i3;
                    double d3 = iG4 - 128;
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    Double.isNaN(d3);
                    Double.isNaN(d);
                    aVar.b[iG] = yw.a((int) (d + (d3 * 1.772d)), 0, 255) | (yw.a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (iG5 << 24) | (yw.a(i4, 0, 255) << 16);
                    i3 = i5 + 1;
                }
                aVar.c = true;
            }
        }

        static /* synthetic */ void b(a aVar, yk ykVar, int i) {
            int iK;
            if (i >= 4) {
                ykVar.d(3);
                int i2 = i - 4;
                if ((ykVar.g() & 128) != 0) {
                    if (i2 < 7 || (iK = ykVar.k()) < 4) {
                        return;
                    }
                    aVar.h = ykVar.h();
                    aVar.i = ykVar.h();
                    aVar.a.a(iK - 4);
                    i2 -= 7;
                }
                int iD = aVar.a.d();
                int iC = aVar.a.c();
                if (iD >= iC || i2 <= 0) {
                    return;
                }
                int iMin = Math.min(i2, iC - iD);
                ykVar.a(aVar.a.a, iD, iMin);
                aVar.a.c(iD + iMin);
            }
        }

        static /* synthetic */ void c(a aVar, yk ykVar, int i) {
            if (i >= 19) {
                aVar.d = ykVar.h();
                aVar.e = ykVar.h();
                ykVar.d(11);
                aVar.f = ykVar.h();
                aVar.g = ykVar.h();
            }
        }
    }
}
