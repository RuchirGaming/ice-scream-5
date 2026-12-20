package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DeflaterOutputStream;
import okhttp3.internal.http.StatusLine;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class X0 implements C9G {

    @Nullable
    public static PackageInfo A03;
    public static LT A04;

    @Nullable
    public static String A05;
    public static boolean A06;
    public static byte[] A07;
    public static String[] A08 = {"rjWu3o3XUIKJimpXtRLH", "N3hUjd9gC1zTrolrzHWDwio6K0KaeF7v", "V8BOZxTrBek9nlJry76rEN1tEiA1lgnf", "2kaCuDD1e44XjFqxj97oS3bW7Y4jUXps", "VcJxC1jbHxk7XwGyeCWvHwY9E4qRcx1x", "dO6RHNbAuKw0kDbwpnJR", "8jPNINbp0cYAxxIn", "ugIdyp1aSJPFHYCiUHctz2XPYC5YD6Ud"};
    public static final C0T[] A09;
    public static final AtomicBoolean A0A;
    public static final AtomicInteger A0B;
    public final C03615v A00;
    public final C8J A01;
    public final C04318w A02;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A08[6].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[1] = "AJGqtkftO03LFXDJsHlFXR4ujVWNfKsn";
            strArr[7] = "0weTThgY8dzMPuXGgH30KJvXs1017h9U";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 73);
            i4++;
        }
    }

    public static void A08() {
        A07 = new byte[]{40, Ascii.CR, Ascii.NAK, Ascii.ETB, Ascii.ETB, 17, 7, 7, Ascii.GS, Ascii.SYN, Ascii.GS, Ascii.CAN, Ascii.GS, 0, Ascii.CR, Ascii.VT, 17, Ascii.SUB, Ascii.NAK, Ascii.SYN, Ascii.CAN, 17, Ascii.DLE, 41, 46, 56, 45, 42, 60, 87, 98, 109, 98, 111, 108, 100, 85, 68, 68, 75, 89, 93, 90, 75, 71, 80, 95, 75, 66, 81, 70, 71, 93, 91, 90, 78, 92, 71, 78, 92, 44, 62, 36, 41, 86, 67, 67, 69, 94, 85, 66, 67, 94, 88, 89, 72, 94, 83, 106, 97, 108, 108, 109, 122, 119, 124, 103, 99, 109, 102, 119, 109, 112, 124, 122, 105, 123, 62, 41, 50, 56, 48, 57, 79, 77, 92, 92, 73, 72, 83, 69, 72, 95, Ascii.NAK, Ascii.ETB, 4, 4, Ascii.US, 19, 4, 67, 70, 83, 70, 88, 87, 85, 72, 68, 66, 84, 84, 78, 73, SignedBytes.MAX_POWER_OF_TWO, 88, 72, 87, 83, 78, 72, 73, 84, 92, 89, 76, 89, 71, 72, 74, 87, 91, 93, 75, 75, 81, 86, 95, 71, 87, 72, 76, 81, 87, 86, 75, 71, 91, 87, 77, 86, 76, 74, 65, 111, 106, 127, 106, 116, 123, 121, 100, 104, 110, 120, 120, 98, 101, 108, 116, 100, 123, 127, 98, 100, 101, 120, 116, 120, 127, 106, 127, 110, Ascii.FS, Ascii.GS, Ascii.SYN, Ascii.VT, 17, Ascii.FF, 1, Ascii.CR, Ascii.RS, 5, 5, Ascii.SO, 7, Ascii.DC4, 8, 4, Ascii.EM, Ascii.SO, Ascii.DC4, Ascii.SO, Ascii.GS, Ascii.SO, 5, Ascii.US, Ascii.CAN, 48, 35, 56, 56, 51, 58, 41, 58, 57, 49, 49, 51, 50, Ascii.RS, 57, 49, 52, 61, 60, 120, 44, 55, 120, 58, 45, 49, 52, 60, 120, 45, 43, 61, 42, 120, 44, 55, 51, 61, 54, 95, 86, 68, 72, 82, 79, 88, 71, 91, 86, 78, 82, 69, 52, 57, 59, 60, 48, 61, 38, 58, 56, 58, 49, 60, 38, 45, 42, 38, 52, 42, 37, 40, 51, 63, 35, 57, 62, 47, 41, 47, 40, 53, 50, 39, 42, 42, 35, 52, 75, 72, 68, 70, 75, 66, 109, 97, 107, 101, 5, Ascii.CR, Ascii.FF, 1, 9, Ascii.FS, 1, 7, 6, Ascii.ETB, Ascii.ESC, Ascii.CR, Ascii.SUB, Ascii.RS, 1, Ascii.VT, Ascii.CR, 72, 67, 82, 81, 73, 84, 77, 89, 82, 95, 86, 67, 93, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 91, 74, 75, Ascii.SI, 9, Ascii.ESC, 2, Ascii.ESC, Ascii.US, 2, Ascii.FS, Ascii.CR, Ascii.CR, 2, Ascii.DC4, 19, Ascii.SO, 9, Ascii.FS, 17, 17, Ascii.CAN, Ascii.EM, 96, 102, 116, 109, 116, 112, 109, 115, 98, 98, 109, 100, 119, 96, 97, 123, 125, 124, 97, 113, 96, 119, 119, 124, 109, 122, 119, 123, 117, 122, 102, 63, 47, 62, 41, 41, 34, 51, 59, 37, 40, 56, 36, 127, 104, 103, 115, 111, 109, 124, 109, 110, 101, 96, 101, 120, 117, 53, 35, 53, 53, 47, 41, 40, 57, 50, 47, 43, 35, Ascii.SUB, 1, 6, Ascii.ESC, Ascii.SYN, 70, SignedBytes.MAX_POWER_OF_TWO, 86, 65, 76, 82, 84, 86, 93, 71, 33, 54, 59, 39, 54, 37, 54, 58, 36, 115, 113, 122, 113, 102, 125, 119, 118, 109, 116, 116};
    }

    static {
        A08();
        A0A = new AtomicBoolean();
        A0B = new AtomicInteger(0);
        A05 = null;
        A06 = false;
        A09 = new C0T[]{C0T.A10, C0T.A0e, C0T.A11, C0T.A19, C0T.A0v, C0T.A0x, C0T.A1u, C0T.A1v, C0T.A1w};
    }

    public X0(C8J c8j, boolean z, C03615v c03615v) {
        this.A01 = c8j;
        this.A02 = new C04318w(c8j);
        this.A00 = c03615v;
        A09(c8j, z);
    }

    @Nullable
    public static synchronized PackageInfo A00(C8J c8j) {
        if (!A06) {
            A03 = C0730Lf.A00(c8j);
            A06 = true;
        }
        return A03;
    }

    public static synchronized LT A01(C8J c8j) {
        if (A04 == null) {
            A04 = LU.A00(c8j.A03().A8H());
        }
        return A04;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String A04(C8J c8j, String str) {
        try {
            PackageManager packageManager = c8j.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return C0728Lb.A03(packageManager.getApplicationInfo(str, 0).sourceDir);
        } catch (Exception e) {
            if (A0A.compareAndSet(false, true)) {
                c8j.A06().A8q(A03(474, 7, 93), C04218m.A1E, new C04228n(e));
            }
            return null;
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A09(final C8J c8j, boolean z) {
        if (!A0B.compareAndSet(0, 1)) {
            return;
        }
        A01(c8j);
        try {
            final SharedPreferences sharedPreferencesA00 = C0708Kg.A00(c8j);
            final C04318w c04318w = new C04318w(c8j);
            final String str = A03(26, 4, 37) + c04318w.A05();
            A05 = sharedPreferencesA00.getString(str, null);
            FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.redexgen.X.9I
                public static byte[] A04;
                public static String[] A05 = {"XdxsWQHKmAYrPa6mv803llFsbG6xUBv1", "0ZMGl2pSIAaZIEqvxPmnMQII5PMyDfzp", "xK6bN8ERsE3qlK", "WJOztIfqKvqLg1zb8DcclROO5I1m6hYl", "NZ35AS4Ok4U2uFg9Bn0RAVLmEZFAhNaA", "i6NGDYiwjEbiTB59W8H8ewYatIcL2Rm5", "tt3j", "3tQ5yRyF2hXRO3n7qZm1zDaXW"};

                public static String A01(int i, int i2, int i3) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
                    int i4 = 0;
                    while (true) {
                        int length = bArrCopyOfRange.length;
                        if (A05[2].length() != 14) {
                            throw new RuntimeException();
                        }
                        A05[0] = "ijq86j9eF5Bfako4vk0V9m1lrfYXSgO1";
                        if (i4 >= length) {
                            return new String(bArrCopyOfRange);
                        }
                        bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 105);
                        i4++;
                    }
                }

                public static void A02() {
                    A04 = new byte[]{124, 125, 115, 110, 125, 109, 106, 102, 100, 39, 104, 103, 109, 123, 102, 96, 109, 39, 127, 108, 103, 109, 96, 103, 110, 120, 104, 122, 107, 114, 78, 94, 65, 74, 78, 111, 109, 102, 109, 122, 97, 107};
                }

                static {
                    A02();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:10:0x0034  */
                /* JADX WARN: Code duplicated, block: B:6:0x0017  */
                /* JADX WARN: Code duplicated, block: B:8:0x001f  */
                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
                public final Boolean call() throws Exception {
                    String strA01 = null;
                    if (Build.VERSION.SDK_INT < 31) {
                        if (A01(0, 1, 70).equals(Build.VERSION.CODENAME)) {
                            if (JD.A1o(c8j)) {
                                if (A01(6, 19, 96).equals(c04318w.A0A())) {
                                    strA01 = C0728Lb.A01(c8j);
                                }
                            }
                        }
                    } else if (JD.A1o(c8j)) {
                        if (A01(6, 19, 96).equals(c04318w.A0A())) {
                            strA01 = C0728Lb.A01(c8j);
                        }
                    }
                    if (strA01 == null) {
                        C8J c8j2 = c8j;
                        String unused = X0.A05 = X0.A04(c8j2, c8j2.getPackageName());
                    } else {
                        if (JD.A13(c8j)) {
                            C8J c8j3 = c8j;
                            String strA04 = X0.A04(c8j3, c8j3.getPackageName());
                            C04228n c04228n = new C04228n(A01(1, 5, 119));
                            c04228n.A03(1);
                            c04228n.A04(1);
                            c04228n.A08(false);
                            JSONObject checksumsJson = new JSONObject();
                            checksumsJson.put(A01(25, 5, 114), strA01);
                            checksumsJson.put(A01(30, 5, 68), strA04);
                            c04228n.A05(checksumsJson);
                            c8j.A06().A8r(A01(35, 7, 97), C04218m.A17, c04228n);
                        }
                        String unused2 = X0.A05 = strA01;
                    }
                    sharedPreferencesA00.edit().putString(str, X0.A05).apply();
                    X0.A0B.set(2);
                    return true;
                }
            });
            Executors.newSingleThreadExecutor().submit(futureTask);
            if (z) {
                futureTask.get();
            }
        } catch (Exception unused) {
            A0B.set(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x01bb  */
    @Override // com.facebook.ads.redexgen.X.C9G
    public final Map<String, String> A6S() {
        String strA6b;
        A09(this.A01, false);
        C04308v.A0B(this.A01);
        C04308v.A08(this.A01);
        HashMap map = new HashMap();
        C9D.A02(this.A01, map);
        map.put(A03(316, 6, 78), Locale.getDefault().toString());
        float f = LY.A00;
        int i = this.A01.getResources().getDisplayMetrics().widthPixels;
        int i2 = this.A01.getResources().getDisplayMetrics().heightPixels;
        map.put(A03(203, 7, 17), String.valueOf(f));
        int screenHeight = (int) (i / f);
        map.put(A03(412, 12, 37), String.valueOf(screenHeight));
        int screenHeight2 = (int) (i2 / f);
        map.put(A03(399, 13, 123), String.valueOf(screenHeight2));
        map.put(A03(64, 14, 94), C03485h.A03());
        map.put(A03(298, 9, 37), C03485h.A00().A02().name());
        map.put(A03(284, 14, 48), String.valueOf(C03485h.A00().A01()));
        map.put(A03(97, 6, 53), C9L.A03(this.A01, this.A02));
        map.put(A03(113, 7, 31), this.A02.A07());
        map.put(A03(322, 4, 105), this.A02.A08());
        int screenHeight3 = A01(this.A01).A00;
        map.put(A03(355, 6, 70), String.valueOf(screenHeight3));
        map.put(A03(StatusLine.HTTP_TEMP_REDIRECT, 9, 47), this.A02.A0A());
        map.put(A03(424, 14, 101), LL.A01());
        int screenHeight4 = C0747Lw.A00(this.A01).A00;
        map.put(A03(343, 12, 79), String.valueOf(screenHeight4));
        map.put(A03(438, 12, 47), C0749Ly.A02(this.A01.A07().A01()));
        String str = A05;
        if (str != null) {
            String strA03 = A03(23, 3, 33);
            String[] strArr = A08;
            String str2 = strArr[1];
            String str3 = strArr[7];
            int iCharAt = str2.charAt(17);
            int screenHeight5 = str3.charAt(17);
            if (iCharAt != screenHeight5) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[1] = "AqiFfSJaVcvWeekshHh0ldvtL31lvyuj";
            strArr2[7] = "9HeqxNTbWRKyR8KfBHSSaEFZWfPVqzw4";
            map.put(strA03, str);
        }
        String bidderTokenExtras = LU.A02(this.A01);
        String[] strArr3 = A08;
        String str4 = strArr3[0];
        String str5 = strArr3[5];
        int length = str4.length();
        int screenHeight6 = str5.length();
        if (length != screenHeight6) {
            if (bidderTokenExtras != null) {
                map.put(A03(55, 5, 70), bidderTokenExtras);
            }
        } else {
            String[] strArr4 = A08;
            strArr4[1] = "BCkwQrwTZAh8DbNWYHcyNfiOEn9j0AAp";
            strArr4[7] = "Pk3Ope4wXmj489nPkHNYEkNTYlpVjL8G";
            if (bidderTokenExtras != null) {
                map.put(A03(55, 5, 70), bidderTokenExtras);
            }
        }
        map.put(A03(450, 5, 6), String.valueOf(LZ.A05(this.A01)));
        String strA6u = this.A01.A03().A6u();
        if (strA6u != null) {
            String mediationService = A03(326, 17, 1);
            map.put(mediationService, strA6u);
        }
        String strValueOf = String.valueOf(this.A02.A0B());
        String mediationService2 = A03(2, 21, 29);
        map.put(mediationService2, strValueOf);
        if (this.A02.A02() != -1) {
            String strValueOf2 = String.valueOf(this.A02.A02());
            String mediationService3 = A03(36, 19, 93);
            map.put(mediationService3, strValueOf2);
        }
        String strA05 = C9B.A05(this.A01);
        String mediationService4 = A03(465, 9, 62);
        map.put(mediationService4, strA05);
        String strA01 = C0729Le.A01(C04308v.A02());
        String mediationService5 = A03(30, 6, 106);
        map.put(mediationService5, strA01);
        if (JC.A05(this.A01) && (strA6b = this.A01.A03().A6b()) != null) {
            String fbLoginASID = A03(60, 4, 36);
            map.put(fbLoginASID, strA6b);
        }
        C8X c8xA6G = this.A01.A05().A6G();
        String strA04 = A03(174, 29, 98);
        String strA06 = A03(143, 31, 81);
        String bidderTokenExtras2 = A03(120, 23, 78);
        if (c8xA6G != null) {
            map.put(bidderTokenExtras2, c8xA6G.A08());
            map.put(strA06, String.valueOf(c8xA6G.A05()));
            map.put(strA04, String.valueOf(c8xA6G.A06()));
        } else {
            String strA07 = A03(481, 4, 81);
            map.put(bidderTokenExtras2, strA07);
            map.put(strA06, strA07);
            map.put(strA04, strA07);
        }
        map.put(A03(103, 10, 69), C02320u.A00());
        String bidderTokenExtras3 = this.A00.A03(this.A01);
        if (bidderTokenExtras3 != null && !TextUtils.isEmpty(bidderTokenExtras3)) {
            map.put(A03(78, 19, 97), bidderTokenExtras3);
        }
        map.put(A03(267, 13, 94), String.valueOf(this.A01.A02().A7u()));
        map.put(A03(228, 13, 63), String.valueOf(C8g.A0H(this.A01)));
        StringBuilder sb = new StringBuilder();
        C0T[] c0tArr = A09;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = c0tArr[i3].A02();
            sb.append(i4 + 4000);
            int i5 = c0tArr.length;
            if (i3 != i5 - 1) {
                sb.append(A03(1, 1, 104));
            }
        }
        String bidderTokenExtras4 = sb.toString();
        String[] strArr5 = A08;
        if (strArr5[0].length() != strArr5[5].length()) {
            throw new RuntimeException();
        }
        A08[6] = "RdA";
        map.put(A03(210, 18, 2), bidderTokenExtras4);
        PackageInfo packageInfoA00 = A00(this.A01);
        map.put(A03(361, 20, 20), String.valueOf(packageInfoA00 != null));
        if (packageInfoA00 != null) {
            map.put(A03(381, 18, 123), String.valueOf(packageInfoA00.versionCode));
        }
        return map;
    }

    @Override // com.facebook.ads.redexgen.X.C9G
    public final String A7S() {
        return A7T(C9F.A00());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x010d A[Catch: IOException -> 0x0115, TryCatch #0 {IOException -> 0x0115, blocks: (B:28:0x0108, B:30:0x010d, B:32:0x0112), top: B:36:0x0108 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0112 A[Catch: IOException -> 0x0115, TRY_LEAVE, TryCatch #0 {IOException -> 0x0115, blocks: (B:28:0x0108, B:30:0x010d, B:32:0x0112), top: B:36:0x0108 }] */
    @Override // com.facebook.ads.redexgen.X.C9G
    public final String A7T(C9E c9e) {
        A09(this.A01, true);
        ByteArrayOutputStream byteArrayOutputStream = null;
        Base64OutputStream base64OutputStream = null;
        DeflaterOutputStream deflaterOutputStream = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                Map<String, String> mapA6S = A6S();
                if (TextUtils.isEmpty(C03485h.A00().A03())) {
                    C03485h.A07(this.A01);
                }
                mapA6S.put(A03(280, 4, 52), C03485h.A00().A03());
                mapA6S.put(A03(455, 10, 90), C9L.A06(this.A02, this.A01, false));
                if (JD.A1F(this.A01)) {
                    mapA6S.put(A03(103, 10, 69), C02320u.A00());
                }
                Iterator<Map.Entry<String, String>> it = mapA6S.entrySet().iterator();
                while (it.hasNext()) {
                    if (!c9e.A2N(it.next().getKey())) {
                        it.remove();
                    }
                }
                deflaterOutputStream.write(new JSONObject(mapA6S).toString().getBytes());
                deflaterOutputStream.close();
                String strReplaceAll = byteArrayOutputStream.toString().replaceAll(A03(0, 1, 107), A03(0, 0, 37));
                try {
                    deflaterOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return strReplaceAll;
            } catch (IOException e) {
                throw new RuntimeException(A03(241, 26, 17), e);
            }
        } catch (Throwable th) {
            String[] strArr = A08;
            if (strArr[1].charAt(17) != strArr[7].charAt(17)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "tBEywTa582eygB6ZDfuZ";
            strArr2[5] = "t5OASyUSxnrvHDDzBp0B";
            if (deflaterOutputStream != null) {
                try {
                    deflaterOutputStream.close();
                    if (base64OutputStream != null) {
                        base64OutputStream.close();
                    }
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                } catch (IOException unused2) {
                    throw th;
                }
            } else {
                if (base64OutputStream != null) {
                    base64OutputStream.close();
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
            }
            throw th;
        }
    }
}
