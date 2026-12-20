package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class it implements iu, iv, Cloneable {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    ja a;
    long b;

    @Override // com.tapjoy.internal.iu
    public final iu a() {
        return this;
    }

    @Override // com.tapjoy.internal.jd, java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.je
    public final void close() {
    }

    @Override // com.tapjoy.internal.jd, java.io.Flushable
    public final void flush() {
    }

    @Override // com.tapjoy.internal.iv
    public final boolean b() {
        return this.b == 0;
    }

    @Override // com.tapjoy.internal.iv
    public final void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public final long c() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        ja jaVar = this.a.g;
        return (jaVar.c >= 8192 || !jaVar.e) ? j : j - ((long) (jaVar.c - jaVar.b));
    }

    @Override // com.tapjoy.internal.iv
    public final byte d() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        ja jaVar = this.a;
        int i = jaVar.b;
        int i2 = jaVar.c;
        int i3 = i + 1;
        byte b = jaVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = jaVar.a();
            jb.a(jaVar);
        } else {
            jaVar.b = i3;
        }
        return b;
    }

    public final int e() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        ja jaVar = this.a;
        int i = jaVar.b;
        int i2 = jaVar.c;
        if (i2 - i < 4) {
            return ((d() & 255) << 24) | ((d() & 255) << 16) | ((d() & 255) << 8) | (d() & 255);
        }
        byte[] bArr = jaVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = jaVar.a();
            jb.a(jaVar);
        } else {
            jaVar.b = i8;
        }
        return i9;
    }

    @Override // com.tapjoy.internal.iv
    public final int f() {
        return jg.a(e());
    }

    @Override // com.tapjoy.internal.iv
    public final iw b(long j) {
        return new iw(g(j));
    }

    @Override // com.tapjoy.internal.iv
    public final String c(long j) {
        Charset charset = jg.a;
        jg.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        ja jaVar = this.a;
        if (((long) jaVar.b) + j > jaVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(jaVar.a, jaVar.b, (int) j, charset);
        jaVar.b = (int) (((long) jaVar.b) + j);
        this.b -= j;
        if (jaVar.b == jaVar.c) {
            this.a = jaVar.a();
            jb.a(jaVar);
        }
        return str;
    }

    public final byte[] h() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    private byte[] g(long j) throws EOFException {
        jg.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    private void a(byte[] bArr) throws EOFException {
        int iMin;
        int i = 0;
        while (i < bArr.length) {
            int length = bArr.length - i;
            jg.a(bArr.length, i, length);
            ja jaVar = this.a;
            if (jaVar == null) {
                iMin = -1;
            } else {
                iMin = Math.min(length, jaVar.c - jaVar.b);
                System.arraycopy(jaVar.a, jaVar.b, bArr, i, iMin);
                jaVar.b += iMin;
                this.b -= (long) iMin;
                if (jaVar.b == jaVar.c) {
                    this.a = jaVar.a();
                    jb.a(jaVar);
                }
            }
            if (iMin == -1) {
                throw new EOFException();
            }
            i += iMin;
        }
    }

    @Override // com.tapjoy.internal.iv
    public final void d(long j) throws EOFException {
        while (j > 0) {
            ja jaVar = this.a;
            if (jaVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, jaVar.c - this.a.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            this.a.b += iMin;
            if (this.a.b == this.a.c) {
                ja jaVar2 = this.a;
                this.a = jaVar2.a();
                jb.a(jaVar2);
            }
        }
    }

    @Override // com.tapjoy.internal.iu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final it b(iw iwVar) {
        if (iwVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        iwVar.a(this);
        return this;
    }

    @Override // com.tapjoy.internal.iu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final it b(String str) {
        char cCharAt;
        int length = str.length();
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (length < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + length + " < 0");
        }
        if (length > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + length + " > " + str.length());
        }
        int i = 0;
        while (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                ja jaVarC = c(1);
                byte[] bArr = jaVarC.a;
                int i2 = jaVarC.c - i;
                int iMin = Math.min(length, 8192 - i2);
                int i3 = i + 1;
                bArr[i + i2] = (byte) cCharAt2;
                while (true) {
                    i = i3;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i3 = i + 1;
                    bArr[i + i2] = (byte) cCharAt;
                }
                int i4 = (i2 + i) - jaVarC.c;
                jaVarC.c += i4;
                this.b += (long) i4;
            } else {
                if (cCharAt2 < 2048) {
                    e((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    e((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    e((cCharAt2 >> '\f') | 224);
                    e(((cCharAt2 >> 6) & 63) | 128);
                    e((cCharAt2 & '?') | 128);
                } else {
                    int i5 = i + 1;
                    char cCharAt3 = i5 < length ? str.charAt(i5) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        e(63);
                        i = i5;
                    } else {
                        int i6 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        e((i6 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        e(((i6 >> 12) & 63) | 128);
                        e(((i6 >> 6) & 63) | 128);
                        e((i6 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public final it a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        jg.a(bArr.length, 0L, j);
        int i3 = i2 + 0;
        while (i < i3) {
            ja jaVarC = c(1);
            int iMin = Math.min(i3 - i, 8192 - jaVarC.c);
            System.arraycopy(bArr, i, jaVarC.a, jaVarC.c, iMin);
            i += iMin;
            jaVarC.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // com.tapjoy.internal.iu
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final it e(int i) {
        ja jaVarC = c(1);
        byte[] bArr = jaVarC.a;
        int i2 = jaVarC.c;
        jaVarC.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.tapjoy.internal.iu
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final it d(int i) {
        int iA = jg.a(i);
        ja jaVarC = c(4);
        byte[] bArr = jaVarC.a;
        int i2 = jaVarC.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((iA >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((iA >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((iA >>> 8) & 255);
        bArr[i5] = (byte) (iA & 255);
        jaVarC.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // com.tapjoy.internal.iu
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final it f(long j) {
        long jA = jg.a(j);
        ja jaVarC = c(8);
        byte[] bArr = jaVarC.a;
        int i = jaVarC.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((jA >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((jA >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((jA >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((jA >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((jA >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((jA >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((jA >>> 8) & 255);
        bArr[i8] = (byte) (jA & 255);
        jaVarC.c = i8 + 1;
        this.b += 8;
        return this;
    }

    final ja c(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        ja jaVar = this.a;
        if (jaVar == null) {
            ja jaVarA = jb.a();
            this.a = jaVarA;
            jaVarA.g = jaVarA;
            jaVarA.f = jaVarA;
            return jaVarA;
        }
        ja jaVar2 = jaVar.g;
        return (jaVar2.c + i > 8192 || !jaVar2.e) ? jaVar2.a(jb.a()) : jaVar2;
    }

    @Override // com.tapjoy.internal.jd
    public final void a(it itVar, long j) {
        ja jaVarA;
        if (itVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (itVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        jg.a(itVar.b, 0L, j);
        while (j > 0) {
            if (j < itVar.a.c - itVar.a.b) {
                ja jaVar = this.a;
                ja jaVar2 = jaVar != null ? jaVar.g : null;
                if (jaVar2 != null && jaVar2.e) {
                    if ((((long) jaVar2.c) + j) - ((long) (jaVar2.d ? 0 : jaVar2.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        itVar.a.a(jaVar2, (int) j);
                        itVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                ja jaVar3 = itVar.a;
                int i = (int) j;
                if (i <= 0 || i > jaVar3.c - jaVar3.b) {
                    throw new IllegalArgumentException();
                }
                if (i >= 1024) {
                    jaVarA = new ja(jaVar3);
                } else {
                    jaVarA = jb.a();
                    System.arraycopy(jaVar3.a, jaVar3.b, jaVarA.a, 0, i);
                }
                jaVarA.c = jaVarA.b + i;
                jaVar3.b += i;
                jaVar3.g.a(jaVarA);
                itVar.a = jaVarA;
            }
            ja jaVar4 = itVar.a;
            long j2 = jaVar4.c - jaVar4.b;
            itVar.a = jaVar4.a();
            ja jaVar5 = this.a;
            if (jaVar5 == null) {
                this.a = jaVar4;
                jaVar4.g = jaVar4;
                jaVar4.f = jaVar4;
            } else {
                ja jaVarA2 = jaVar5.g.a(jaVar4);
                if (jaVarA2.g == jaVarA2) {
                    throw new IllegalStateException();
                }
                if (jaVarA2.g.e) {
                    int i2 = jaVarA2.c - jaVarA2.b;
                    if (i2 <= (8192 - jaVarA2.g.c) + (jaVarA2.g.d ? 0 : jaVarA2.g.b)) {
                        jaVarA2.a(jaVarA2.g, i2);
                        jaVarA2.a();
                        jb.a(jaVarA2);
                    }
                }
            }
            itVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.tapjoy.internal.je
    public final long b(it itVar, long j) {
        if (itVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        itVar.a(this, j);
        return j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it)) {
            return false;
        }
        it itVar = (it) obj;
        long j = this.b;
        if (j != itVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        ja jaVar = this.a;
        ja jaVar2 = itVar.a;
        int i = jaVar.b;
        int i2 = jaVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(jaVar.c - i, jaVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (jaVar.a[i] != jaVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == jaVar.c) {
                jaVar = jaVar.f;
                i = jaVar.b;
            }
            if (i2 == jaVar2.c) {
                jaVar2 = jaVar2.f;
                i2 = jaVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final int hashCode() {
        ja jaVar = this.a;
        if (jaVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = jaVar.c;
            for (int i3 = jaVar.b; i3 < i2; i3++) {
                i = (i * 31) + jaVar.a[i3];
            }
            jaVar = jaVar.f;
        } while (jaVar != this.a);
        return i;
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final it clone() {
        it itVar = new it();
        if (this.b == 0) {
            return itVar;
        }
        ja jaVar = new ja(this.a);
        itVar.a = jaVar;
        jaVar.g = jaVar;
        jaVar.f = jaVar;
        ja jaVar2 = this.a;
        while (true) {
            jaVar2 = jaVar2.f;
            if (jaVar2 != this.a) {
                itVar.a.g.a(new ja(jaVar2));
            } else {
                itVar.b = this.b;
                return itVar;
            }
        }
    }

    @Override // com.tapjoy.internal.iv
    public final long g() {
        long jE;
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        ja jaVar = this.a;
        int i = jaVar.b;
        int i2 = jaVar.c;
        if (i2 - i < 8) {
            jE = ((((long) e()) & 4294967295L) << 32) | (4294967295L & ((long) e()));
        } else {
            byte[] bArr = jaVar.a;
            int i3 = i + 1;
            long j = (((long) bArr[i]) & 255) << 56;
            int i4 = i3 + 1;
            long j2 = j | ((((long) bArr[i3]) & 255) << 48);
            int i5 = i4 + 1;
            long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
            int i6 = i5 + 1;
            int i7 = i6 + 1;
            long j4 = j3 | ((((long) bArr[i5]) & 255) << 32) | ((((long) bArr[i6]) & 255) << 24);
            int i8 = i7 + 1;
            long j5 = j4 | ((((long) bArr[i7]) & 255) << 16);
            int i9 = i8 + 1;
            long j6 = ((((long) bArr[i8]) & 255) << 8) | j5;
            int i10 = i9 + 1;
            long j7 = (((long) bArr[i9]) & 255) | j6;
            this.b -= 8;
            if (i10 == i2) {
                this.a = jaVar.a();
                jb.a(jaVar);
            } else {
                jaVar.b = i10;
            }
            jE = j7;
        }
        return jg.a(jE);
    }

    public final String toString() {
        iw jcVar;
        long j = this.b;
        if (j <= 2147483647L) {
            int i = (int) j;
            if (i == 0) {
                jcVar = iw.b;
            } else {
                jcVar = new jc(this, i);
            }
            return jcVar.toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }
}
