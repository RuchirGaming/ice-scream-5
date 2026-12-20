package com.facebook.ads.redexgen.X;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.ads.internal.exoplayer2.Format;
import com.google.common.base.Ascii;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0992Vn implements DV {
    public static String[] A0C = {"nJiMpwDCR7ZAmhQyp9AOHiC56UVcRx0k", "lCnqxh0y89Em7p481QheNATB6nErTPja", "EOgZonHCFyaPw1rQOdlgFposS9KMweND", "oVFhsCJtzutno5RzvIOwcHRYGNjJYB0M", "4", ExifInterface.LATITUDE_SOUTH, "C7ZxqwSPJTae6vgKBRSPBAMVUD", "Gg5xSTo0LtnMpcaC7QBiBySoh1"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Format A05;
    public InterfaceC0512Cb A06;
    public String A07;
    public boolean A08;
    public final IU A09;
    public final IV A0A;
    public final String A0B;

    public C0992Vn() {
        this(null);
    }

    public C0992Vn(String str) {
        this.A09 = new IU(new byte[128]);
        this.A0A = new IV(this.A09.A00);
        this.A02 = 0;
        this.A0B = str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    private void A00() {
        this.A09.A07(0);
        C0482Aw c0482AwA09 = C0483Ax.A09(this.A09);
        if (this.A05 == null || c0482AwA09.A00 != this.A05.A05) {
            this.A05 = Format.A07(this.A07, c0482AwA09.A05, null, -1, -1, c0482AwA09.A00, c0482AwA09.A03, null, null, 0, this.A0B);
            this.A06.A5S(this.A05);
        } else {
            int i = c0482AwA09.A03;
            Format format = this.A05;
            String[] strArr = A0C;
            if (strArr[5].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A0C[2] = "c77shWRMJ0xw1RnCUz3RaGOhMvVQh1Vq";
            if (i != format.A0C || c0482AwA09.A05 != this.A05.A0O) {
                this.A05 = Format.A07(this.A07, c0482AwA09.A05, null, -1, -1, c0482AwA09.A00, c0482AwA09.A03, null, null, 0, this.A0B);
                this.A06.A5S(this.A05);
            }
        }
        this.A01 = c0482AwA09.A01;
        this.A03 = (((long) c0482AwA09.A02) * 1000000) / ((long) this.A05.A0C);
    }

    private boolean A01(IV iv) {
        while (true) {
            if (iv.A04() <= 0) {
                return false;
            }
            if (!this.A08) {
                this.A08 = iv.A0E() == 11;
            } else {
                int iA0E = iv.A0E();
                if (iA0E == 119) {
                    this.A08 = false;
                    return true;
                }
                this.A08 = iA0E == 11;
            }
        }
    }

    private boolean A02(IV iv, byte[] bArr, int i) {
        int iMin = Math.min(iv.A04(), i - this.A00);
        iv.A0c(bArr, this.A00, iMin);
        this.A00 += iMin;
        return this.A00 == i;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A46(IV iv) {
        while (iv.A04() > 0) {
            int i = this.A02;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(iv.A04(), this.A01 - this.A00);
                        this.A06.AE4(iv, iMin);
                        this.A00 += iMin;
                        int i2 = this.A00;
                        int i3 = this.A01;
                        if (i2 == i3) {
                            this.A06.AE5(this.A04, 1, i3, 0, null);
                            this.A04 += this.A03;
                            this.A02 = 0;
                        }
                    }
                } else if (A02(iv, this.A0A.A00, 128)) {
                    A00();
                    this.A0A.A0Y(0);
                    this.A06.AE4(this.A0A, 128);
                    this.A02 = 2;
                }
            } else if (A01(iv)) {
                this.A02 = 1;
                this.A0A.A00[0] = Ascii.VT;
                this.A0A.A00[1] = 119;
                this.A00 = 2;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A4T(CR cr, C0536Dj c0536Dj) {
        c0536Dj.A05();
        this.A07 = c0536Dj.A04();
        this.A06 = cr.AF1(c0536Dj.A03(), 1);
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
