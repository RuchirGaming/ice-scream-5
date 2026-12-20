package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0982Va implements InterfaceC0537Dk {
    public static byte[] A0C;
    public static String[] A0D = {"yUSRg3C4669fvLzuOHW1XSLd3PantLKL", "TfD3AbKeF9VAaUscqyzwwU3jFt7tVTiq", "g0WIbq4DK90SLCQEiKu8stzXkqWEOBgJ", "mQ9LzXZ", "LtvBgOfO2pmZDU6uCsowjLyYxKVOoB", "Sd9ouEoM5pzgzW5N1jQmDkMiOeFHRcqL", "5alPEFiVNlXDBdXEKmvVdaMyQKz58nOe", "TNFmsx2lI6S26ML"};
    public int A00;
    public int A01;
    public int A02;
    public long A04;
    public C0660Ih A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final DV A0A;
    public final IU A0B = new IU(new byte[10]);
    public int A03 = 0;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0C = new byte[]{-29, 48, 50, 53, 40, -29, 37, 60, 55, 40, 54, -58, -37, -23, -56, -37, -41, -38, -37, -24, -28, -3, -12, 7, -1, -12, -14, 3, -12, -13, -81, 2, 3, -16, 1, 3, -81, -14, -2, -13, -12, -81, -1, 1, -12, -11, -8, 7, -55, -81, -20, 5, -4, Ascii.SI, 7, -4, -6, Ascii.VT, -4, -5, -73, 10, Ascii.VT, -8, 9, Ascii.VT, -73, 0, 5, -5, 0, -6, -8, Ascii.VT, 6, 9, -73, 9, -4, -8, -5, 0, 5, -2, -73, -4, Ascii.SI, Ascii.VT, -4, 5, -5, -4, -5, -73, -1, -4, -8, -5, -4, 9, -47, -22, -31, -12, -20, -31, -33, -16, -31, -32, -100, -17, -16, -35, -18, -16, -100, -27, -22, -32, -27, -33, -35, -16, -21, -18, -74, -100, -31, -12, -20, -31, -33, -16, -31, -32, -100};
    }

    static {
        A02();
    }

    public C0982Va(DV dv) {
        this.A0A = dv;
    }

    private void A01() {
        this.A0B.A07(0);
        this.A04 = C.TIME_UNSET;
        if (this.A08) {
            this.A0B.A08(4);
            long jA04 = ((long) this.A0B.A04(3)) << 30;
            this.A0B.A08(1);
            long jA05 = jA04 | ((long) (this.A0B.A04(15) << 15));
            this.A0B.A08(1);
            long jA06 = jA05 | ((long) this.A0B.A04(15));
            this.A0B.A08(1);
            if (!this.A09 && this.A07) {
                this.A0B.A08(4);
                long jA07 = ((long) this.A0B.A04(3)) << 30;
                this.A0B.A08(1);
                long jA08 = jA07 | ((long) (this.A0B.A04(15) << 15));
                this.A0B.A08(1);
                long jA09 = jA08 | ((long) this.A0B.A04(15));
                this.A0B.A08(1);
                this.A05.A07(jA09);
                this.A09 = true;
            }
            long pts = this.A05.A07(jA06);
            this.A04 = pts;
        }
    }

    private void A03(int i) {
        this.A03 = i;
        this.A00 = 0;
    }

    private boolean A04() {
        this.A0B.A07(0);
        int iA04 = this.A0B.A04(24);
        if (iA04 != 1) {
            Log.w(A00(11, 9, 46), A00(20, 30, 71) + iA04);
            this.A02 = -1;
            return false;
        }
        this.A0B.A08(8);
        int iA05 = this.A0B.A04(16);
        this.A0B.A08(5);
        this.A06 = this.A0B.A0F();
        this.A0B.A08(2);
        this.A08 = this.A0B.A0F();
        this.A07 = this.A0B.A0F();
        this.A0B.A08(6);
        int packetLength = this.A0B.A04(8);
        this.A01 = packetLength;
        if (iA05 == 0) {
            this.A02 = -1;
        } else {
            int packetLength2 = iA05 + 6;
            int i = packetLength2 - 9;
            int packetLength3 = this.A01;
            int i2 = i - packetLength3;
            String[] strArr = A0D;
            String str = strArr[1];
            String str2 = strArr[5];
            int iCharAt = str.charAt(17);
            int packetLength4 = str2.charAt(17);
            if (iCharAt == packetLength4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "TxtnMsOUgyy3Igc1MGFXcQorbec0OOLJ";
            strArr2[5] = "FqrtTSnP7VIKT9cq1hMIyK6Edo6EUePi";
            this.A02 = i2;
        }
        return true;
    }

    private boolean A05(IV iv, byte[] bArr, int i) {
        int iMin = Math.min(iv.A04(), i - this.A00);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            iv.A0Z(iMin);
        } else {
            int i2 = this.A00;
            if (A0D[0].charAt(8) != '6') {
                String[] strArr = A0D;
                strArr[6] = "H8KMS8SQgkToBAcEgsGMIMEmcDOAfjD3";
                strArr[2] = "pG8ynHzO3ynvgwiEM6LVA0Wbsu12g974";
                iv.A0c(bArr, i2, iMin);
            } else {
                String[] strArr2 = A0D;
                strArr2[1] = "SlJVAlpzWDTlfjZlG24yfuiEgxBIsDod";
                strArr2[5] = "YxSVdBM1mtROHF0F5NUzvc6S3n3WzSYI";
                iv.A0c(bArr, i2, iMin);
            }
        }
        this.A00 += iMin;
        if (A0D[4].length() == 4) {
            throw new RuntimeException();
        }
        String[] strArr3 = A0D;
        strArr3[1] = "9iVHE5UHbJVR9dQ85oXJ8gpCzJ6PDaiT";
        strArr3[5] = "Vd59evKFs4P6sMun7tv1zskusbuvsqU9";
        return this.A00 == i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void A47(IV iv, boolean z) throws AS {
        if (z) {
            int i = this.A03;
            if (i != 0 && i != 1) {
                String strA00 = A00(11, 9, 46);
                if (i == 2) {
                    Log.w(strA00, A00(50, 50, 79));
                } else if (i == 3) {
                    if (this.A02 != -1) {
                        Log.w(strA00, A00(100, 37, 52) + this.A02 + A00(0, 11, 123));
                    }
                    this.A0A.ACl();
                }
            }
            A03(1);
        }
        while (iv.A04() > 0) {
            int i2 = this.A03;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (A05(iv, this.A0B.A00, Math.min(10, this.A01)) && A05(iv, null, this.A01)) {
                            A01();
                            this.A0A.ACm(this.A04, this.A06);
                            A03(3);
                        }
                    } else if (i2 != 3) {
                        continue;
                    } else {
                        int iA04 = iv.A04();
                        int i3 = this.A02;
                        int i4 = i3 != -1 ? iA04 - i3 : 0;
                        if (i4 > 0) {
                            iA04 -= i4;
                            iv.A0X(iv.A06() + iA04);
                        }
                        this.A0A.A46(iv);
                        int i5 = this.A02;
                        if (i5 != -1) {
                            this.A02 = i5 - iA04;
                            if (this.A02 == 0) {
                                DV dv = this.A0A;
                                if (A0D[0].charAt(8) != '6') {
                                    throw new RuntimeException();
                                }
                                String[] strArr = A0D;
                                strArr[6] = "x0jdU4oJLyfE062EEYlQTVcdLSkaU5Sb";
                                strArr[2] = "VBdeZUL1F1jcYz7E9oLJeT0FLHfAjfLP";
                                dv.ACl();
                                A03(1);
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (A05(iv, this.A0B.A00, 9)) {
                    A03(A04() ? 2 : 0);
                }
            } else {
                iv.A0Z(iv.A04());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void A8C(C0660Ih c0660Ih, CR cr, C0536Dj c0536Dj) {
        this.A05 = c0660Ih;
        this.A0A.A4T(cr, c0536Dj);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0537Dk
    public final void AE8() {
        this.A03 = 0;
        this.A00 = 0;
        this.A09 = false;
        this.A0A.AE8();
    }
}
