package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class KU {
    public static byte[] A0F;
    public static String[] A0G = {"D9utVieqpHmzq", "1reJ20tywIkt8c03XFg68iFkPgUpcQh9", "1hiVgm3FzyAWthqubctijKn7iSl8t7OZ", "2MGbhVYWK6vnLzanQZMPK5FLJbU6N2Mg", "tHlP6Jv5sj70nCQXOaNATx3kiWqPf1Tp", "kSrICwDX6P2QTtBsWrInLj9wi3Ca9feR", "Z5GcmA6HHHf7tKUPWv2sbOMAsuTj15Gl", "CZogAanemwBaq"};
    public int A00;
    public C8J A01;
    public K6 A02;
    public K9 A03;

    @Nullable
    public C0734Lj A04;

    @Nullable
    public String A05;

    @Nullable
    public String A06;
    public String A07;

    @Nullable
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final AdPlacementType A0C;
    public final KE A0D;

    @Nullable
    public final String A0E;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{-38, -68, -52, -49, -22, -48, -29, -37, -48, -35, -44, -48, -39, -50, -48, -22, -33, -28, -37, -48, -91, -88, -61, -74, -87, -76, -77, -74, -72, -83, -78, -85, -61, -89, -77, -78, -86, -83, -85, -61, -80, -91, -73, -72, -61, -71, -76, -88, -91, -72, -87, -61, -72, -83, -79, -87, 19, Ascii.SUB, Ascii.NAK, 48, Ascii.SUB, Ascii.NAK, 10, 17, Ascii.FF, 39, Ascii.FS, 17, Ascii.NAK, Ascii.CR, 39, Ascii.FS, Ascii.ETB, 19, Ascii.CR, Ascii.SYN, -31, -22, -25, -29, -20, -14, -3, -16, -29, -17, -13, -29, -15, -14, -3, -25, -30, -29, -17, -16, -16, -31, -72, -71, -63, -61, -45, -75, -72, -45, -67, -72, -49, -30, -34, -36, -53, -23, -46, -45, -40, -34, -35, Ascii.SO, Ascii.VT, Ascii.SI, Ascii.CR, Ascii.SO, Ascii.SUB, -15, -20, -18, -23, -5, -10, -8, -13, 17, -8, -2, -13, -7, -65, -55, -43, -61, -53, -62, -54, -65, -43, -73, -70, -43, -69, -50, -58, -69, -56, -65, -69, -60, -71, -69, -2, -6, Ascii.DC2, 5, -8, 6, 7, 5, -4, -10, 7, -8, -9, -11, -4, -12, 6, -24, -21, -6, 6, -7, -20, -8, -4, -20, -6, -5, -20, -21, -39, -43, -54, -52, -50, -42, -50, -41, -35, -24, -46, -51, Ascii.CAN, Ascii.DC4, 9, Ascii.VT, Ascii.CR, Ascii.NAK, Ascii.CR, Ascii.SYN, Ascii.FS, 39, Ascii.FS, 33, Ascii.CAN, Ascii.CR, -84, -97, -85, -81, -97, -83, -82, -71, -82, -93, -89, -97, -56, -55, -74, -72, -64, -44, -55, -57, -74, -72, -70, 41, Ascii.SUB, 34, 37, 33, Ascii.SYN, 41, Ascii.SUB, 52, Ascii.RS, Ascii.EM, Ascii.GS, Ascii.SO, Ascii.FS, Ascii.GS, 40, Ascii.SYN, Ascii.CAN, Ascii.CR, Ascii.SO, -46, -60, -65, -49, -61};
    }

    static {
        A01();
    }

    public KU(C8J c8j, String str, @Nullable C0734Lj c0734Lj, K9 k9, @Nullable String str2, int i, boolean z, boolean z2, KE ke, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.A01 = c8j;
        this.A07 = str;
        this.A04 = c0734Lj;
        this.A03 = k9;
        this.A0E = str2;
        this.A00 = i;
        this.A0B = z;
        this.A09 = z2;
        this.A0D = ke;
        this.A02 = K6.A00(k9);
        this.A0C = this.A02.A03();
        this.A08 = str3;
        this.A06 = str4;
        this.A05 = str5;
    }

    private void A02(Map<String, String> params, String str, String str2) {
        params.put(str, str2);
    }

    public final int A03() {
        return this.A00;
    }

    public final K6 A04() {
        return this.A02;
    }

    public final K9 A05() {
        return this.A03;
    }

    @Nullable
    public final C0734Lj A06() {
        return this.A04;
    }

    public final String A07() {
        return this.A07;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x011a  */
    /* JADX WARN: Code duplicated, block: B:29:0x012b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0140  */
    /* JADX WARN: Code duplicated, block: B:40:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x020d  */
    /* JADX WARN: Code duplicated, block: B:56:0x025a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0275  */
    public final Map<String, String> A08(Map<String, String> map) {
        String strA00;
        String str;
        int i;
        boolean z;
        String strA05;
        String str2;
        String str3;
        String str4;
        HashMap map2 = new HashMap(map);
        A02(map2, A00(125, 4, 81), C03485h.A00().A03());
        if (C03485h.A00().A04()) {
            strA00 = A00(0, 1, 83);
        } else {
            String[] strArr = A0G;
            if (strArr[6].charAt(12) != strArr[2].charAt(12)) {
                A0G[4] = "OSIYQdAYrqEeuWTToN616ljtMldHOUZ9";
                strA00 = A00(1, 1, 19);
            } else {
                String[] strArr2 = A0G;
                strArr2[6] = "BVsBALnWYJGjtGeIFrIyiRvFdf5Nn7Os";
                strArr2[2] = "sOqPRdu1k9TitO9ui6g27cgTpL2HWUa7";
                strA00 = A00(1, 1, 52);
            }
        }
        A02(map2, A00(TsExtractor.TS_STREAM_TYPE_AC3, 9, 91), strA00);
        A02(map2, A00(93, 5, 73), String.valueOf(this.A09));
        A02(map2, A00(190, 12, 50), this.A07);
        if (this.A0C != AdPlacementType.UNKNOWN) {
            A02(map2, A00(202, 14, 113), this.A0C.toString().toLowerCase());
        }
        C0734Lj c0734Lj = this.A04;
        if (c0734Lj != null) {
            A02(map2, A00(259, 5, 36), String.valueOf(c0734Lj.A01()));
            A02(map2, A00(119, 6, 111), String.valueOf(this.A04.A00()));
        }
        K9 k9 = this.A03;
        if (k9 != null) {
            A02(map2, A00(239, 11, 126), String.valueOf(k9.A03()));
        }
        boolean z2 = this.A0B;
        String[] strArr3 = A0G;
        if (strArr3[1].charAt(22) == strArr3[3].charAt(22)) {
            String[] strArr4 = A0G;
            strArr4[1] = "IzDezfH0vo2hFBj3g0HaogFvU1PF9PgW";
            strArr4[3] = "07eFZyxYDfzIdCogAj5SagFmNdTPnXPY";
            if (z2) {
                String strA01 = A00(250, 9, 114);
                String strA02 = A00(1, 1, 52);
                String[] strArr5 = A0G;
                if (strArr5[7].length() == strArr5[0].length()) {
                    A0G[5] = "fhkQkDUQCs0vTSuMh05aUEfBswduYuq5";
                    A02(map2, strA01, strA02);
                    str = this.A0E;
                    if (str != null) {
                        A02(map2, A00(98, 10, 29), str);
                    }
                    i = this.A00;
                    if (i != 0) {
                        A02(map2, A00(173, 17, 80), String.valueOf(i));
                    }
                    z = this.A0A;
                    if (z) {
                        A02(map2, A00(TsExtractor.TS_STREAM_TYPE_DTS, 22, 31), String.valueOf(z));
                    }
                    A02(map2, A00(160, 13, 92), String.valueOf(M6.A02(this.A01)));
                    A02(map2, A00(216, 12, 3), C0749Ly.A05(System.currentTimeMillis()));
                    if (this.A0D.A06() && this.A0D.A04() != null) {
                        A02(map2, A00(56, 6, 122), this.A0D.A04());
                    }
                    strA05 = this.A0D.A05();
                    if (!TextUtils.isEmpty(strA05)) {
                        A02(map2, A00(62, 14, 113), strA05);
                    }
                    str2 = this.A08;
                    if (str2 != null) {
                        A02(map2, A00(228, 11, 30), str2);
                    }
                    A02(map2, A00(76, 17, 71), UUID.randomUUID().toString());
                    A02(map2, A00(20, 36, 13), C0749Ly.A06(C2A.A00(this.A01.A00())));
                    str3 = this.A06;
                    if (str3 != null) {
                        A02(map2, A00(108, 11, 51), str3);
                    }
                    str4 = this.A05;
                    if (str4 != null) {
                        if (A0G[5].length() == 32) {
                            String[] strArr6 = A0G;
                            strArr6[1] = "oug9irQjulGDcN1zjjec1oFwPujMP8yb";
                            strArr6[3] = "P1fPvVUp9X55Q5Xl2H8DBdFxzWSw3WjN";
                            A02(map2, A00(2, 18, 52), str4);
                        }
                    }
                    if (JD.A1c(this.A01)) {
                        new MO(this.A01).A05(map2);
                    }
                    return map2;
                }
            } else {
                str = this.A0E;
                if (str != null) {
                    A02(map2, A00(98, 10, 29), str);
                }
                i = this.A00;
                if (i != 0) {
                    A02(map2, A00(173, 17, 80), String.valueOf(i));
                }
                z = this.A0A;
                if (z) {
                    A02(map2, A00(TsExtractor.TS_STREAM_TYPE_DTS, 22, 31), String.valueOf(z));
                }
                A02(map2, A00(160, 13, 92), String.valueOf(M6.A02(this.A01)));
                A02(map2, A00(216, 12, 3), C0749Ly.A05(System.currentTimeMillis()));
                if (this.A0D.A06()) {
                    A02(map2, A00(56, 6, 122), this.A0D.A04());
                }
                strA05 = this.A0D.A05();
                if (!TextUtils.isEmpty(strA05)) {
                    A02(map2, A00(62, 14, 113), strA05);
                }
                str2 = this.A08;
                if (str2 != null) {
                    A02(map2, A00(228, 11, 30), str2);
                }
                A02(map2, A00(76, 17, 71), UUID.randomUUID().toString());
                A02(map2, A00(20, 36, 13), C0749Ly.A06(C2A.A00(this.A01.A00())));
                str3 = this.A06;
                if (str3 != null) {
                    A02(map2, A00(108, 11, 51), str3);
                }
                str4 = this.A05;
                if (str4 != null) {
                    if (A0G[5].length() == 32) {
                        String[] strArr7 = A0G;
                        strArr7[1] = "oug9irQjulGDcN1zjjec1oFwPujMP8yb";
                        strArr7[3] = "P1fPvVUp9X55Q5Xl2H8DBdFxzWSw3WjN";
                        A02(map2, A00(2, 18, 52), str4);
                    }
                }
                if (JD.A1c(this.A01)) {
                    new MO(this.A01).A05(map2);
                }
                return map2;
            }
        }
        throw new RuntimeException();
    }
}
