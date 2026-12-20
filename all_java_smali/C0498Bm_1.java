package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0498Bm implements V3, V4 {
    public static String[] A06 = {"xZ98n6jXZ", "w0wM6S1AW5kwd8mBaLXb8IJFUPLi1ZSY", "", "5GeP1Ey0MjdLLaKEOlMigJbDmIHcG3Ps", "Q5WYazqpabUa99ZYxsI", "Gm0HQrfOciURdkrLDtJ", "cUS8ttxVNiquYZeS", "9hpvQN9G3pxye3p4YcQpNMMd2GK"};
    public long A00;
    public long A01;
    public long A02;
    public V4 A03;
    public V9[] A04 = new V9[0];
    public final V3 A05;

    public C0498Bm(V3 v3, boolean z, long j, long j2) {
        this.A05 = v3;
        this.A02 = z ? j : C.TIME_UNSET;
        this.A01 = j;
        this.A00 = j2;
    }

    private C0471Ak A00(long j, C0471Ak c0471Ak) {
        long jA0E = C0664Il.A0E(c0471Ak.A01, 0L, j - this.A01);
        long j2 = c0471Ak.A00;
        long j3 = this.A00;
        long jA0E2 = C0664Il.A0E(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (jA0E == c0471Ak.A01 && jA0E2 == c0471Ak.A00) {
            return c0471Ak;
        }
        return new C0471Ak(jA0E, jA0E2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Fj
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void AAD(V3 v3) {
        this.A03.AAD(this);
    }

    public static boolean A02(long j, HD[] hdArr) {
        if (j != 0) {
            for (HD hd : hdArr) {
                if (hd != null && !IO.A09(hd.A7J().A0O)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final boolean A48(long j) {
        return this.A05.A48(j);
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final void A4n(long j, boolean z) {
        this.A05.A4n(j, z);
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final long A5b(long j, C0471Ak c0471Ak) {
        long j2 = this.A01;
        if (j == j2) {
            return j2;
        }
        return this.A05.A5b(j, A00(j, c0471Ak));
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final long A5q() {
        long jA5q = this.A05.A5q();
        if (jA5q != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jA5q < j) {
                return jA5q;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final long A6w() {
        long jA6w = this.A05.A6w();
        if (jA6w != Long.MIN_VALUE) {
            long j = this.A00;
            if (j == Long.MIN_VALUE || jA6w < j) {
                return jA6w;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final TrackGroupArray A7a() {
        return this.A05.A7a();
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final void A9O() throws IOException {
        this.A05.A9O();
    }

    @Override // com.facebook.ads.redexgen.X.V4
    public final void ABh(V3 v3) {
        this.A03.ABh(this);
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final void ACy(V4 v4, long j) {
        this.A03 = v4;
        this.A05.ACy(this, j);
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final long ADH() {
        if (A03()) {
            long j = this.A02;
            this.A02 = C.TIME_UNSET;
            long jADH = ADH();
            return jADH != C.TIME_UNSET ? jADH : j;
        }
        long jADH2 = this.A05.ADH();
        String[] strArr = A06;
        if (strArr[7].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A06;
        strArr2[5] = "JN4lYhgdVtJugUzGLO1";
        strArr2[4] = "V7PIoeFvQi5pkabjQnk";
        if (jADH2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = true;
        I6.A04(jADH2 >= this.A01);
        long discontinuityUs = this.A00;
        if (discontinuityUs != Long.MIN_VALUE && jADH2 > discontinuityUs) {
            z = false;
        }
        I6.A04(z);
        return jADH2;
    }

    @Override // com.facebook.ads.redexgen.X.V3
    public final void ADO(long j) {
        this.A05.ADO(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // com.facebook.ads.redexgen.X.V3
    public final long AED(long j) {
        this.A02 = C.TIME_UNSET;
        boolean z = false;
        for (V9 v9 : this.A04) {
            if (v9 != null) {
                v9.A00();
            }
        }
        long jAED = this.A05.AED(j);
        if (jAED == j) {
            z = true;
        } else if (jAED >= this.A01) {
            long j2 = this.A00;
            if (j2 == Long.MIN_VALUE || jAED <= j2) {
                z = true;
            }
        }
        I6.A04(z);
        return jAED;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    @Override // com.facebook.ads.redexgen.X.V3
    public final long AEE(HD[] hdArr, boolean[] zArr, InterfaceC0585Fi[] interfaceC0585FiArr, boolean[] zArr2, long j) {
        long j2;
        boolean z;
        this.A04 = new V9[interfaceC0585FiArr.length];
        InterfaceC0585Fi[] interfaceC0585FiArr2 = new InterfaceC0585Fi[interfaceC0585FiArr.length];
        int i = 0;
        while (true) {
            InterfaceC0585Fi interfaceC0585Fi = null;
            if (i >= interfaceC0585FiArr.length) {
                break;
            }
            V9[] v9Arr = this.A04;
            v9Arr[i] = (V9) interfaceC0585FiArr[i];
            if (v9Arr[i] != null) {
                interfaceC0585Fi = v9Arr[i].A01;
            }
            interfaceC0585FiArr2[i] = interfaceC0585Fi;
            i++;
        }
        long jAEE = this.A05.AEE(hdArr, zArr, interfaceC0585FiArr2, zArr2, j);
        if (A03()) {
            long j3 = this.A01;
            if (j == j3 && A02(j3, hdArr)) {
                j2 = jAEE;
            } else {
                j2 = C.TIME_UNSET;
            }
        } else {
            j2 = C.TIME_UNSET;
        }
        this.A02 = j2;
        if (jAEE != j) {
            if (jAEE >= this.A01) {
                long j4 = this.A00;
                z = j4 == Long.MIN_VALUE || jAEE <= j4;
            }
        }
        I6.A04(z);
        for (int i2 = 0; i2 < interfaceC0585FiArr.length; i2++) {
            if (interfaceC0585FiArr2[i2] == null) {
                this.A04[i2] = null;
            } else if (interfaceC0585FiArr[i2] == null || this.A04[i2].A01 != interfaceC0585FiArr2[i2]) {
                this.A04[i2] = new V9(this, interfaceC0585FiArr2[i2]);
            }
            interfaceC0585FiArr[i2] = this.A04[i2];
        }
        return jAEE;
    }
}
