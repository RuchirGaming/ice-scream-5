package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class rc {
    private boolean c;
    private boolean d;
    private boolean e;
    private final yu a = new yu(0);
    private long f = C.TIME_UNSET;
    private long g = C.TIME_UNSET;
    private long h = C.TIME_UNSET;
    private final yk b = new yk();

    rc() {
    }

    public final boolean a() {
        return this.c;
    }

    public final yu b() {
        return this.a;
    }

    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        boolean z = this.e;
        long j = C.TIME_UNSET;
        if (!z) {
            long jD = ocVar.d();
            int iMin = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, jD);
            long j2 = jD - ((long) iMin);
            if (ocVar.c() != j2) {
                omVar.a = j2;
                return 1;
            }
            this.b.a(iMin);
            ocVar.a();
            ocVar.d(this.b.a, 0, iMin);
            yk ykVar = this.b;
            int iD = ykVar.d();
            for (int iC = ykVar.c() - 4; iC >= iD; iC--) {
                if (a(ykVar.a, iC) == 442) {
                    ykVar.c(iC + 4);
                    long jA = a(ykVar);
                    if (jA != C.TIME_UNSET) {
                        j = jA;
                        break;
                    }
                }
            }
            this.g = j;
            this.e = true;
            return 0;
        }
        if (this.g == C.TIME_UNSET) {
            return a(ocVar);
        }
        if (this.d) {
            long j3 = this.f;
            if (j3 == C.TIME_UNSET) {
                return a(ocVar);
            }
            this.h = this.a.b(this.g) - this.a.b(j3);
            return a(ocVar);
        }
        int iMin2 = (int) Math.min(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, ocVar.d());
        if (ocVar.c() != 0) {
            omVar.a = 0L;
            return 1;
        }
        this.b.a(iMin2);
        ocVar.a();
        ocVar.d(this.b.a, 0, iMin2);
        yk ykVar2 = this.b;
        int iC2 = ykVar2.c();
        for (int iD2 = ykVar2.d(); iD2 < iC2 - 3; iD2++) {
            if (a(ykVar2.a, iD2) == 442) {
                ykVar2.c(iD2 + 4);
                long jA2 = a(ykVar2);
                if (jA2 != C.TIME_UNSET) {
                    j = jA2;
                    break;
                }
            }
        }
        this.f = j;
        this.d = true;
        return 0;
    }

    public final long c() {
        return this.h;
    }

    public static long a(yk ykVar) {
        int iD = ykVar.d();
        if (ykVar.b() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        ykVar.a(bArr, 0, 9);
        ykVar.c(iD);
        return !a(bArr) ? C.TIME_UNSET : b(bArr);
    }

    private int a(oc ocVar) {
        this.b.a(yw.f);
        this.c = true;
        ocVar.a();
        return 0;
    }

    private static int a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private static long b(byte[] bArr) {
        return (((((long) bArr[0]) & 56) >> 3) << 30) | ((((long) bArr[0]) & 3) << 28) | ((((long) bArr[1]) & 255) << 20) | (((((long) bArr[2]) & 248) >> 3) << 15) | ((((long) bArr[2]) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }
}
