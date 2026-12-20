package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1229bz implements InterfaceC0741Lq<Bundle> {
    public static byte[] A06;
    public static String[] A07 = {"SAMNpPFpITUhS5O2wArhouwTSBZGJm", "j9883o", "ez1Iu7S0g9Y3okmD0rAeLGMZx9C5J", "cx0ufmmqihH41YoN2BIvmgQC03N5OWKz", "xpotzx92kYS", "WaPg1x3uwEHiu", "28liF7Ug1fq7LT93Jkda", "DJaApxMs4P8Fw5vQM3hjBZIJlCayXT4o"};
    public AnonymousClass29 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final AnonymousClass27 A04;
    public final AnonymousClass29 A05;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A06 = new byte[]{43, 39, 37, 56, 36, 45, 60, 45, 84, 95, 85, 84, 85, Ascii.NAK, 4, Ascii.SYN, Ascii.SYN, 0, 1, 100, 117, 99, 100, 67, 100, 113, 100, 99, 111, 112, 124, 110, 120, 123, 117, 124, 74, 109, 120, 109, 106};
    }

    static {
        A04();
    }

    public C1229bz(AnonymousClass27 anonymousClass27) {
        this.A02 = false;
        this.A03 = false;
        this.A01 = false;
        this.A04 = anonymousClass27;
        this.A05 = new AnonymousClass29(anonymousClass27.A01);
        this.A00 = new AnonymousClass29(anonymousClass27.A01);
    }

    public C1229bz(AnonymousClass27 anonymousClass27, Bundle bundle) {
        this.A02 = false;
        this.A03 = false;
        this.A01 = false;
        this.A04 = anonymousClass27;
        this.A05 = (AnonymousClass29) C0735Lk.A00(bundle.getByteArray(A00(19, 9, 23)));
        this.A00 = (AnonymousClass29) C0735Lk.A00(bundle.getByteArray(A00(28, 13, 30)));
        this.A02 = bundle.getBoolean(A00(8, 5, 54));
        this.A03 = bundle.getBoolean(A00(13, 6, 98));
        this.A01 = bundle.getBoolean(A00(0, 8, 79));
    }

    private void A01() {
        this.A01 = true;
        A02();
    }

    private void A02() {
        this.A02 = true;
        this.A04.A00(this.A01, this.A03, this.A03 ? this.A00 : this.A05);
    }

    private void A03() {
        this.A03 = true;
        A01();
    }

    public final Bundle A05() {
        Bundle bundle = new Bundle();
        bundle.putByteArray(A00(28, 13, 30), C0735Lk.A01(this.A00));
        bundle.putByteArray(A00(19, 9, 23), C0735Lk.A01(this.A05));
        bundle.putBoolean(A00(8, 5, 54), this.A02);
        bundle.putBoolean(A00(13, 6, 98), this.A03);
        bundle.putBoolean(A00(0, 8, 79), this.A01);
        return bundle;
    }

    public final void A06() {
        if (!this.A02) {
            this.A00.A03();
        }
    }

    public final void A07(double d, double d2) {
        double dA01;
        if (this.A02) {
            return;
        }
        AnonymousClass29 anonymousClass29 = this.A05;
        if (A07[5].length() != 13) {
            throw new RuntimeException();
        }
        A07[4] = "MN6YiANN1x8";
        anonymousClass29.A04(d, d2);
        this.A00.A04(d, d2);
        if (this.A04.A03) {
            dA01 = this.A00.A00().A03();
        } else {
            dA01 = this.A00.A00().A01();
        }
        if (this.A04.A00 >= 0.0d && this.A05.A00().A04() > this.A04.A00 && dA01 == 0.0d) {
            A01();
        } else if (dA01 >= this.A04.A02) {
            A03();
        }
    }
}
