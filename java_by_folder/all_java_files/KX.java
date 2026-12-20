package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class KX {
    public static byte[] A06;
    public static final M8 A07;
    public static final Executor A08;

    @Nullable
    public KW A01;

    @Nullable
    public Map<String, String> A02;
    public final XT A03;
    public final String A05;
    public long A00 = -1;
    public final KY A04 = KY.A00();

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A06 = new byte[]{61, 56, 57, 59, 59, 56, 59, 58, 122, 105, 107, 119, 117, 78, 65, 68, 72, 67, 89, 82, 95, 72, 92, 88, 72, 94, 89, 82, 68, 73, 98, 88, Ascii.VT, 121, 101, 17, Ascii.VT, 100, 101, 10, 108, 99, 102, 102, 10, 88, 79, 73, 79, 67, 92, 79, 78, Ascii.DC4, 53, 122, Ascii.FS, 51, 54, 54, 122, 63, 40, 40, 53, 40, 122, 57, 53, 62, 63, 122, 1, 127, 41, 7, 122, 127, 41, 38, 7, 72, 6, Ascii.CR, Ascii.FS, Ascii.US, 7, Ascii.SUB, 3, 72, Ascii.VT, 7, 6, 6, Ascii.CR, Ascii.VT, Ascii.FS, 1, 7, 6, 88, 90, 81, 90, 77, 86, 92, 40, 35, 50, 49, 41, 52, 45, 55, 54, Ascii.US, 48, 53, 53, 17, 54, 54, 50};
    }

    static {
        A0A();
        A07 = new M8();
        A08 = Executors.newCachedThreadPool(A07);
    }

    public KX(XT xt) {
        this.A03 = xt;
        this.A05 = C0704Kb.A01(xt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC0858Qg A03(long j, KU ku) {
        return new TZ(this, ku, j);
    }

    private void A09() {
        XT xt = this.A03;
        if (xt == null || !C0875Qx.A0A(xt)) {
            return;
        }
        C04228n c04228n = new C04228n(A05(8, 5, 107));
        c04228n.A03(1);
        this.A03.A06().A8q(A05(107, 7, 22), C04218m.A1l, c04228n);
    }

    private void A0B(int i, String str) {
        String strA05 = A05(114, 10, 9);
        KI.A05(strA05, A05(37, 16, 122), A05(0, 8, 90));
        KI.A04(strA05, String.format(Locale.US, A05(53, 26, 10), Integer.valueOf(i), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C(K3 k3) {
        KW kw = this.A01;
        if (kw != null) {
            kw.AAW(k3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(K3 k3) {
        M1.A00(new TX(this, k3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(TW tw) {
        KW kw = this.A01;
        if (kw != null) {
            kw.ACC(tw);
        }
    }

    private void A0K(TW tw) {
        C8P c8pA04;
        M1.A00(new TY(this, tw));
        if (JD.A1e(this.A03) && (c8pA04 = this.A03.A04()) != null) {
            c8pA04.A5R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(String str, long j, KU ku) {
        String str2;
        try {
            try {
                C0703Ka c0703KaA06 = this.A04.A06(this.A03, str, j);
                AnonymousClass94 anonymousClass94A00 = c0703KaA06.A00();
                XS xsA00 = this.A03.A00();
                xsA00.A01().A8k(xsA00, str);
                if (anonymousClass94A00 != null) {
                    JD.A0O(this.A03).A25(anonymousClass94A00.A08());
                    this.A03.A06().A9M();
                    C2A.A0O(this.A03.A00(), anonymousClass94A00.A06());
                    KT.A05(anonymousClass94A00.A05().A0B(), ku);
                    MJ.A01(this.A03, A08, anonymousClass94A00);
                    C04228n c04228n = new C04228n(A05(30, 7, 123) + LZ.A02());
                    c04228n.A04(1);
                    c04228n.A08(false);
                    this.A03.A06().A9G(A05(100, 7, 111), C04218m.A1L, c04228n);
                }
                int i = KV.A00[c0703KaA06.A01().ordinal()];
                if (i == 1) {
                    TW tw = (TW) c0703KaA06;
                    if (anonymousClass94A00 != null) {
                        if (anonymousClass94A00.A05().A0E()) {
                            KT.A07(str, ku);
                        }
                        if (this.A02 != null) {
                            str2 = this.A02.get(A05(13, 17, 93));
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.isEmpty(c0703KaA06.A02()) && !TextUtils.isEmpty(str2)) {
                            this.A03.A01().ADq(this.A03, str2, c0703KaA06.A02());
                        }
                    }
                    this.A03.A0D().A2k(C0749Ly.A01(this.A00));
                    A0K(tw);
                    return;
                }
                if (i != 2) {
                    AdErrorType adErrorType = AdErrorType.UNKNOWN_RESPONSE;
                    this.A03.A0D().A2j(C0749Ly.A01(this.A00), adErrorType.getErrorCode(), str, adErrorType.isPublicError());
                    A0D(K3.A01(adErrorType, str));
                    return;
                }
                TV tv = (TV) c0703KaA06;
                String strA04 = tv.A04();
                AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(tv.A03(), AdErrorType.ERROR_MESSAGE);
                A0B(tv.A03(), strA04);
                if (strA04 == null) {
                    strA04 = str;
                }
                this.A03.A0D().A2j(C0749Ly.A01(this.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), strA04, adErrorTypeAdErrorTypeFromCode.isPublicError());
                A0D(K3.A01(adErrorTypeAdErrorTypeFromCode, strA04));
            } catch (Exception e) {
                e = e;
                String message = e.getMessage();
                AdErrorType adErrorType2 = AdErrorType.PARSER_FAILURE;
                this.A03.A0D().A2j(C0749Ly.A01(this.A00), adErrorType2.getErrorCode(), message, adErrorType2.isPublicError());
                A0D(K3.A01(adErrorType2, message));
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(String str, long j, KU ku) {
        A08.execute(new C0930Ta(this, str, j, ku));
    }

    public final void A0N(KU ku) {
        this.A00 = System.currentTimeMillis();
        if (C0747Lw.A00(this.A03) == EnumC0746Lv.A07) {
            A09();
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String strA05 = A05(79, 21, 56);
            this.A03.A0D().A2j(C0749Ly.A01(this.A00), adErrorType.getErrorCode(), strA05, adErrorType.isPublicError());
            A0D(new K3(adErrorType, strA05));
            return;
        }
        C04308v.A0B(this.A03);
        if (KT.A08(ku)) {
            MA.A06.execute(new C0932Tc(this));
            String strA02 = KT.A02(ku);
            if (strA02 != null) {
                this.A03.A0D().AFB();
                A0M(strA02, 0L, ku);
                return;
            } else {
                AdErrorType adErrorType2 = AdErrorType.LOAD_TOO_FREQUENTLY;
                this.A03.A0D().A2j(C0749Ly.A01(this.A00), adErrorType2.getErrorCode(), adErrorType2.getDefaultErrorMessage(), adErrorType2.isPublicError());
                A0D(K3.A01(adErrorType2, null));
                return;
            }
        }
        A08.execute(new C0931Tb(this, ku));
    }

    public final void A0O(KW kw) {
        this.A01 = kw;
    }
}
