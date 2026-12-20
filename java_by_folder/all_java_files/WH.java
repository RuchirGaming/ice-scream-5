package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class WH extends Cd {
    public static byte[] A01;
    public static String[] A02 = {"VtWAGSJcoPK1ZfQIT7kg70", "uvijoF7s18JkyzfLjC52JO", "UbwrKHlSsB9uBr4pHbp3GiHEJPcDIn2y", "M5IiKhc4TX4EBu4m9nlnlg4KrGcCYGid", "uZSF2L4tKNd9pS0dTFbwskwuDNdjgXB", "5", "JxfitwILt0nkPD2n3YPqqh4", "RXlbAzoXPs3VSjVZyf6us5"};
    public long A00;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A01 = new byte[]{47, 62, 57, 42, 63, 34, 36, 37, 83, 82, 113, 89, 72, 93, 120, 93, 72, 93};
    }

    static {
        A0A();
    }

    public WH() {
        super(null);
        this.A00 = C.TIME_UNSET;
    }

    public static int A00(IV iv) {
        return iv.A0E();
    }

    public static Boolean A01(IV iv) {
        return Boolean.valueOf(iv.A0E() == 1);
    }

    public static Double A02(IV iv) {
        return Double.valueOf(Double.longBitsToDouble(iv.A0L()));
    }

    public static Object A03(IV iv, int i) {
        if (i == 0) {
            return A02(iv);
        }
        if (i == 1) {
            return A01(iv);
        }
        if (i == 2) {
            return A05(iv);
        }
        if (i == 3) {
            return A09(iv);
        }
        if (i == 8) {
            HashMap<String, Object> mapA08 = A08(iv);
            if (A02[5].length() != 0) {
                String[] strArr = A02;
                strArr[7] = "dv1uUJDV50UY3341cCSHZj";
                strArr[6] = "lZLu8OCPwS2vewsoll9LjNz";
                return mapA08;
            }
        } else {
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                return A07(iv);
            }
            ArrayList<Object> arrayListA06 = A06(iv);
            String[] strArr2 = A02;
            if (strArr2[1].length() == strArr2[0].length()) {
                A02[4] = "2Wm";
                return arrayListA06;
            }
        }
        throw new RuntimeException();
    }

    public static String A05(IV iv) {
        int position = iv.A0I();
        int iA06 = iv.A06();
        iv.A0Z(position);
        return new String(iv.A00, iA06, position);
    }

    public static ArrayList<Object> A06(IV iv) {
        int iA0H = iv.A0H();
        ArrayList<Object> arrayList = new ArrayList<>(iA0H);
        for (int type = 0; type < iA0H; type++) {
            arrayList.add(A03(iv, A00(iv)));
        }
        return arrayList;
    }

    public static Date A07(IV iv) {
        Date date = new Date((long) A02(iv).doubleValue());
        iv.A0Z(2);
        return date;
    }

    public static HashMap<String, Object> A08(IV iv) {
        int iA0H = iv.A0H();
        HashMap<String, Object> map = new HashMap<>(iA0H);
        for (int i = 0; i < iA0H; i++) {
            map.put(A05(iv), A03(iv, A00(iv)));
        }
        return map;
    }

    public static HashMap<String, Object> A09(IV iv) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strA05 = A05(iv);
            int iA00 = A00(iv);
            if (A02[4].length() == 22) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[1] = "V4HwzONZDXYgxClN6ndm7q";
            strArr[0] = "UAxIIFeY73WGzRiRR4AY1i";
            if (iA00 == 9) {
                return map;
            }
            map.put(strA05, A03(iv, iA00));
        }
    }

    @Override // com.facebook.ads.redexgen.X.Cd
    public final void A0B(IV iv, long j) throws AS {
        if (A00(iv) == 2) {
            if (!A04(8, 10, 28).equals(A05(iv)) || A00(iv) != 8) {
                return;
            }
            Map<String, Object> metadata = A08(iv);
            String strA04 = A04(0, 8, 107);
            if (metadata.containsKey(strA04)) {
                double dDoubleValue = ((Double) metadata.get(strA04)).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.A00 = (long) (1000000.0d * dDoubleValue);
                    return;
                }
                return;
            }
            return;
        }
        throw new AS();
    }

    @Override // com.facebook.ads.redexgen.X.Cd
    public final boolean A0C(IV iv) {
        return true;
    }

    public final long A0D() {
        return this.A00;
    }
}
