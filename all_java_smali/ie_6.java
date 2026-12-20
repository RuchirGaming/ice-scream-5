package com.tapjoy.internal;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class ie {
    private static final String d = ie.class.getSimpleName();
    int a;
    int b;
    ig c;
    private int[] e;
    private final int[] f;
    private ByteBuffer g;
    private byte[] h;

    @Nullable
    private byte[] i;
    private int j;
    private int k;
    private ih l;
    private short[] m;
    private byte[] n;
    private byte[] o;
    private byte[] p;
    private int[] q;
    private a r;
    private Bitmap s;
    private boolean t;
    private int u;
    private int v;
    private int w;
    private int x;
    private boolean y;

    interface a {
        @Nonnull
        Bitmap a(int i, int i2, Bitmap.Config config);

        byte[] a(int i);

        int[] b(int i);
    }

    ie(a aVar, ig igVar, ByteBuffer byteBuffer) {
        this(aVar, igVar, byteBuffer, (byte) 0);
    }

    private ie(a aVar, ig igVar, ByteBuffer byteBuffer, byte b) {
        this(aVar);
        b(igVar, byteBuffer);
    }

    private ie(a aVar) {
        this.f = new int[256];
        this.j = 0;
        this.k = 0;
        this.r = aVar;
        this.c = new ig();
    }

    ie() {
        this(new ij());
    }

    /* JADX WARN: Code duplicated, block: B:113:0x020e A[PHI: r2
      0x020e: PHI (r2v30 int) = (r2v24 int), (r2v32 int) binds: [B:107:0x01f4, B:109:0x0203] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v33, types: [short] */
    /* JADX WARN: Type inference failed for: r4v35 */
    final synchronized Bitmap b() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        short s;
        int i8;
        if (this.c.c <= 0 || this.a < 0) {
            Integer.valueOf(this.c.c);
            Integer.valueOf(this.a);
            this.u = 1;
        }
        if (this.u != 1 && this.u != 2) {
            this.u = 0;
            Cif cif = this.c.e.get(this.a);
            int i9 = this.a - 1;
            Cif cif2 = i9 >= 0 ? this.c.e.get(i9) : null;
            int[] iArr = cif.k != null ? cif.k : this.c.a;
            this.e = iArr;
            if (iArr == null) {
                Integer.valueOf(this.a);
                this.u = 1;
                return null;
            }
            if (cif.f) {
                System.arraycopy(this.e, 0, this.f, 0, this.e.length);
                int[] iArr2 = this.f;
                this.e = iArr2;
                iArr2[cif.h] = 0;
            }
            int[] iArr3 = this.q;
            if (cif2 == null) {
                Arrays.fill(iArr3, 0);
            }
            int i10 = 3;
            if (cif2 != null && cif2.g > 0) {
                if (cif2.g == 2) {
                    if (!cif.f) {
                        i8 = this.c.l;
                        if (cif.k != null && this.c.j == cif.h) {
                        }
                        a(iArr3, cif2, i8);
                    } else if (this.a == 0) {
                        this.y = true;
                    }
                    i8 = 0;
                    a(iArr3, cif2, i8);
                } else if (cif2.g == 3) {
                    if (this.s == null) {
                        a(iArr3, cif2, 0);
                    } else {
                        int i11 = cif2.d / this.v;
                        int i12 = cif2.b / this.v;
                        int i13 = cif2.c / this.v;
                        int i14 = cif2.a / this.v;
                        this.s.getPixels(iArr3, (this.x * i12) + i14, this.x, i14, i12, i13, i11);
                    }
                }
            }
            this.j = 0;
            this.k = 0;
            if (cif != null) {
                this.g.position(cif.j);
            }
            if (cif == null) {
                i = this.c.f;
                i2 = this.c.g;
            } else {
                i = cif.c;
                i2 = cif.d;
            }
            int i15 = i * i2;
            if (this.p == null || this.p.length < i15) {
                this.p = this.r.a(i15);
            }
            if (this.m == null) {
                this.m = new short[4096];
            }
            if (this.n == null) {
                this.n = new byte[4096];
            }
            if (this.o == null) {
                this.o = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
            }
            int iD = d();
            int i16 = 1 << iD;
            int i17 = i16 + 1;
            int i18 = i16 + 2;
            int i19 = iD + 1;
            int i20 = (1 << i19) - 1;
            for (int i21 = 0; i21 < i16; i21++) {
                this.m[i21] = 0;
                this.n[i21] = (byte) i21;
            }
            int i22 = -1;
            int i23 = i19;
            int i24 = i18;
            int i25 = i20;
            int i26 = 0;
            int iE = 0;
            int i27 = 0;
            int i28 = 0;
            int i29 = 0;
            int i30 = 0;
            int i31 = -1;
            int i32 = 0;
            int i33 = 0;
            while (i26 < i15) {
                if (iE == 0) {
                    iE = e();
                    if (iE <= 0) {
                        this.u = i10;
                        break;
                    }
                    i29 = 0;
                }
                i28 += (this.h[i29] & 255) << i27;
                i29++;
                iE += i22;
                int i34 = i27 + 8;
                i31 = i31;
                i32 = i32;
                i24 = i24;
                i23 = i23;
                while (true) {
                    if (i34 < i23) {
                        i27 = i34;
                        i22 = -1;
                        i10 = 3;
                        break;
                    }
                    int i35 = i19;
                    int i36 = i28 & i25;
                    i28 >>= i23;
                    i34 -= i23;
                    if (i36 != i16) {
                        if (i36 > i24) {
                            i7 = i34;
                            this.u = 3;
                        } else {
                            i7 = i34;
                            if (i36 != i17) {
                                if (i31 == -1) {
                                    this.o[i33] = this.n[i36];
                                    i31 = i36;
                                    i33++;
                                    i34 = i7;
                                    i32 = i31;
                                    i19 = i35;
                                } else {
                                    if (i36 >= i24) {
                                        this.o[i33] = (byte) i32;
                                        s = i31;
                                        i33++;
                                    } else {
                                        s = i36;
                                    }
                                    while (s >= i16) {
                                        this.o[i33] = this.n[s];
                                        s = this.m[s];
                                        i33++;
                                        i36 = i36;
                                    }
                                    int i37 = i36;
                                    i32 = this.n[s] & 255;
                                    int i38 = i33 + 1;
                                    byte b = (byte) i32;
                                    this.o[i33] = b;
                                    if (i24 < 4096) {
                                        this.m[i24] = (short) i31;
                                        this.n[i24] = b;
                                        i24++;
                                        if ((i24 & i25) == 0) {
                                            if (i24 < 4096) {
                                                i23++;
                                                i25 += i24;
                                            }
                                        }
                                    }
                                    i33 = i38;
                                    while (i33 > 0) {
                                        i33--;
                                        this.p[i30] = this.o[i33];
                                        i26++;
                                        i30++;
                                    }
                                    i19 = i35;
                                    i34 = i7;
                                    i31 = i37;
                                }
                            }
                        }
                        i19 = i35;
                        i27 = i7;
                        i22 = -1;
                        i10 = 3;
                        break;
                    }
                    i24 = i18;
                    i25 = i20;
                    i23 = i35;
                    i19 = i23;
                    i31 = -1;
                }
            }
            for (int i39 = i30; i39 < i15; i39++) {
                this.p[i39] = 0;
            }
            int i40 = cif.d / this.v;
            int i41 = cif.b / this.v;
            int i42 = cif.c / this.v;
            int i43 = cif.a / this.v;
            boolean z = this.a == 0;
            int i44 = 0;
            int i45 = 1;
            int i46 = 0;
            int i47 = 8;
            while (i46 < i40) {
                if (cif.e) {
                    if (i44 >= i40) {
                        i45++;
                        if (i45 == 2) {
                            i44 = 4;
                        } else if (i45 == 3) {
                            i44 = 2;
                            i47 = 4;
                        } else if (i45 == 4) {
                            i44 = 1;
                            i47 = 2;
                        }
                    }
                    i3 = i44 + i47;
                } else {
                    i3 = i44;
                    i44 = i46;
                }
                int i48 = i44 + i41;
                if (i48 < this.w) {
                    int i49 = i48 * this.x;
                    int i50 = i49 + i43;
                    int i51 = i50 + i42;
                    if (this.x + i49 < i51) {
                        i51 = this.x + i49;
                    }
                    int i52 = this.v * i46 * cif.c;
                    int i53 = ((i51 - i50) * this.v) + i52;
                    while (i50 < i51) {
                        int i54 = i41;
                        if (this.v == 1) {
                            i6 = this.e[this.p[i52] & 255];
                            i4 = i42;
                            i5 = i43;
                        } else {
                            int i55 = cif.c;
                            i4 = i42;
                            int i56 = i52;
                            int i57 = 0;
                            int i58 = 0;
                            int i59 = 0;
                            int i60 = 0;
                            int i61 = 0;
                            while (i56 < this.v + i52 && i56 < this.p.length && i56 < i53) {
                                int i62 = i43;
                                int i63 = this.e[this.p[i56] & 255];
                                if (i63 != 0) {
                                    i57 += (i63 >> 24) & 255;
                                    i58 += (i63 >> 16) & 255;
                                    i59 += (i63 >> 8) & 255;
                                    i60 += i63 & 255;
                                    i61++;
                                }
                                i56++;
                                i43 = i62;
                            }
                            i5 = i43;
                            int i64 = i55 + i52;
                            for (int i65 = i64; i65 < this.v + i64 && i65 < this.p.length && i65 < i53; i65++) {
                                int i66 = this.e[this.p[i65] & 255];
                                if (i66 != 0) {
                                    i57 += (i66 >> 24) & 255;
                                    i58 += (i66 >> 16) & 255;
                                    i59 += (i66 >> 8) & 255;
                                    i60 += i66 & 255;
                                    i61++;
                                }
                            }
                            i6 = i61 == 0 ? 0 : ((i57 / i61) << 24) | ((i58 / i61) << 16) | ((i59 / i61) << 8) | (i60 / i61);
                        }
                        if (i6 != 0) {
                            iArr3[i50] = i6;
                        } else if (!this.y && z) {
                            this.y = true;
                        }
                        i52 += this.v;
                        i50++;
                        i41 = i54;
                        i42 = i4;
                        i43 = i5;
                    }
                }
                i46++;
                i44 = i3;
                i40 = i40;
                i41 = i41;
                i42 = i42;
                i43 = i43;
            }
            if (this.t && (cif.g == 0 || cif.g == 1)) {
                if (this.s == null) {
                    this.s = f();
                }
                this.s.setPixels(iArr3, 0, this.x, 0, 0, this.x, this.w);
            }
            Bitmap bitmapF = f();
            bitmapF.setPixels(iArr3, 0, this.x, 0, 0, this.x, this.w);
            return bitmapF;
        }
        Integer.valueOf(this.u);
        return null;
    }

    private synchronized void a(ig igVar, byte[] bArr) {
        a(igVar, ByteBuffer.wrap(bArr));
    }

    private synchronized void a(ig igVar, ByteBuffer byteBuffer) {
        b(igVar, byteBuffer);
    }

    private synchronized void b(ig igVar, ByteBuffer byteBuffer) {
        int iHighestOneBit = Integer.highestOneBit(1);
        this.u = 0;
        this.c = igVar;
        this.y = false;
        this.a = -1;
        this.b = 0;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.g = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.g.order(ByteOrder.LITTLE_ENDIAN);
        this.t = false;
        Iterator<Cif> it = igVar.e.iterator();
        while (it.hasNext()) {
            if (it.next().g == 3) {
                this.t = true;
                break;
            }
        }
        this.v = iHighestOneBit;
        this.x = igVar.f / iHighestOneBit;
        this.w = igVar.g / iHighestOneBit;
        this.p = this.r.a(igVar.f * igVar.g);
        this.q = this.r.b(this.x * this.w);
    }

    private void a(int[] iArr, Cif cif, int i) {
        int i2 = cif.d / this.v;
        int i3 = cif.b / this.v;
        int i4 = cif.c / this.v;
        int i5 = cif.a / this.v;
        int i6 = this.x;
        int i7 = (i3 * i6) + i5;
        int i8 = (i2 * i6) + i7;
        while (i7 < i8) {
            int i9 = i7 + i4;
            for (int i10 = i7; i10 < i9; i10++) {
                iArr[i10] = i;
            }
            i7 += this.x;
        }
    }

    private void c() {
        if (this.j > this.k) {
            return;
        }
        if (this.i == null) {
            this.i = this.r.a(16384);
        }
        this.k = 0;
        int iMin = Math.min(this.g.remaining(), 16384);
        this.j = iMin;
        this.g.get(this.i, 0, iMin);
    }

    private int d() {
        try {
            c();
            byte[] bArr = this.i;
            int i = this.k;
            this.k = i + 1;
            return bArr[i] & 255;
        } catch (Exception unused) {
            this.u = 1;
            return 0;
        }
    }

    private int e() {
        int iD = d();
        if (iD > 0) {
            try {
                if (this.h == null) {
                    this.h = this.r.a(255);
                }
                int i = this.j - this.k;
                if (i >= iD) {
                    System.arraycopy(this.i, this.k, this.h, 0, iD);
                    this.k += iD;
                } else if (this.g.remaining() + i >= iD) {
                    System.arraycopy(this.i, this.k, this.h, 0, i);
                    this.k = this.j;
                    c();
                    int i2 = iD - i;
                    System.arraycopy(this.i, 0, this.h, i, i2);
                    this.k += i2;
                } else {
                    this.u = 1;
                }
            } catch (Exception unused) {
                this.u = 1;
            }
        }
        return iD;
    }

    private Bitmap f() {
        Bitmap bitmapA = this.r.a(this.x, this.w, this.y ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565);
        a(bitmapA);
        return bitmapA;
    }

    private static void a(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap.setHasAlpha(true);
        }
    }

    final boolean a() {
        if (-1 >= this.c.c) {
            return false;
        }
        this.a = -1;
        return true;
    }

    final synchronized int a(byte[] bArr) {
        if (this.l == null) {
            this.l = new ih();
        }
        ig igVarA = this.l.a(bArr).a();
        this.c = igVarA;
        if (bArr != null) {
            a(igVarA, bArr);
        }
        return this.u;
    }
}
