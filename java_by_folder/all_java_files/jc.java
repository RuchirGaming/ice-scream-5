package com.tapjoy.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jc extends iw {
    final transient byte[][] f;
    final transient int[] g;

    jc(it itVar, int i) {
        super(null);
        jg.a(itVar.b, 0L, i);
        ja jaVar = itVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (jaVar.c == jaVar.b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += jaVar.c - jaVar.b;
            i4++;
            jaVar = jaVar.f;
        }
        this.f = new byte[i4][];
        this.g = new int[i4 * 2];
        ja jaVar2 = itVar.a;
        int i5 = 0;
        while (i2 < i) {
            this.f[i5] = jaVar2.a;
            i2 += jaVar2.c - jaVar2.b;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.g;
            iArr[i5] = i2;
            iArr[this.f.length + i5] = jaVar2.b;
            jaVar2.d = true;
            i5++;
            jaVar2 = jaVar2.f;
        }
    }

    @Override // com.tapjoy.internal.iw
    public final String a() {
        return e().a();
    }

    @Override // com.tapjoy.internal.iw
    public final String b() {
        return e().b();
    }

    @Override // com.tapjoy.internal.iw
    public final iw a(int i, int i2) {
        return e().a(i, i2);
    }

    @Override // com.tapjoy.internal.iw
    public final byte a(int i) {
        jg.a(this.g[this.f.length - 1], i, 1L);
        int iB = b(i);
        int i2 = iB == 0 ? 0 : this.g[iB - 1];
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        return bArr[iB][(i - i2) + iArr[bArr.length + iB]];
    }

    private int b(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // com.tapjoy.internal.iw
    public final int c() {
        return this.g[this.f.length - 1];
    }

    @Override // com.tapjoy.internal.iw
    public final byte[] d() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.tapjoy.internal.iw
    final void a(it itVar) {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            ja jaVar = new ja(this.f[i], i3, (i3 + i4) - i2);
            if (itVar.a == null) {
                jaVar.g = jaVar;
                jaVar.f = jaVar;
                itVar.a = jaVar;
            } else {
                itVar.a.g.a(jaVar);
            }
            i++;
            i2 = i4;
        }
        itVar.b += (long) i2;
    }

    @Override // com.tapjoy.internal.iw
    public final boolean a(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > c() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iB = b(i);
        while (i3 > 0) {
            int i4 = iB == 0 ? 0 : this.g[iB - 1];
            int iMin = Math.min(i3, ((this.g[iB] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr2 = this.f;
            if (!jg.a(bArr2[iB], (i - i4) + iArr[bArr2.length + iB], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iB++;
        }
        return true;
    }

    private iw e() {
        return new iw(d());
    }

    @Override // com.tapjoy.internal.iw
    public final boolean equals(Object obj) {
        boolean z;
        if (obj == this) {
            return true;
        }
        if (obj instanceof iw) {
            iw iwVar = (iw) obj;
            if (iwVar.c() == c()) {
                int iC = c();
                if (c() - iC < 0) {
                    z = false;
                } else {
                    int iB = b(0);
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (iC > 0) {
                            int i3 = iB == 0 ? 0 : this.g[iB - 1];
                            int iMin = Math.min(iC, ((this.g[iB] - i3) + i3) - i);
                            int[] iArr = this.g;
                            byte[][] bArr = this.f;
                            if (!iwVar.a(i2, bArr[iB], (i - i3) + iArr[bArr.length + iB], iMin)) {
                                break;
                            }
                            i += iMin;
                            i2 += iMin;
                            iC -= iMin;
                            iB++;
                        } else {
                            z = true;
                        }
                    }
                    z = false;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tapjoy.internal.iw
    public final int hashCode() {
        int i = this.d;
        if (i != 0) {
            return i;
        }
        int length = this.f.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.f[i2];
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.d = i4;
        return i4;
    }

    @Override // com.tapjoy.internal.iw
    public final String toString() {
        return e().toString();
    }
}
