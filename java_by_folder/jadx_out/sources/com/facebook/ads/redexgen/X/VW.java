package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class VW implements InterfaceC0530Dd {
    public static byte[] A03;
    public static String[] A04 = {"9dIhF2X5qYPGZcPrMQjFeU2FMq4Icb5t", "C7lZKzl2OzNugbLE4QJixcZrlcSgCGI7", "v7kvgcbsYqtq4Ou8B7XlURjv8wkzUozH", "8BzUB2zJ4MAZsKVthH28T9QXZJlG29jD", "wOgdV6BnuyxARX3Rbc0CvFDDXWIKfgjM", "mpBmZ", "f47n1mRwiFyOsV4myeWB5UC2YKJiwKop", "3tKYH9iJUyIyPmbH9Trftcv4NWgUsp5b"};
    public InterfaceC0512Cb A00;
    public C0660Ih A01;
    public boolean A02;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Ascii.VT, Ascii.SUB, Ascii.SUB, Ascii.SYN, 19, Ascii.CR, Ascii.VT, Ascii.RS, 19, Ascii.EM, Ascii.CAN, -39, 34, -41, Ascii.GS, Ascii.CR, Ascii.RS, Ascii.SI, -35, -33};
    }

    static {
        A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A46(IV iv) {
        if (!this.A02) {
            if (this.A01.A05() == C.TIME_UNSET) {
                return;
            }
            this.A00.A5S(Format.A02(null, A00(0, 20, 74), this.A01.A05()));
            this.A02 = true;
        }
        int iA04 = iv.A04();
        this.A00.AE4(iv, iA04);
        InterfaceC0512Cb interfaceC0512Cb = this.A00;
        if (A04[0].charAt(13) != 'c') {
            throw new RuntimeException();
        }
        A04[0] = "M4wOXnroCREOIcf8T96EgrMDUu9ExHmM";
        interfaceC0512Cb.AE5(this.A01.A04(), 1, iA04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A8C(C0660Ih c0660Ih, CR cr, C0536Dj c0536Dj) {
        this.A01 = c0660Ih;
        c0536Dj.A05();
        this.A00 = cr.AF1(c0536Dj.A03(), 4);
        this.A00.A5S(Format.A0B(c0536Dj.A04(), A00(0, 20, 74), null, -1, null));
    }
}
