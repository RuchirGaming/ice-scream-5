package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1022Wr implements AO {
    public static byte[] A0A;
    public static String[] A0B = {"ilntiKeCpn72Dx7EE3Rw9hkq75JbKAcA", "wPL2yleQwYX6RVVdEOaHMWHZq50QYzDc", "zjYhmAwspMfnQIz92oeL2kf6IR", "AEUyDf5SOKQlymFmwa942o3bdmA", "6YNynFjnDYQOqc0QM1ycbBp5CCdF169p", "D8", "MEXbIoh", "5uze5Gp41PLyaey5Hs3T"};
    public int A00;
    public boolean A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C0962Ug A07;
    public final IZ A08;
    public final boolean A09;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{104, -85, -87, -74, -74, -73, -68, 104, -86, -83, 104, -76, -83, -69, -69, 104, -68, -80, -87, -74, 104, -81, -88, -69, -84, -84, -85, -72, -116, -75, -72, -106, -78, -89, -65, -88, -89, -87, -79, -121, -84, -70, -85, -72, -104, -85, -88, -69, -84, -84, -85, -72, -109, -71, -54, -35, -50, -50, -51, -38, -82, -41, -38, -72, -44, -55, -31, -54, -55, -53, -45, -75, -37, -17, -29, -6, -60, -9, -24, -24, -25, -12, -49, -11, -23, -27, -22, -66, -15, -30, -30, -31, -18, -55, -17};
    }

    static {
        A02();
    }

    public C1022Wr() {
        this(new C0962Ug(true, 65536));
    }

    @Deprecated
    public C1022Wr(C0962Ug c0962Ug) {
        this(c0962Ug, 15000, 50000, 2500, 5000, -1, true);
    }

    @Deprecated
    public C1022Wr(C0962Ug c0962Ug, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(c0962Ug, i, i2, i3, i4, i5, z, null);
    }

    @Deprecated
    public C1022Wr(C0962Ug c0962Ug, int i, int i2, int i3, int i4, int i5, boolean z, IZ iz) {
        String strA01 = A01(21, 1, 103);
        String strA02 = A01(54, 19, 80);
        A03(i3, 0, strA02, strA01);
        String strA03 = A01(22, 32, 46);
        A03(i4, 0, strA03, strA01);
        String strA04 = A01(84, 11, 100);
        A03(i, i3, strA04, strA02);
        A03(i, i4, strA04, strA03);
        A03(i2, i, A01(73, 11, 106), strA04);
        this.A07 = c0962Ug;
        this.A06 = ((long) i) * 1000;
        this.A05 = ((long) i2) * 1000;
        this.A04 = ((long) i3) * 1000;
        this.A03 = ((long) i4) * 1000;
        this.A02 = i5;
        this.A09 = z;
        this.A08 = iz;
    }

    private final int A00(InterfaceC1018Wn[] interfaceC1018WnArr, HE he) {
        int iA01 = 0;
        for (int i = 0; i < interfaceC1018WnArr.length; i++) {
            if (he.A00(i) != null) {
                iA01 += C0664Il.A01(interfaceC1018WnArr[i].A7b());
            }
        }
        return iA01;
    }

    public static void A03(int i, int i2, String str, String str2) {
        I6.A05(i >= i2, str + A01(0, 21, 48) + str2);
    }

    private void A04(boolean z) {
        this.A00 = 0;
        IZ iz = this.A08;
        if (iz != null && this.A01) {
            iz.A03(0);
        }
        this.A01 = false;
        if (z) {
            this.A07.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final HJ A5e() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final long A5j() {
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final void ABq() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final void ACB() {
        A04(true);
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final void ACI(InterfaceC1018Wn[] interfaceC1018WnArr, TrackGroupArray trackGroupArray, HE he) {
        int iA00 = this.A02;
        if (iA00 == -1) {
            iA00 = A00(interfaceC1018WnArr, he);
        }
        this.A00 = iA00;
        this.A07.A04(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final boolean ADt() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    @Override // com.facebook.ads.redexgen.X.AO
    public final boolean AEZ(long j, float f) {
        boolean z = true;
        boolean z2 = this.A07.A02() >= this.A00;
        boolean z3 = this.A01;
        long mediaDurationMinBufferUs = this.A06;
        if (f > 1.0f) {
            mediaDurationMinBufferUs = Math.min(C0664Il.A0C(mediaDurationMinBufferUs, f), this.A05);
        }
        if (j < mediaDurationMinBufferUs) {
            boolean z4 = this.A09;
            if (A0B[1].charAt(1) == 't') {
                throw new RuntimeException();
            }
            A0B[5] = "Ppn0DE";
            if (!z4 && z2) {
                z = false;
            }
            this.A01 = z;
        } else if (j > this.A05 || z2) {
            this.A01 = false;
        }
        IZ iz = this.A08;
        if (iz != null) {
            boolean z5 = this.A01;
            if (A0B[6].length() != 13) {
                String[] strArr = A0B;
                strArr[3] = "7hiTZk3TS6kdJpPH1OWD5iH5Lha";
                strArr[7] = "uWsgjDiVcVLtDVCTZxMR";
                if (z5 != z3) {
                    if (z5) {
                        iz.A00(0);
                    } else {
                        iz.A03(0);
                    }
                }
            } else {
                A0B[6] = "I9dScF5ijEM2hd";
                if (z5 != z3) {
                    if (z5) {
                        iz.A00(0);
                    } else {
                        iz.A03(0);
                    }
                }
            }
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final boolean AEc(long j, float f, boolean z) {
        long jA0D = C0664Il.A0D(j, f);
        long j2 = z ? this.A03 : this.A04;
        if (A0B[6].length() == 13) {
            throw new RuntimeException();
        }
        A0B[6] = "eSzKm";
        return j2 <= 0 || jA0D >= j2 || (!this.A09 && this.A07.A02() >= this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.AO
    public final void onPrepared() {
        A04(false);
    }
}
