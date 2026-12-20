package com.yandex.metrica.impl.ob;

import com.google.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1336a {
    private final byte[] a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int h;
    private int g = Integer.MAX_VALUE;
    private int i = 64;
    private int j = 67108864;

    private C1336a(byte[] bArr, int i, int i2) {
        this.a = bArr;
        this.b = i;
        this.c = i2 + i;
        this.e = i;
    }

    public static long a(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C1336a a(byte[] bArr, int i, int i2) {
        return new C1336a(bArr, i, i2);
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    private void v() {
        int i = this.c + this.d;
        this.c = i;
        int i2 = this.g;
        if (i <= i2) {
            this.d = 0;
            return;
        }
        int i3 = i - i2;
        this.d = i3;
        this.c = i - i3;
    }

    public int b() {
        return this.e - this.b;
    }

    public void c(int i) {
        this.g = i;
        v();
    }

    public boolean d() throws IOException {
        return m() != 0;
    }

    public byte[] e() throws IOException {
        int iM = m();
        int i = this.c;
        int i2 = this.e;
        if (iM > i - i2 || iM <= 0) {
            return e(iM);
        }
        byte[] bArr = new byte[iM];
        System.arraycopy(this.a, i2, bArr, 0, iM);
        this.e += iM;
        return bArr;
    }

    public double f() throws IOException {
        return Double.longBitsToDouble(l());
    }

    public boolean g(int i) throws IOException {
        int iB = C1497g.b(i);
        if (iB == 0) {
            h();
            return true;
        }
        if (iB == 1) {
            l();
            return true;
        }
        if (iB == 2) {
            h(m());
            return true;
        }
        if (iB == 3) {
            u();
            a(C1497g.a(C1497g.a(i), 4));
            return true;
        }
        if (iB == 4) {
            return false;
        }
        if (iB != 5) {
            throw C1417d.c();
        }
        k();
        return true;
    }

    public int h() throws IOException {
        return m();
    }

    public long i() throws IOException {
        return n();
    }

    public byte j() throws IOException {
        int i = this.e;
        if (i == this.c) {
            throw C1417d.g();
        }
        byte[] bArr = this.a;
        this.e = i + 1;
        return bArr[i];
    }

    public int k() throws IOException {
        return (j() & 255) | ((j() & 255) << 8) | ((j() & 255) << 16) | ((j() & 255) << 24);
    }

    public long l() throws IOException {
        byte bJ = j();
        return ((((long) j()) & 255) << 8) | (((long) bJ) & 255) | ((((long) j()) & 255) << 16) | ((((long) j()) & 255) << 24) | ((((long) j()) & 255) << 32) | ((((long) j()) & 255) << 40) | ((((long) j()) & 255) << 48) | ((((long) j()) & 255) << 56);
    }

    public int m() throws IOException {
        int i;
        byte bJ = j();
        if (bJ >= 0) {
            return bJ;
        }
        int i2 = bJ & 127;
        byte bJ2 = j();
        if (bJ2 >= 0) {
            i = bJ2 << 7;
        } else {
            i2 |= (bJ2 & 127) << 7;
            byte bJ3 = j();
            if (bJ3 >= 0) {
                i = bJ3 << Ascii.SO;
            } else {
                i2 |= (bJ3 & 127) << 14;
                byte bJ4 = j();
                if (bJ4 < 0) {
                    int i3 = i2 | ((bJ4 & 127) << 21);
                    byte bJ5 = j();
                    int i4 = i3 | (bJ5 << Ascii.FS);
                    if (bJ5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        if (j() >= 0) {
                            return i4;
                        }
                    }
                    throw C1417d.d();
                }
                i = bJ4 << Ascii.NAK;
            }
        }
        return i2 | i;
    }

    public long n() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bJ = j();
            j |= ((long) (bJ & 127)) << i;
            if ((bJ & 128) == 0) {
                return j;
            }
        }
        throw C1417d.d();
    }

    public int o() throws IOException {
        return b(m());
    }

    public long p() throws IOException {
        return a(n());
    }

    public String q() throws IOException {
        int iM = m();
        int i = this.c;
        int i2 = this.e;
        if (iM > i - i2 || iM <= 0) {
            return new String(e(iM), com.google.android.exoplayer2.C.UTF8_NAME);
        }
        String str = new String(this.a, i2, iM, com.google.android.exoplayer2.C.UTF8_NAME);
        this.e += iM;
        return str;
    }

    public int r() throws IOException {
        if (c()) {
            this.f = 0;
            return 0;
        }
        int iM = m();
        this.f = iM;
        if (iM != 0) {
            return iM;
        }
        throw C1417d.b();
    }

    public int s() throws IOException {
        return m();
    }

    public long t() throws IOException {
        return n();
    }

    public void u() throws IOException {
        int iR;
        do {
            iR = r();
            if (iR == 0) {
                return;
            }
        } while (g(iR));
    }

    public void a(int i) throws C1417d {
        if (this.f != i) {
            throw C1417d.a();
        }
    }

    public int d(int i) throws C1417d {
        if (i < 0) {
            throw C1417d.e();
        }
        int i2 = i + this.e;
        int i3 = this.g;
        if (i2 > i3) {
            throw C1417d.g();
        }
        this.g = i2;
        v();
        return i3;
    }

    public void f(int i) {
        int i2 = this.e;
        int i3 = this.b;
        if (i > i2 - i3) {
            throw new IllegalArgumentException("Position " + i + " is beyond current " + (this.e - this.b));
        }
        if (i >= 0) {
            this.e = i3 + i;
            return;
        }
        throw new IllegalArgumentException("Bad position " + i);
    }

    public void h(int i) throws IOException {
        if (i < 0) {
            throw C1417d.e();
        }
        int i2 = this.e;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 > i4) {
            h(i4 - i2);
            throw C1417d.g();
        }
        if (i > this.c - i2) {
            throw C1417d.g();
        }
        this.e = i3;
    }

    public boolean c() {
        return this.e == this.c;
    }

    public void a(AbstractC1443e abstractC1443e) throws IOException {
        int iM = m();
        if (this.h < this.i) {
            int iD = d(iM);
            this.h++;
            abstractC1443e.a(this);
            a(0);
            this.h--;
            c(iD);
            return;
        }
        throw C1417d.f();
    }

    public byte[] e(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.e;
            int i3 = i2 + i;
            int i4 = this.g;
            if (i3 <= i4) {
                if (i <= this.c - i2) {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.a, i2, bArr, 0, i);
                    this.e += i;
                    return bArr;
                }
                throw C1417d.g();
            }
            h(i4 - i2);
            throw C1417d.g();
        }
        throw C1417d.e();
    }

    public float g() throws IOException {
        return Float.intBitsToFloat(k());
    }

    public int a() {
        int i = this.g;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.e;
    }
}
