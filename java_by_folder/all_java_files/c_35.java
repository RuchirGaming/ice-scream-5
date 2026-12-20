package com.bytedance.sdk.a.a;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class c implements d, e, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    o a;
    long b;

    @Override // com.bytedance.sdk.a.a.d, com.bytedance.sdk.a.a.e
    public c c() {
        return this;
    }

    @Override // com.bytedance.sdk.a.a.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c u() {
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d, com.bytedance.sdk.a.a.r, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final long b() {
        return this.b;
    }

    @Override // com.bytedance.sdk.a.a.e
    public boolean e() {
        return this.b == 0;
    }

    @Override // com.bytedance.sdk.a.a.e
    public void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // com.bytedance.sdk.a.a.e
    public InputStream f() {
        return new InputStream() { // from class: com.bytedance.sdk.a.a.c.1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (c.this.b > 0) {
                    return c.this.h() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return c.this.a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(c.this.b, 2147483647L);
            }

            public String toString() {
                return c.this + ".inputStream()";
            }
        };
    }

    public final c a(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        u.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.b += j2;
        o oVar = this.a;
        while (j >= oVar.c - oVar.b) {
            j -= (long) (oVar.c - oVar.b);
            oVar = oVar.f;
        }
        while (j2 > 0) {
            o oVarA = oVar.a();
            oVarA.b = (int) (((long) oVarA.b) + j);
            oVarA.c = Math.min(oVarA.b + ((int) j2), oVarA.c);
            o oVar2 = cVar.a;
            if (oVar2 == null) {
                oVarA.g = oVarA;
                oVarA.f = oVarA;
                cVar.a = oVarA;
            } else {
                oVar2.g.a(oVarA);
            }
            j2 -= (long) (oVarA.c - oVarA.b);
            oVar = oVar.f;
            j = 0;
        }
        return this;
    }

    public final long g() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.g;
        return (oVar.c >= 8192 || !oVar.e) ? j : j - ((long) (oVar.c - oVar.b));
    }

    @Override // com.bytedance.sdk.a.a.e
    public byte h() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        int i3 = i + 1;
        byte b = oVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i3;
        }
        return b;
    }

    public final byte b(long j) {
        u.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j > j) {
            o oVar = this.a;
            while (true) {
                long j3 = oVar.c - oVar.b;
                if (j >= j3) {
                    j -= j3;
                    oVar = oVar.f;
                } else {
                    return oVar.a[oVar.b + ((int) j)];
                }
            }
        } else {
            long j4 = j - j2;
            o oVar2 = this.a;
            do {
                oVar2 = oVar2.g;
                j4 += (long) (oVar2.c - oVar2.b);
            } while (j4 < 0);
            return oVar2.a[oVar2.b + ((int) j4)];
        }
    }

    @Override // com.bytedance.sdk.a.a.e
    public short i() {
        if (this.b < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 2) {
            return (short) (((h() & 255) << 8) | (h() & 255));
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.b -= 2;
        if (i4 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i4;
        }
        return (short) i5;
    }

    @Override // com.bytedance.sdk.a.a.e
    public int j() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 4) {
            return ((h() & 255) << 24) | ((h() & 255) << 16) | ((h() & 255) << 8) | (h() & 255);
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = oVar.b();
            p.a(oVar);
        } else {
            oVar.b = i8;
        }
        return i9;
    }

    @Override // com.bytedance.sdk.a.a.e
    public short k() {
        return u.a(i());
    }

    @Override // com.bytedance.sdk.a.a.e
    public int l() {
        return u.a(j());
    }

    @Override // com.bytedance.sdk.a.a.e
    public long m() {
        int i;
        int i2;
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i3 = 0;
        long j = 0;
        boolean z = false;
        do {
            o oVar = this.a;
            byte[] bArr = oVar.a;
            int i4 = oVar.b;
            int i5 = oVar.c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b < 48 || b > 57) {
                    if (b >= 97 && b <= 102) {
                        i = b - 97;
                    } else {
                        if (b < 65 || b > 70) {
                            if (i3 != 0) {
                                z = true;
                                break;
                            }
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                        }
                        i = b - 65;
                    }
                    i2 = i + 10;
                } else {
                    i2 = b - 48;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new c().k(j).i((int) b).o());
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i3;
        return j;
    }

    public f n() {
        return new f(q());
    }

    @Override // com.bytedance.sdk.a.a.e
    public f c(long j) throws EOFException {
        return new f(g(j));
    }

    public String o() {
        try {
            return a(this.b, u.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String d(long j) throws EOFException {
        return a(j, u.a);
    }

    @Override // com.bytedance.sdk.a.a.e
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        o oVar = this.a;
        if (((long) oVar.b) + j > oVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(oVar.a, oVar.b, (int) j, charset);
        oVar.b = (int) (((long) oVar.b) + j);
        this.b -= j;
        if (oVar.b == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    @Override // com.bytedance.sdk.a.a.e
    public String p() throws EOFException {
        return e(Long.MAX_VALUE);
    }

    @Override // com.bytedance.sdk.a.a.e
    public String e(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return f(jA);
        }
        if (j2 < b() && b(j2 - 1) == 13 && b(j2) == 10) {
            return f(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, b()));
        throw new EOFException("\\n not found: limit=" + Math.min(b(), j) + " content=" + cVar.n().e() + Typography.ellipsis);
    }

    String f(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (b(j2) == 13) {
                String strD = d(j2);
                h(2L);
                return strD;
            }
        }
        String strD2 = d(j);
        h(1L);
        return strD2;
    }

    public byte[] q() {
        try {
            return g(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.bytedance.sdk.a.a.e
    public byte[] g(long j) throws EOFException {
        u.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    @Override // com.bytedance.sdk.a.a.e
    public void a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        u.a(bArr.length, i, i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i, iMin);
        oVar.b += iMin;
        this.b -= (long) iMin;
        if (oVar.b == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, iMin);
        oVar.b += iMin;
        this.b -= (long) iMin;
        if (oVar.b == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return iMin;
    }

    public final void r() {
        try {
            h(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.bytedance.sdk.a.a.e
    public void h(long j) throws EOFException {
        while (j > 0) {
            o oVar = this.a;
            if (oVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, oVar.c - this.a.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            this.a.b += iMin;
            if (this.a.b == this.a.c) {
                o oVar2 = this.a;
                this.a = oVar2.b();
                p.a(oVar2);
            }
        }
    }

    public c a(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.a(this);
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c b(String str) {
        return a(str, 0, str.length());
    }

    public c a(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                o oVarE = e(1);
                byte[] bArr = oVarE.a;
                int i3 = oVarE.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt;
                while (i4 < iMin) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) cCharAt2;
                    i4++;
                }
                int i5 = (i3 + i4) - oVarE.c;
                oVarE.c += i5;
                this.b += (long) i5;
                i = i4;
            } else {
                if (cCharAt < 2048) {
                    i((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                    i((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i((cCharAt >> '\f') | 224);
                    i(((cCharAt >> 6) & 63) | 128);
                    i((cCharAt & '?') | 128);
                } else {
                    int i6 = i + 1;
                    char cCharAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        i(63);
                        i = i6;
                    } else {
                        int i7 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        i((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        i(((i7 >> 12) & 63) | 128);
                        i(((i7 >> 6) & 63) | 128);
                        i((i7 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public c a(int i) {
        if (i < 128) {
            i(i);
        } else if (i < 2048) {
            i((i >> 6) | PsExtractor.AUDIO_STREAM);
            i((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                i(63);
            } else {
                i((i >> 12) | 224);
                i(((i >> 6) & 63) | 128);
                i((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            i((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            i(((i >> 12) & 63) | 128);
            i(((i >> 6) & 63) | 128);
            i((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(u.a)) {
                return a(str, i, i2);
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return c(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c c(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return c(bArr, 0, bArr.length);
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        u.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            o oVarE = e(1);
            int iMin = Math.min(i3 - i, 8192 - oVarE.c);
            System.arraycopy(bArr, i, oVarE.a, oVarE.c, iMin);
            i += iMin;
            oVarE.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            o oVarE = e(1);
            int iMin = Math.min(i, 8192 - oVarE.c);
            byteBuffer.get(oVarE.a, oVarE.c, iMin);
            i -= iMin;
            oVarE.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    public long a(s sVar) throws IOException {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jA = sVar.a(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jA == -1) {
                return j;
            }
            j += jA;
        }
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c i(int i) {
        o oVarE = e(1);
        byte[] bArr = oVarE.a;
        int i2 = oVarE.c;
        oVarE.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c h(int i) {
        o oVarE = e(2);
        byte[] bArr = oVarE.a;
        int i2 = oVarE.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        oVarE.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c g(int i) {
        o oVarE = e(4);
        byte[] bArr = oVarE.a;
        int i2 = oVarE.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        oVarE.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public c l(long j) {
        if (j == 0) {
            return i(48);
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return b("-9223372036854775808");
            }
            z = true;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i = 2;
                }
            } else if (j < 1000000) {
                i = j < 100000 ? 5 : 6;
            } else {
                i = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i = j < C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i = 13;
            } else {
                i = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i = j < 10000000000000000L ? 16 : 17;
        } else {
            i = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i++;
        }
        o oVarE = e(i);
        byte[] bArr = oVarE.a;
        int i2 = oVarE.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        oVarE.c += i;
        this.b += (long) i;
        return this;
    }

    @Override // com.bytedance.sdk.a.a.d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public c k(long j) {
        if (j == 0) {
            return i(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o oVarE = e(iNumberOfTrailingZeros);
        byte[] bArr = oVarE.a;
        int i = oVarE.c;
        for (int i2 = (oVarE.c + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        oVarE.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    o e(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.a;
        if (oVar == null) {
            o oVarA = p.a();
            this.a = oVarA;
            oVarA.g = oVarA;
            oVarA.f = oVarA;
            return oVarA;
        }
        o oVar2 = oVar.g;
        return (oVar2.c + i > 8192 || !oVar2.e) ? oVar2.a(p.a()) : oVar2;
    }

    @Override // com.bytedance.sdk.a.a.r
    public void a_(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        u.a(cVar.b, 0L, j);
        while (j > 0) {
            if (j < cVar.a.c - cVar.a.b) {
                o oVar = this.a;
                o oVar2 = oVar != null ? oVar.g : null;
                if (oVar2 != null && oVar2.e) {
                    if ((((long) oVar2.c) + j) - ((long) (oVar2.d ? 0 : oVar2.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        cVar.a.a(oVar2, (int) j);
                        cVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                cVar.a = cVar.a.a((int) j);
            }
            o oVar3 = cVar.a;
            long j2 = oVar3.c - oVar3.b;
            cVar.a = oVar3.b();
            o oVar4 = this.a;
            if (oVar4 == null) {
                this.a = oVar3;
                oVar3.g = oVar3;
                oVar3.f = oVar3;
            } else {
                oVar4.g.a(oVar3).c();
            }
            cVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // com.bytedance.sdk.a.a.s
    public long a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        cVar.a_(this, j);
        return j;
    }

    @Override // com.bytedance.sdk.a.a.e
    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public long a(byte b, long j, long j2) {
        o oVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (oVar = this.a) == null) {
            return -1L;
        }
        long j5 = this.b;
        if (j5 - j < j) {
            while (j5 > j) {
                oVar = oVar.g;
                j5 -= (long) (oVar.c - oVar.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (oVar.c - oVar.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                oVar = oVar.f;
                j3 = j6;
            }
            j5 = j3;
        }
        long j7 = j;
        while (j5 < j4) {
            byte[] bArr = oVar.a;
            int iMin = (int) Math.min(oVar.c, (((long) oVar.b) + j4) - j5);
            for (int i = (int) ((((long) oVar.b) + j7) - j5); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - oVar.b)) + j5;
                }
            }
            j5 += (long) (oVar.c - oVar.b);
            oVar = oVar.f;
            j7 = j5;
        }
        return -1L;
    }

    @Override // com.bytedance.sdk.a.a.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.g());
    }

    public boolean a(long j, f fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || fVar.g() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (b(((long) i3) + j) != fVar.a(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.a.a.r
    public t a() {
        return t.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.b;
        int i2 = oVar2.b;
        while (j2 < this.b) {
            long jMin = Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oVar.a[i] != oVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oVar.c) {
                oVar = oVar.f;
                i = oVar.b;
            }
            if (i2 == oVar2.c) {
                oVar2 = oVar2.f;
                i2 = oVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f;
        } while (oVar != this.a);
        return i;
    }

    public String toString() {
        return t().toString();
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o oVarA = this.a.a();
        cVar.a = oVarA;
        oVarA.g = oVarA;
        oVarA.f = oVarA;
        o oVar = this.a;
        while (true) {
            oVar = oVar.f;
            if (oVar != this.a) {
                cVar.a.g.a(oVar.a());
            } else {
                cVar.b = this.b;
                return cVar;
            }
        }
    }

    public final f t() {
        long j = this.b;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        return f((int) j);
    }

    public final f f(int i) {
        if (i == 0) {
            return f.b;
        }
        return new q(this, i);
    }
}
