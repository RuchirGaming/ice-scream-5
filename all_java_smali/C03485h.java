package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03485h {
    public static byte[] A00;
    public static String[] A01 = {"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
    public static final AtomicReference<C03465f> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-98, -90, -95, -100, -84, -77, -94, -81, -81, -90, -95, -94, -95, -97, -88, -97, -84, -93, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 68));
    }

    public static C03465f A00() {
        C03465f c03465f = A02.get();
        if (A01[6].charAt(15) == 'M') {
            String[] strArr = A01;
            strArr[3] = "GQnQs3ZS";
            strArr[1] = "yTwJu7KeR";
            C03465f c03465f2 = c03465f;
            if (c03465f2 == null) {
                C03465f c03465fA00 = C03465f.A00();
                String[] strArr2 = A01;
                if (strArr2[3].length() != strArr2[1].length()) {
                    A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
                    return c03465fA00;
                }
            } else {
                return c03465f2;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    @androidx.annotation.Nullable
    @android.annotation.SuppressLint({"CatchGeneralException"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.X.C03465f A01(com.facebook.ads.redexgen.X.C8J r5, com.facebook.ads.redexgen.X.C03465f r6) {
        /*
            if (r6 == 0) goto Lc
            java.lang.String r0 = r6.A03()     // Catch: java.lang.Throwable -> L11
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L28
        Lc:
            com.facebook.ads.redexgen.X.5f r0 = com.facebook.ads.redexgen.X.C03535n.A00(r5)     // Catch: java.lang.Throwable -> L11
            return r0
        L11:
            r0 = move-exception
            com.facebook.ads.redexgen.X.8l r5 = r5.A06()
            int r4 = com.facebook.ads.redexgen.X.C04218m.A1F
            com.facebook.ads.redexgen.X.8n r3 = new com.facebook.ads.redexgen.X.8n
            r3.<init>(r0)
            r2 = 12
            r1 = 7
            r0 = 6
            java.lang.String r0 = A04(r2, r1, r0)
            r5.A8q(r0, r4, r3)
        L28:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C03485h.A01(com.facebook.ads.redexgen.X.8J, com.facebook.ads.redexgen.X.5f):com.facebook.ads.redexgen.X.5f");
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static C03465f A02(C8J c8j, C03465f c03465f, C03475g c03475g) {
        C03495i c03495iA00 = null;
        try {
            if (JC.A06(c8j) && (c03465f == null || TextUtils.isEmpty(c03465f.A03()))) {
                c03495iA00 = C03505j.A00(c8j.getContentResolver());
            }
        } catch (Throwable th) {
            c8j.A06().A8q(A04(12, 7, 6), C04218m.A1H, new C04228n(th));
        }
        if (c03495iA00 != null && c03495iA00.A01 != null) {
            A03.set(c03495iA00.A01);
            c03475g.A05(c03495iA00.A01);
        }
        if (c03465f == null && c03495iA00 != null && !TextUtils.isEmpty(c03495iA00.A00)) {
            return new C03465f(c03495iA00.A00, c03495iA00.A02, EnumC03455e.A05);
        }
        return c03465f;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 68);
        }
        return attributionId;
    }

    public static void A06(C03475g c03475g) {
        A02.set(c03475g.A02());
        A03.set(c03475g.A03());
    }

    @SuppressLint({"CatchGeneralException"})
    public static void A07(C8J c8j) {
        long jA01;
        C03465f upToDateAdInfo;
        try {
            C03475g c03475g = new C03475g(c8j);
            A06(c03475g);
            if (A08()) {
                return;
            }
            C03465f c03465f = A02.get();
            if (c03465f != null && !TextUtils.isEmpty(c03465f.A03())) {
                jA01 = c03465f.A01();
            } else {
                jA01 = -1;
            }
            if (jA01 > 0 && System.currentTimeMillis() - jA01 < JC.A00(c8j)) {
                return;
            }
            if (JC.A07(c8j)) {
                upToDateAdInfo = A01(c8j, A02(c8j, null, c03475g));
            } else {
                upToDateAdInfo = A02(c8j, A01(c8j, null), c03475g);
            }
            if (upToDateAdInfo != null && !TextUtils.isEmpty(upToDateAdInfo.A03())) {
                A02.set(upToDateAdInfo);
                c03475g.A04(upToDateAdInfo);
            }
        } catch (Throwable th) {
            c8j.A06().A8q(A04(12, 7, 6), C04218m.A1G, new C04228n(th));
        }
    }

    public static boolean A08() {
        boolean updated = false;
        if (LJ.A04()) {
            if (A01[0].length() != 23) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "OqjdKmMb";
            strArr[1] = "Sbvi0a9C0";
            String strA04 = A04(0, 12, 9);
            if (LJ.A05(strA04)) {
                A03.set(LJ.A01(strA04));
                updated = true;
            }
        }
        boolean zA04 = LJ.A04();
        String[] strArr2 = A01;
        if (strArr2[5].charAt(29) != strArr2[4].charAt(29)) {
            A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
            if (!zA04) {
                return updated;
            }
        } else {
            A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
            if (!zA04) {
                return updated;
            }
        }
        String strA05 = A04(19, 13, 79);
        if (LJ.A05(strA05)) {
            String strA01 = LJ.A01(strA05);
            AtomicReference<C03465f> atomicReference = A02;
            if (strA01 == null) {
                strA01 = A04(0, 0, 68);
            }
            atomicReference.set(new C03465f(strA01, false, EnumC03455e.A04));
            return true;
        }
        return updated;
    }
}
