package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0983Vb implements DV {
    public static String[] A0C = {"KDszHDzXfqF59CRVRWftd3HVsRnCigSQ", "mt1wJ32vNuSPyEC341LvOqJuOPF0PUkp", "WrM", "XaAyFYRGYfBBBZw7eK", "eDOzUgm8HT4q1AQmalgqs20fTFsFJUGd", "BoW68Cbgp4ULkXl8fLSwM62hHrGuEs23", "bWE7L7mx05VAedoWHIxzCG4hfzqVFa", "OpD2t2SPaq7VaFKSNzknI6aN9MYETC"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public InterfaceC0512Cb A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final CV A09;
    public final IV A0A;
    public final String A0B;

    public C0983Vb() {
        this(null);
    }

    public C0983Vb(String str) {
        this.A02 = 0;
        this.A0A = new IV(4);
        this.A0A.A00[0] = -1;
        this.A09 = new CV();
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    private void A00(IV iv) {
        boolean z;
        byte[] bArr = iv.A00;
        int iA07 = iv.A07();
        for (int i = iv.A06(); i < iA07; i++) {
            boolean z2 = (bArr[i] & 255) == 255;
            if (this.A08) {
                byte b = bArr[i];
                String[] strArr = A0C;
                if (strArr[6].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0C;
                strArr2[3] = "UcL2wMN6HBGwWkWL4B";
                strArr2[2] = "jB5";
                if ((b & 224) == 224) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.A08 = z2;
            String[] strArr3 = A0C;
            if (strArr3[1].charAt(29) != strArr3[4].charAt(29)) {
                if (z) {
                    iv.A0Y(i + 1);
                    this.A08 = false;
                    this.A0A.A00[1] = bArr[i];
                    this.A00 = 2;
                    this.A02 = 1;
                    return;
                }
            } else {
                String[] strArr4 = A0C;
                strArr4[5] = "AyJ6e7KDyRqb1r0P1KBKVEJakZlKMKHZ";
                strArr4[0] = "2ThmXJimQn9uK6mMidfBhWUlfDYnBKkO";
                if (z) {
                    iv.A0Y(i + 1);
                    this.A08 = false;
                    this.A0A.A00[1] = bArr[i];
                    this.A00 = 2;
                    this.A02 = 1;
                    return;
                }
            }
        }
        iv.A0Y(iA07);
    }

    private void A01(IV iv) {
        int iMin = Math.min(iv.A04(), this.A01 - this.A00);
        this.A05.AE4(iv, iMin);
        this.A00 += iMin;
        int i = this.A00;
        int i2 = this.A01;
        if (i < i2) {
            return;
        }
        this.A05.AE5(this.A04, 1, i2, 0, null);
        this.A04 += this.A03;
        this.A00 = 0;
        String[] strArr = A0C;
        if (strArr[5].charAt(10) == strArr[0].charAt(10)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[1] = "ScjCWzDsMvlE6C4iVMEuFqkFuKCicUAb";
        strArr2[4] = "udpHDrUjrNQxaJr25pS4UodeWrrvfUFS";
        this.A02 = 0;
    }

    private void A02(IV iv) {
        int iMin = Math.min(iv.A04(), 4 - this.A00);
        iv.A0c(this.A0A.A00, this.A00, iMin);
        this.A00 += iMin;
        if (this.A00 < 4) {
            return;
        }
        this.A0A.A0Y(0);
        if (CV.A04(this.A0A.A08(), this.A09)) {
            this.A01 = this.A09.A02;
            if (!this.A07) {
                this.A03 = (((long) this.A09.A04) * 1000000) / ((long) this.A09.A03);
                this.A05.A5S(Format.A07(this.A06, this.A09.A06, null, -1, 4096, this.A09.A01, this.A09.A03, null, null, 0, this.A0B));
                this.A07 = true;
            }
            this.A0A.A0Y(0);
            this.A05.AE4(this.A0A, 4);
            this.A02 = 2;
            return;
        }
        this.A00 = 0;
        this.A02 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A46(IV iv) {
        while (iv.A04() > 0) {
            int i = this.A02;
            if (i == 0) {
                A00(iv);
            } else if (i != 1) {
                String[] strArr = A0C;
                if (strArr[1].charAt(29) != strArr[4].charAt(29)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0C;
                strArr2[1] = "DlgSkZ7kUmj97mVCMXW7YS18xBC70U7G";
                strArr2[4] = "tybkSaN9ICkxBJ48s31m7V5Ixzqz2U6M";
                if (i == 2) {
                    A01(iv);
                }
            } else {
                A02(iv);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A4T(CR cr, C0536Dj c0536Dj) {
        c0536Dj.A05();
        this.A06 = c0536Dj.A04();
        this.A05 = cr.AF1(c0536Dj.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACl() {
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACm(long j, boolean z) {
        this.A04 = j;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void AE8() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
    }
}
