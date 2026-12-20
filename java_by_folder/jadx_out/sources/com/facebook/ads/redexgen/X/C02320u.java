package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02320u {
    public static C02310t A00;
    public static C8J A01;

    @Nullable
    public static String A02;
    public static CountDownLatch A03;
    public static CountDownLatch A04;
    public static boolean A05;
    public static byte[] A06;
    public static String[] A07 = {"TOlR5WIHpQxnCrBDCJGIvboS5c1GP2eb", "1A072KPTjzB", "BhIKZU0mEosMUOfZes2VT64q11XJ2Uhn", "3eQHzZddeWPmYl0bNsvnb2WjxREMTE8a", "x", "3ukMDhdDleVgfGP2GHVzNRiRwZbG92ZS", "tXOxwX9vQ8QECIpzr41AiGeD6LbiHgO3", "feL0RS1gsJrC9VyxtC"};
    public static final String A08;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 69);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        byte[] bArr = {114, 115, 97, 10, Ascii.US, 123, 125, 3, 6, 17, 33, 3, Ascii.DC2, Ascii.DC2, Ascii.VT, Ascii.FF, 5, 43, Ascii.FF, 4, Ascii.CR, 76, Ascii.SYN, Ascii.SUB, Ascii.SYN, 32, 34, 51, 51, 38, 39, 2, 39, 48, 109, 55, 59, 55, Ascii.CR, Ascii.EM, Ascii.SO, Ascii.SUB, Ascii.RS, Ascii.SO, 5, 8, Ascii.DC2, 52, 8, 10, Ascii.ESC, Ascii.ESC, 2, 5, Ascii.FF};
        if (A07[0].charAt(25) == 's') {
            throw new RuntimeException();
        }
        A07[6] = "ekiMbk44dvQ4iEpOly1MsU0Tkyq5eij5";
        A06 = bArr;
    }

    static {
        A04();
        A08 = C02320u.class.getSimpleName();
        A03 = new CountDownLatch(1);
        A04 = new CountDownLatch(1);
    }

    public static String A00() {
        C02310t c02310t = A00;
        return c02310t != null ? c02310t.A02() : A01(5, 2, 101);
    }

    public static String A02(String str) {
        String strA01 = A01(38, 17, 46);
        File file = new File(A01.getFilesDir(), str);
        String strA02 = A01(0, 0, 103);
        if (file.exists() && file.length() > 0) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[(int) file.length()];
                fileInputStream.read(bArr);
                fileInputStream.close();
                String fileContent = A01(0, 5, 98);
                return new String(bArr, fileContent);
            } catch (FileNotFoundException e) {
                A01.A06().A8q(strA01, C04218m.A0x, new C04228n(e));
                return strA02;
            } catch (IOException e2) {
                A01.A06().A8q(strA01, C04218m.A0y, new C04228n(e2));
                return strA02;
            }
        }
        return strA02;
    }

    public static void A03() {
        if (!A0H() || A02 == null) {
            return;
        }
        MA.A06.execute(new C1289d3(A02));
    }

    public static synchronized void A07() {
        A0E(A01(7, 18, 39));
        A0E(A01(25, 13, 6));
    }

    public static synchronized void A08() {
        try {
            A00.A07(A02(A01(25, 13, 6)));
            A00.A05(A02(A01(7, 18, 39)));
        } catch (JSONException e) {
            A07();
            A01.A06().A8q(A01(38, 17, 46), C04218m.A0z, new C04228n(e));
        }
    }

    public static synchronized void A09() {
        A0F(A01(25, 13, 6), A00().getBytes());
        A0F(A01(7, 18, 39), A00.A03().toString().getBytes());
    }

    public static synchronized void A0B(C1M c1m, String str, boolean z) {
        c1m.A07(z);
        if (c1m.A08() || c1m.A09()) {
            A00.A06(str);
        } else {
            A00.A08(str);
        }
    }

    public static synchronized void A0C(C8J c8j) {
        A01 = c8j;
        A02 = null;
        MA.A06.execute(new C1292d6());
    }

    public static void A0D(String str) {
        if (!A0H()) {
            return;
        }
        A02 = str;
        MA.A06.execute(new C1290d4(str));
    }

    public static void A0E(String str) {
        File file = new File(A01.getFilesDir(), str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static synchronized void A0F(String str, byte[] bArr) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(A01.getFilesDir(), str));
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            A01.A06().A8q(A01(38, 17, 46), C04218m.A0x, new C04228n(e));
        } catch (IOException e2) {
            A01.A06().A8q(A01(38, 17, 46), C04218m.A0y, new C04228n(e2));
        }
    }

    public static void A0G(JSONObject jSONObject) {
        A05 = JD.A0v(A01);
        if (!A05) {
            return;
        }
        MA.A06.execute(new C1291d5(jSONObject));
    }

    public static boolean A0H() {
        return A05;
    }

    public static boolean A0I(String str) {
        boolean z = false;
        try {
            z = A00.A03().get(str) instanceof C1M;
            return z;
        } catch (JSONException e) {
            A01.A06().A8q(A01(38, 17, 46), C04218m.A0z, new C04228n(e));
            return z;
        }
    }
}
