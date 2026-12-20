package com.yandex.mobile.ads.impl;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class tp {
    private final wb a;
    private final int b;
    private final yk c = new yk(32);
    private a d;
    private a e;
    private a f;
    private long g;

    public tp(wb wbVar) {
        this.a = wbVar;
        this.b = wbVar.c();
        a aVar = new a(0L, this.b);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    public final void a() {
        a aVarA = this.d;
        if (aVarA.c) {
            boolean z = this.f.c;
            int i = (z ? 1 : 0) + (((int) (this.f.a - aVarA.a)) / this.b);
            wa[] waVarArr = new wa[i];
            for (int i2 = 0; i2 < i; i2++) {
                waVarArr[i2] = aVarA.d;
                aVarA = aVarA.a();
            }
            this.a.a(waVarArr);
        }
        a aVar = new a(0L, this.b);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.a.b();
    }

    public final void b() {
        this.e = this.d;
    }

    public final void a(ne neVar, tq.a aVar) {
        int iH;
        if (neVar.h()) {
            long j = aVar.b;
            this.c.a(1);
            a(j, this.c.a, 1);
            long j2 = j + 1;
            byte b = this.c.a[0];
            boolean z = (b & 128) != 0;
            int i = b & 127;
            nb nbVar = neVar.a;
            if (nbVar.a == null) {
                nbVar.a = new byte[16];
            } else {
                Arrays.fill(nbVar.a, (byte) 0);
            }
            a(j2, nbVar.a, i);
            long j3 = j2 + ((long) i);
            if (z) {
                this.c.a(2);
                a(j3, this.c.a, 2);
                j3 += 2;
                iH = this.c.h();
            } else {
                iH = 1;
            }
            int[] iArr = nbVar.d;
            if (iArr == null || iArr.length < iH) {
                iArr = new int[iH];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = nbVar.e;
            if (iArr3 == null || iArr3.length < iH) {
                iArr3 = new int[iH];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i2 = iH * 6;
                this.c.a(i2);
                a(j3, this.c.a, i2);
                j3 += (long) i2;
                this.c.c(0);
                for (int i3 = 0; i3 < iH; i3++) {
                    iArr2[i3] = this.c.h();
                    iArr4[i3] = this.c.u();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = aVar.a - ((int) (j3 - aVar.b));
            }
            op.a aVar2 = aVar.c;
            nbVar.a(iH, iArr2, iArr4, aVar2.b, nbVar.a, aVar2.a, aVar2.c, aVar2.d);
            int i4 = (int) (j3 - aVar.b);
            aVar.b += (long) i4;
            aVar.a -= i4;
        }
        if (neVar.e()) {
            this.c.a(4);
            a(aVar.b, this.c.a, 4);
            int iU = this.c.u();
            aVar.b += 4;
            aVar.a -= 4;
            neVar.d(iU);
            a(aVar.b, neVar.b, iU);
            aVar.b += (long) iU;
            aVar.a -= iU;
            int i5 = aVar.a;
            if (neVar.e == null || neVar.e.capacity() < i5) {
                neVar.e = ByteBuffer.allocate(i5);
            } else {
                neVar.e.clear();
            }
            a(aVar.b, neVar.e, aVar.a);
            return;
        }
        neVar.d(aVar.a);
        a(aVar.b, neVar.b, aVar.a);
    }

    public final void a(long j) {
        if (j == -1) {
            return;
        }
        while (j >= this.d.b) {
            this.a.a(this.d.d);
            this.d = this.d.a();
        }
        if (this.e.a < this.d.a) {
            this.e = this.d;
        }
    }

    public final long c() {
        return this.g;
    }

    public final int a(oc ocVar, int i, boolean z) throws InterruptedException, IOException {
        int iA = ocVar.a(this.f.d.a, this.f.a(this.g), a(i));
        if (iA != -1) {
            b(iA);
            return iA;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void a(yk ykVar, int i) {
        while (i > 0) {
            int iA = a(i);
            ykVar.a(this.f.d.a, this.f.a(this.g), iA);
            i -= iA;
            b(iA);
        }
    }

    private void a(long j, ByteBuffer byteBuffer, int i) {
        b(j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (this.e.b - j));
            byteBuffer.put(this.e.d.a, this.e.a(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == this.e.b) {
                this.e = this.e.e;
            }
        }
    }

    private void a(long j, byte[] bArr, int i) {
        b(j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (this.e.b - j));
            System.arraycopy(this.e.d.a, this.e.a(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == this.e.b) {
                this.e = this.e.e;
            }
        }
    }

    private void b(long j) {
        while (j >= this.e.b) {
            this.e = this.e.e;
        }
    }

    private int a(int i) {
        if (!this.f.c) {
            this.f.a(this.a.a(), new a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }

    private void b(int i) {
        long j = this.g + ((long) i);
        this.g = j;
        if (j == this.f.b) {
            this.f = this.f.e;
        }
    }

    private static final class a {
        public final long a;
        public final long b;
        public boolean c;
        public wa d;
        public a e;

        public a(long j, int i) {
            this.a = j;
            this.b = j + ((long) i);
        }

        public final void a(wa waVar, a aVar) {
            this.d = waVar;
            this.e = aVar;
            this.c = true;
        }

        public final int a(long j) {
            return ((int) (j - this.a)) + this.d.b;
        }

        public final a a() {
            this.d = null;
            a aVar = this.e;
            this.e = null;
            return aVar;
        }
    }
}
