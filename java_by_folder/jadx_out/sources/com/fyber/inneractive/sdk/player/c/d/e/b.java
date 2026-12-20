package com.fyber.inneractive.sdk.player.c.d.e;

import com.fyber.inneractive.sdk.player.c.d.m;
import com.fyber.inneractive.sdk.player.c.k.t;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class b extends h {
    com.fyber.inneractive.sdk.player.c.k.e a;
    private a d;

    b() {
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final void a(boolean z) {
        super.a(z);
        if (z) {
            this.a = null;
            this.d = null;
        }
    }

    private static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final long a(com.fyber.inneractive.sdk.player.c.k.k kVar) {
        int i;
        int i2;
        int i3;
        int i4;
        if (!a(kVar.a)) {
            return -1L;
        }
        int i5 = (kVar.a[2] & 255) >> 4;
        switch (i5) {
            case 1:
                i = PsExtractor.AUDIO_STREAM;
                return i;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = 576;
                i3 = i5 - 2;
                i = i2 << i3;
                return i;
            case 6:
            case 7:
                kVar.d(4);
                long j = kVar.a[kVar.b];
                int i6 = 7;
                while (true) {
                    if (i6 >= 0) {
                        int i7 = 1 << i6;
                        if ((((long) i7) & j) != 0) {
                            i6--;
                        } else if (i6 < 6) {
                            j &= (long) (i7 - 1);
                            i4 = 7 - i6;
                        } else if (i6 == 7) {
                            i4 = 1;
                        }
                    }
                    i4 = 0;
                }
                if (i4 == 0) {
                    throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j);
                }
                for (int i8 = 1; i8 < i4; i8++) {
                    byte b = kVar.a[kVar.b + i8];
                    if ((b & 192) != 128) {
                        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j);
                    }
                    j = (j << 6) | ((long) (b & 63));
                }
                kVar.b += i4;
                int iD = i5 == 6 ? kVar.d() : kVar.e();
                kVar.c(0);
                i = iD + 1;
                return i;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = 256;
                i3 = i5 - 8;
                i = i2 << i3;
                return i;
            default:
                i = -1;
                return i;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.d.e.h
    protected final boolean a(com.fyber.inneractive.sdk.player.c.k.k kVar, long j, h.a aVar) throws InterruptedException, IOException {
        byte[] bArr = kVar.a;
        if (this.a == null) {
            this.a = new com.fyber.inneractive.sdk.player.c.k.e(bArr);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 9, kVar.c);
            bArrCopyOfRange[4] = -128;
            List listSingletonList = Collections.singletonList(bArrCopyOfRange);
            com.fyber.inneractive.sdk.player.c.k.e eVar = this.a;
            aVar.a = com.fyber.inneractive.sdk.player.c.h.a(null, MimeTypes.AUDIO_FLAC, -1, eVar.g * eVar.e, this.a.f, this.a.e, listSingletonList, null, null);
        } else {
            if ((bArr[0] & 127) == 3) {
                a aVar2 = new a();
                this.d = aVar2;
                kVar.d(1);
                int iG = kVar.g() / 18;
                aVar2.a = new long[iG];
                aVar2.b = new long[iG];
                for (int i = 0; i < iG; i++) {
                    aVar2.a[i] = kVar.l();
                    aVar2.b[i] = kVar.l();
                    kVar.d(2);
                }
            } else if (a(bArr)) {
                a aVar3 = this.d;
                if (aVar3 != null) {
                    aVar3.c = j;
                    aVar.b = this.d;
                }
                return false;
            }
        }
        return true;
    }

    private class a implements f, m {
        long[] a;
        long[] b;
        long c = -1;
        private long e = -1;

        @Override // com.fyber.inneractive.sdk.player.c.d.e.f
        public final m a() {
            return this;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final boolean d_() {
            return true;
        }

        public a() {
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.e.f
        public final long a(com.fyber.inneractive.sdk.player.c.d.g gVar) throws InterruptedException, IOException {
            long j = this.e;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.e = -1L;
            return j2;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.e.f
        public final long a_(long j) {
            long jB = b.this.b(j);
            this.e = this.a[t.a(this.a, jB, true)];
            return jB;
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final long a(long j) {
            return this.c + this.b[t.a(this.a, b.this.b(j), true)];
        }

        @Override // com.fyber.inneractive.sdk.player.c.d.m
        public final long b() {
            com.fyber.inneractive.sdk.player.c.k.e eVar = b.this.a;
            return (eVar.h * 1000000) / ((long) eVar.e);
        }
    }
}
