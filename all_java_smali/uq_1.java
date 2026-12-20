package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.core.view.ViewCompat;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class uq {
    private static final byte[] a = {0, 7, 8, Ascii.SI};
    private static final byte[] b = {0, 119, -120, -1};
    private static final byte[] c = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint d;
    private final Paint e;
    private final Canvas f;
    private final b g;
    private final a h;
    private final h i;
    private Bitmap j;

    private static int a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public uq(int i, int i2) {
        Paint paint = new Paint();
        this.d = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.d.setPathEffect(null);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.e.setPathEffect(null);
        this.f = new Canvas();
        this.g = new b(719, 575, 0, 719, 0, 575);
        this.h = new a(0, b(), c(), d());
        this.i = new h(i, i2);
    }

    public final void a() {
        h hVar = this.i;
        hVar.c.clear();
        hVar.d.clear();
        hVar.e.clear();
        hVar.f.clear();
        hVar.g.clear();
        hVar.h = null;
        hVar.i = null;
    }

    public final List<ty> a(byte[] bArr, int i) {
        int i2;
        int[] iArr;
        f fVar;
        int iC;
        int iC2;
        int i3;
        int iC3;
        yj yjVar = new yj(bArr, i);
        while (yjVar.a() >= 48 && yjVar.c(8) == 15) {
            h hVar = this.i;
            int iC4 = yjVar.c(8);
            int iC5 = yjVar.c(16);
            int iC6 = yjVar.c(16);
            int iC7 = yjVar.c() + iC6;
            if (iC6 * 8 > yjVar.a()) {
                ye.c("DvbParser", "Data field length exceeds limit");
                yjVar.b(yjVar.a());
            } else {
                switch (iC4) {
                    case 16:
                        if (iC5 == hVar.a) {
                            d dVar = hVar.i;
                            int iC8 = yjVar.c(8);
                            int iC9 = yjVar.c(4);
                            int iC10 = yjVar.c(2);
                            yjVar.b(2);
                            int i4 = iC6 - 2;
                            SparseArray sparseArray = new SparseArray();
                            while (i4 > 0) {
                                int iC11 = yjVar.c(8);
                                yjVar.b(8);
                                i4 -= 6;
                                sparseArray.put(iC11, new e(yjVar.c(16), yjVar.c(16)));
                            }
                            d dVar2 = new d(iC8, iC9, iC10, sparseArray);
                            if (dVar2.c != 0) {
                                hVar.i = dVar2;
                                hVar.c.clear();
                                hVar.d.clear();
                                hVar.e.clear();
                            } else if (dVar != null && dVar.b != dVar2.b) {
                                hVar.i = dVar2;
                            }
                        }
                        break;
                    case 17:
                        d dVar3 = hVar.i;
                        if (iC5 == hVar.a && dVar3 != null) {
                            f fVarA = a(yjVar, iC6);
                            if (dVar3.c == 0 && (fVar = hVar.c.get(fVarA.a)) != null) {
                                fVarA.a(fVar);
                            }
                            hVar.c.put(fVarA.a, fVarA);
                        }
                        break;
                    case 18:
                        if (iC5 == hVar.a) {
                            a aVarB = b(yjVar, iC6);
                            hVar.d.put(aVarB.a, aVarB);
                        } else if (iC5 == hVar.b) {
                            a aVarB2 = b(yjVar, iC6);
                            hVar.f.put(aVarB2.a, aVarB2);
                        }
                        break;
                    case 19:
                        if (iC5 == hVar.a) {
                            c cVarA = a(yjVar);
                            hVar.e.put(cVarA.a, cVarA);
                        } else if (iC5 == hVar.b) {
                            c cVarA2 = a(yjVar);
                            hVar.g.put(cVarA2.a, cVarA2);
                        }
                        break;
                    case 20:
                        if (iC5 == hVar.a) {
                            yjVar.b(4);
                            boolean zE = yjVar.e();
                            yjVar.b(3);
                            int iC12 = yjVar.c(16);
                            int iC13 = yjVar.c(16);
                            if (zE) {
                                int iC14 = yjVar.c(16);
                                iC = yjVar.c(16);
                                iC3 = yjVar.c(16);
                                i3 = iC14;
                                iC2 = yjVar.c(16);
                            } else {
                                iC = iC12;
                                iC2 = iC13;
                                i3 = 0;
                                iC3 = 0;
                            }
                            hVar.h = new b(iC12, iC13, i3, iC, iC3, iC2);
                        }
                        break;
                }
                yjVar.d(iC7 - yjVar.c());
            }
        }
        d dVar4 = this.i.i;
        if (dVar4 == null) {
            return Collections.emptyList();
        }
        b bVar = this.i.h != null ? this.i.h : this.g;
        if (this.j == null || bVar.a + 1 != this.j.getWidth() || bVar.b + 1 != this.j.getHeight()) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.a + 1, bVar.b + 1, Bitmap.Config.ARGB_8888);
            this.j = bitmapCreateBitmap;
            this.f.setBitmap(bitmapCreateBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = dVar4.d;
        int i5 = 0;
        while (i5 < sparseArray2.size()) {
            this.f.save();
            e eVarValueAt = sparseArray2.valueAt(i5);
            f fVar2 = this.i.c.get(sparseArray2.keyAt(i5));
            int i6 = eVarValueAt.a + bVar.c;
            int i7 = eVarValueAt.b + bVar.e;
            this.f.clipRect(i6, i7, Math.min(fVar2.c + i6, bVar.d), Math.min(fVar2.d + i7, bVar.f));
            a aVar = this.i.d.get(fVar2.g);
            if (aVar == null && (aVar = this.i.f.get(fVar2.g)) == null) {
                aVar = this.h;
            }
            SparseArray<g> sparseArray3 = fVar2.k;
            int i8 = 0;
            while (i8 < sparseArray3.size()) {
                int iKeyAt = sparseArray3.keyAt(i8);
                g gVarValueAt = sparseArray3.valueAt(i8);
                c cVar = this.i.e.get(iKeyAt);
                if (cVar == null) {
                    cVar = this.i.g.get(iKeyAt);
                }
                if (cVar != null) {
                    Paint paint = cVar.b ? null : this.d;
                    int i9 = fVar2.f;
                    int i10 = gVarValueAt.c + i6;
                    int i11 = gVarValueAt.d + i7;
                    Canvas canvas = this.f;
                    if (i9 == 3) {
                        iArr = aVar.d;
                    } else if (i9 == 2) {
                        iArr = aVar.c;
                    } else {
                        iArr = aVar.b;
                    }
                    int[] iArr2 = iArr;
                    Paint paint2 = paint;
                    a(cVar.c, iArr2, i9, i10, i11, paint2, canvas);
                    a(cVar.d, iArr2, i9, i10, i11 + 1, paint2, canvas);
                }
                i8++;
                sparseArray2 = sparseArray2;
                sparseArray3 = sparseArray3;
                i5 = i5;
            }
            SparseArray<e> sparseArray4 = sparseArray2;
            int i12 = i5;
            if (fVar2.b) {
                if (fVar2.f == 3) {
                    i2 = aVar.d[fVar2.h];
                } else if (fVar2.f == 2) {
                    i2 = aVar.c[fVar2.i];
                } else {
                    i2 = aVar.b[fVar2.j];
                }
                this.e.setColor(i2);
                this.f.drawRect(i6, i7, fVar2.c + i6, fVar2.d + i7, this.e);
            }
            arrayList.add(new ty(Bitmap.createBitmap(this.j, i6, i7, fVar2.c, fVar2.d), i6 / bVar.a, i7 / bVar.b, 0, fVar2.c / bVar.a, fVar2.d / bVar.b));
            this.f.drawColor(0, PorterDuff.Mode.CLEAR);
            this.f.restore();
            i5 = i12 + 1;
            sparseArray2 = sparseArray4;
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static f a(yj yjVar, int i) {
        int iC;
        int iC2;
        int iC3 = yjVar.c(8);
        yjVar.b(4);
        boolean zE = yjVar.e();
        yjVar.b(3);
        int i2 = 16;
        int iC4 = yjVar.c(16);
        int iC5 = yjVar.c(16);
        int iC6 = yjVar.c(3);
        int iC7 = yjVar.c(3);
        int i3 = 2;
        yjVar.b(2);
        int iC8 = yjVar.c(8);
        int iC9 = yjVar.c(8);
        int iC10 = yjVar.c(4);
        int iC11 = yjVar.c(2);
        yjVar.b(2);
        int i4 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i4 > 0) {
            int iC12 = yjVar.c(i2);
            int iC13 = yjVar.c(i3);
            int iC14 = yjVar.c(i3);
            int iC15 = yjVar.c(12);
            int i5 = iC11;
            yjVar.b(4);
            int iC16 = yjVar.c(12);
            i4 -= 6;
            if (iC13 == 1 || iC13 == 2) {
                i4 -= 2;
                iC = yjVar.c(8);
                iC2 = yjVar.c(8);
            } else {
                iC = 0;
                iC2 = 0;
            }
            sparseArray.put(iC12, new g(iC13, iC14, iC15, iC16, iC, iC2));
            iC11 = i5;
            i3 = 2;
            i2 = 16;
        }
        return new f(iC3, zE, iC4, iC5, iC6, iC7, iC8, iC9, iC10, iC11, sparseArray);
    }

    private static a b(yj yjVar, int i) {
        int[] iArr;
        int iC;
        int i2;
        int iC2;
        int iC3;
        int iC4;
        int i3 = 8;
        int iC5 = yjVar.c(8);
        yjVar.b(8);
        int i4 = 2;
        int i5 = i - 2;
        int[] iArrB = b();
        int[] iArrC = c();
        int[] iArrD = d();
        while (i5 > 0) {
            int iC6 = yjVar.c(i3);
            int iC7 = yjVar.c(i3);
            int i6 = i5 - 2;
            if ((iC7 & 128) != 0) {
                iArr = iArrB;
            } else {
                iArr = (iC7 & 64) != 0 ? iArrC : iArrD;
            }
            if ((iC7 & 1) != 0) {
                iC3 = yjVar.c(i3);
                iC4 = yjVar.c(i3);
                iC = yjVar.c(i3);
                iC2 = yjVar.c(i3);
                i2 = i6 - 4;
            } else {
                int iC8 = yjVar.c(6) << i4;
                int iC9 = yjVar.c(4) << 4;
                iC = yjVar.c(4) << 4;
                i2 = i6 - 2;
                iC2 = yjVar.c(i4) << 6;
                iC3 = iC8;
                iC4 = iC9;
            }
            if (iC3 == 0) {
                iC4 = 0;
                iC = 0;
                iC2 = 255;
            }
            double d2 = iC3;
            double d3 = iC4 - 128;
            Double.isNaN(d3);
            Double.isNaN(d2);
            double d4 = iC - 128;
            Double.isNaN(d4);
            Double.isNaN(d2);
            Double.isNaN(d3);
            Double.isNaN(d4);
            Double.isNaN(d2);
            iArr[iC6] = a((byte) (255 - (iC2 & 255)), yw.a((int) (d2 + (1.402d * d3)), 0, 255), yw.a((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255), yw.a((int) (d2 + (d4 * 1.772d)), 0, 255));
            i5 = i2;
            iC5 = iC5;
            i3 = 8;
            i4 = 2;
        }
        return new a(iC5, iArrB, iArrC, iArrD);
    }

    private static c a(yj yjVar) {
        byte[] bArr;
        int iC = yjVar.c(16);
        yjVar.b(4);
        int iC2 = yjVar.c(2);
        boolean zE = yjVar.e();
        yjVar.b(1);
        byte[] bArr2 = null;
        if (iC2 == 1) {
            yjVar.b(yjVar.c(8) * 16);
        } else {
            if (iC2 == 0) {
                int iC3 = yjVar.c(16);
                int iC4 = yjVar.c(16);
                if (iC3 > 0) {
                    bArr2 = new byte[iC3];
                    yjVar.c(bArr2, iC3);
                }
                if (iC4 > 0) {
                    bArr = new byte[iC4];
                    yjVar.c(bArr, iC4);
                }
            }
            return new c(iC, zE, bArr2, bArr);
        }
        bArr = bArr2;
        return new c(iC, zE, bArr2, bArr);
    }

    private static int[] b() {
        return new int[]{0, -1, ViewCompat.MEASURED_STATE_MASK, -8421505};
    }

    private static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = a(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            if (i < 8) {
                iArr[i] = a(63, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) == 0 ? 0 : 255);
            } else {
                int i2 = i & 136;
                if (i2 == 0) {
                    iArr[i] = a(255, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 8) {
                    iArr[i] = a(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i2 == 128) {
                    iArr[i] = a(255, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i2 == 136) {
                    iArr[i] = a(255, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0215  */
    /* JADX WARN: Code duplicated, block: B:117:0x0225 A[LOOP:3: B:88:0x016c->B:117:0x0225, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a A[LOOP:2: B:41:0x00aa->B:75:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x017b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181  */
    /* JADX WARN: Code duplicated, block: B:95:0x0193  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Code duplicated, block: B:98:0x019d  */
    private static void a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        boolean z;
        int iC;
        int iC2;
        int iC3;
        byte[] bArr4;
        int i5;
        int iC4;
        int iC5;
        boolean z2;
        int iC6;
        yj yjVar = new yj(bArr);
        int i6 = i2;
        int i7 = i3;
        byte[] bArrA = null;
        byte[] bArrA2 = null;
        byte[] bArrA3 = null;
        while (yjVar.a() != 0) {
            int i8 = 8;
            int iC7 = yjVar.c(8);
            if (iC7 != 240) {
                int i9 = 4;
                int i10 = 2;
                switch (iC7) {
                    case 16:
                        if (i == 3) {
                            bArr3 = bArrA == null ? b : bArrA;
                        } else {
                            if (i == 2) {
                                bArr3 = bArrA3 == null ? a : bArrA3;
                            } else {
                                bArr2 = null;
                            }
                            i4 = i6;
                            z = false;
                            while (true) {
                                iC = yjVar.c(2);
                                if (iC == 0) {
                                    if (yjVar.e()) {
                                        iC3 = yjVar.c(3) + 3;
                                        iC = yjVar.c(2);
                                        z = z;
                                    } else if (yjVar.e()) {
                                        iC = 0;
                                    } else {
                                        iC2 = yjVar.c(2);
                                        if (iC2 != 0) {
                                            iC = 0;
                                            iC3 = 0;
                                            z = true;
                                        } else if (iC2 != 1) {
                                            z = z;
                                            iC = 0;
                                            iC3 = 2;
                                        } else if (iC2 != 2) {
                                            iC3 = yjVar.c(4) + 12;
                                            iC = yjVar.c(2);
                                            z = z;
                                        } else if (iC2 != 3) {
                                            z = z;
                                            iC = 0;
                                            iC3 = 0;
                                        } else {
                                            iC3 = yjVar.c(8) + 29;
                                            iC = yjVar.c(2);
                                            z = z;
                                        }
                                    }
                                    if (iC3 == 0 && paint != null) {
                                        if (bArr2 != 0) {
                                            iC = bArr2[iC];
                                        }
                                        paint.setColor(iArr[iC]);
                                        canvas.drawRect(i4, i7, i4 + iC3, i7 + 1, paint);
                                    }
                                    i4 += iC3;
                                    if (z) {
                                        yjVar.f();
                                        i6 = i4;
                                    } else {
                                        z = z;
                                    }
                                    break;
                                }
                                iC3 = 1;
                                if (iC3 == 0) {
                                }
                                i4 += iC3;
                                if (z) {
                                    yjVar.f();
                                    i6 = i4;
                                } else {
                                    z = z;
                                }
                            }
                        }
                        bArr2 = bArr3;
                        i4 = i6;
                        z = false;
                        while (true) {
                            iC = yjVar.c(2);
                            if (iC == 0) {
                                if (yjVar.e()) {
                                    iC3 = yjVar.c(3) + 3;
                                    iC = yjVar.c(2);
                                    z = z;
                                } else if (yjVar.e()) {
                                    iC = 0;
                                } else {
                                    iC2 = yjVar.c(2);
                                    if (iC2 != 0) {
                                        iC = 0;
                                        iC3 = 0;
                                        z = true;
                                    } else if (iC2 != 1) {
                                        z = z;
                                        iC = 0;
                                        iC3 = 2;
                                    } else if (iC2 != 2) {
                                        iC3 = yjVar.c(4) + 12;
                                        iC = yjVar.c(2);
                                        z = z;
                                    } else if (iC2 != 3) {
                                        z = z;
                                        iC = 0;
                                        iC3 = 0;
                                    } else {
                                        iC3 = yjVar.c(8) + 29;
                                        iC = yjVar.c(2);
                                        z = z;
                                    }
                                }
                                if (iC3 == 0) {
                                }
                                i4 += iC3;
                                if (z) {
                                    yjVar.f();
                                    i6 = i4;
                                } else {
                                    z = z;
                                }
                                break;
                            }
                            iC3 = 1;
                            if (iC3 == 0) {
                            }
                            i4 += iC3;
                            if (z) {
                                yjVar.f();
                                i6 = i4;
                            } else {
                                z = z;
                            }
                            break;
                        }
                        break;
                    case 17:
                        if (i == 3) {
                            bArr4 = bArrA2 == null ? c : bArrA2;
                        } else {
                            bArr4 = null;
                        }
                        int i11 = i6;
                        boolean z3 = false;
                        while (true) {
                            int iC8 = yjVar.c(i9);
                            if (iC8 == 0) {
                                if (!yjVar.e()) {
                                    int iC9 = yjVar.c(3);
                                    if (iC9 != 0) {
                                        z3 = z3;
                                        i5 = iC9 + 2;
                                        iC8 = 0;
                                    } else {
                                        iC8 = 0;
                                        z3 = true;
                                        i5 = 0;
                                    }
                                } else {
                                    if (!yjVar.e()) {
                                        iC4 = yjVar.c(i10) + i9;
                                        iC5 = yjVar.c(i9);
                                    } else {
                                        int iC10 = yjVar.c(i10);
                                        if (iC10 == 0) {
                                            iC8 = 0;
                                        } else if (iC10 == 1) {
                                            z3 = z3;
                                            iC8 = 0;
                                            i5 = 2;
                                        } else if (iC10 == i10) {
                                            iC4 = yjVar.c(i9) + 9;
                                            iC5 = yjVar.c(i9);
                                        } else if (iC10 != 3) {
                                            z3 = z3;
                                            iC8 = 0;
                                            i5 = 0;
                                        } else {
                                            iC4 = yjVar.c(i8) + 25;
                                            iC5 = yjVar.c(i9);
                                        }
                                    }
                                    z3 = z3;
                                    i5 = iC4;
                                    iC8 = iC5;
                                }
                                if (i5 == 0 && paint != null) {
                                    if (bArr4 != 0) {
                                        iC8 = bArr4[iC8];
                                    }
                                    paint.setColor(iArr[iC8]);
                                    canvas.drawRect(i11, i7, i11 + i5, i7 + 1, paint);
                                }
                                i11 += i5;
                                if (z3) {
                                    yjVar.f();
                                    i6 = i11;
                                } else {
                                    z3 = z3;
                                    i10 = 2;
                                    i9 = 4;
                                    i8 = 8;
                                }
                                break;
                            }
                            i5 = 1;
                            if (i5 == 0) {
                            }
                            i11 += i5;
                            if (z3) {
                                yjVar.f();
                                i6 = i11;
                            } else {
                                z3 = z3;
                                i10 = 2;
                                i9 = 4;
                                i8 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i12 = i6;
                        boolean z4 = false;
                        while (true) {
                            int iC11 = yjVar.c(8);
                            if (iC11 != 0) {
                                z2 = z4;
                                iC6 = 1;
                            } else if (!yjVar.e()) {
                                int iC12 = yjVar.c(7);
                                if (iC12 != 0) {
                                    z2 = z4;
                                    iC6 = iC12;
                                    iC11 = 0;
                                } else {
                                    iC11 = 0;
                                    z2 = true;
                                    iC6 = 0;
                                }
                            } else {
                                z2 = z4;
                                iC6 = yjVar.c(7);
                                iC11 = yjVar.c(8);
                            }
                            if (iC6 != 0 && paint != null) {
                                paint.setColor(iArr[iC11]);
                                canvas.drawRect(i12, i7, i12 + iC6, i7 + 1, paint);
                            }
                            i12 += iC6;
                            if (z2) {
                                i6 = i12;
                            } else {
                                z4 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iC7) {
                            case 32:
                                bArrA3 = a(4, 4, yjVar);
                                break;
                            case 33:
                                bArrA = a(4, 8, yjVar);
                                break;
                            case 34:
                                bArrA2 = a(16, 8, yjVar);
                                break;
                        }
                        break;
                }
            } else {
                i7 += 2;
                i6 = i2;
            }
        }
    }

    private static byte[] a(int i, int i2, yj yjVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) yjVar.c(i2);
        }
        return bArr;
    }

    private static final class h {
        public final int a;
        public final int b;
        public final SparseArray<f> c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();
        public b h;
        public d i;

        public h(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static final class b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    private static final class d {
        public final int a;
        public final int b;
        public final int c;
        public final SparseArray<e> d;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = sparseArray;
        }
    }

    private static final class e {
        public final int a;
        public final int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    private static final class f {
        public final int a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final SparseArray<g> k;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = sparseArray;
        }

        public final void a(f fVar) {
            SparseArray<g> sparseArray = fVar.k;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.k.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    private static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    private static final class a {
        public final int a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    private static final class c {
        public final int a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }
}
