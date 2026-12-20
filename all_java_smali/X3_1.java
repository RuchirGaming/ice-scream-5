package com.facebook.ads.redexgen.X;

import android.content.Context;
import androidx.annotation.Nullable;
import com.facebook.ads.AdSettings;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class X3 implements C8L {
    public static X3 A06;
    public static byte[] A07;
    public static String[] A08 = {"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};

    @Nullable
    public C0U A00;

    @Nullable
    public C8K A01;

    @Nullable
    public C8Y A02;

    @Nullable
    public C9C A03;

    @Nullable
    public InterfaceC0682Jf A04;

    @Nullable
    public GC A05;

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A08;
            if (strArr[6].length() != strArr[7].length()) {
                break;
            }
            String[] strArr2 = A08;
            strArr2[6] = "Hv2WK1fJh7GnXaP";
            strArr2[7] = "jwUFRNkRPBL5IaL";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            int i5 = bArrCopyOfRange[i4] - i3;
            String[] strArr3 = A08;
            if (strArr3[4].charAt(26) != strArr3[0].charAt(26)) {
                break;
            }
            String[] strArr4 = A08;
            strArr4[2] = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG";
            strArr4[3] = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw";
            bArrCopyOfRange[i4] = (byte) (i5 - 98);
            i4++;
        }
        throw new RuntimeException();
    }

    public static void A07() {
        A07 = new byte[]{-60, -11, -64, -57, -63, -64, -13, -59, -16, 2, Ascii.DLE, Ascii.DLE, 6, Ascii.FF, Ascii.VT, -67, 1, -2, 17, -2, -67, 6, Ascii.VT, 6, 17, 6, -2, 9, 6, Ascii.ETB, 2, 1, 33, Ascii.DC4, Ascii.US, Ascii.RS, 33, 35, 2, Ascii.DC4, 34, 34, Ascii.CAN, Ascii.RS, Ascii.GS, -13, Ascii.DLE, 35, Ascii.DLE, -8, Ascii.GS, Ascii.CAN, 35, Ascii.CAN, Ascii.DLE, Ascii.ESC, Ascii.CAN, 41, Ascii.DC4, 19};
        if (A08[1].length() == 32) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        strArr[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
    }

    static {
        A07();
    }

    @Nullable
    public static C5Z A00(XS xs, @Nullable GC gc) {
        if (!JD.A19(xs) || gc == null) {
            return null;
        }
        return AbstractC03415a.A00().A01(gc);
    }

    public static C8Y A01(XS xs) {
        return C8Z.A00().A01(xs);
    }

    public static synchronized X3 A02() {
        X3 x3;
        String[] strArr = A08;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[2] = "yNOYv8BJbeG1jc93xecDuC4SV0M6ZsAO";
        strArr2[3] = "rgM7W1LhEjhuRpvAxAxTebmxK2ArHzjw";
        synchronized (X3.class) {
            if (A06 == null) {
                A06 = new X3();
            }
            x3 = A06;
        }
        return x3;
    }

    @Nullable
    public static InterfaceC0857Qf A03(XS xs) {
        if (!JD.A15(xs)) {
            return null;
        }
        return C0875Qx.A01(xs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C8L
    @Nullable
    /* JADX INFO: renamed from: A04, reason: merged with bridge method [inline-methods] */
    public final synchronized GC A7W() {
        return this.A05;
    }

    @Nullable
    public static GC A05(XS xs, C8Y c8y, @Nullable InterfaceC0857Qf interfaceC0857Qf) {
        if (!JD.A1m(xs) || interfaceC0857Qf == null) {
            return null;
        }
        return RK.A00().A01(xs, c8y, interfaceC0857Qf, C0704Kb.A04(xs), new X4(new KU(xs, A06(0, 0, 122), null, K9.A07, AdSettings.getTestAdType() != AdSettings.TestAdType.DEFAULT ? AdSettings.getTestAdType().getAdTypeString() : null, 0, AdSettings.isTestMode(xs), AdSettings.isMixedAudience(), new KE(), C0740Lp.A01(JD.A0H(xs)), null, null), xs), RI.A00().A00());
    }

    public static void A08() {
        String strA06 = A06(32, 28, 77);
        if (A08[5].length() == 20) {
            throw new RuntimeException();
        }
        A08[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        KI.A05(strA06, A06(8, 24, 59), A06(0, 8, 46));
    }

    public static void A09(XS xs, @Nullable C5Z c5z) {
        if (!JD.A19(xs) || c5z == null) {
            return;
        }
        C5X.A00().A01(c5z, xs);
    }

    public static void A0A(XS xs, @Nullable GC gc) {
        if (!JD.A0h(xs) || gc == null) {
            return;
        }
        new C03605u(xs, gc, new C03615v(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(XS xs, @Nullable GC gc) {
        if (gc == null) {
            return;
        }
        JG.A00(xs, gc);
    }

    public final synchronized void A0C(XS xs) {
        if (this.A05 != null) {
            return;
        }
        this.A02 = A01(xs);
        this.A05 = A05(xs, this.A02, A03(xs));
        A09(xs, A00(xs, this.A05));
        A0A(xs, this.A05);
        A0B(xs, this.A05);
        if (this.A05 != null) {
            this.A05.A5R();
        }
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final JT A5Z(XS xs) {
        return U4.A01(xs);
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized C8K A5n(C8J c8j) {
        if (this.A01 == null) {
            this.A01 = new X5(this);
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized C8Y A6H(C8J c8j) {
        if (this.A02 == null) {
            this.A02 = A01(c8j.A00());
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized InterfaceC04208l A6I(C8J c8j) {
        return new XJ(c8j);
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized C8M A6R(C8J c8j) {
        X6 x6;
        x6 = new X6(this, c8j);
        String[] strArr = A08;
        if (strArr[4].charAt(26) != strArr[0].charAt(26)) {
            throw new RuntimeException();
        }
        A08[1] = "2Vt1OUprKjNjnyD3";
        return x6;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    @Nullable
    public final synchronized C0U A6e(C8J c8j) {
        if (!JD.A0r(c8j)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = C0V.A00().A01(new X9(c8j));
        }
        C0U c0u = this.A00;
        if (A08[5].length() == 20) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[4] = "VIV2EvMRfEPiWlvmDKty9fFKFHJul9Yn";
        strArr[0] = "0wfCQdIt8NwFYvPKQ0QtM4LE4vJ9WdpV";
        return c0u;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized C8O A7F(C8J c8j) {
        return new X7(c8j);
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final XS A7G(Context context) {
        XS xsA00 = C8I.A00();
        if (xsA00 == null) {
            XS xs = new XS(context, this);
            C8I.A01(xs);
            return xs;
        }
        return xsA00;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized InterfaceC0682Jf A7H(XS xs) {
        if (this.A04 == null) {
            this.A04 = new UB(xs);
        }
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.C8L
    public final synchronized C9C A7N() {
        if (this.A03 == null) {
            this.A03 = new C9C();
            A08();
        }
        return this.A03;
    }
}
