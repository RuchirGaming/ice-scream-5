package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0987Vh implements DV {
    public static byte[] A06;
    public static String[] A07 = {"Jiy", "2wEJIBTa4RvP8yrIwKSodHRjo9", "akcZBAKpF", "EuZb8kUx1OZ", "XeLxT4hCbfpB8vk3L3qpbFThh9kK", "oaj", "R8TqjunyKtvNfOkCV", "nGIequV"};
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<C0533Dg> A04;
    public final InterfaceC0512Cb[] A05;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{117, 100, 100, 120, 125, 119, 117, 96, 125, 123, 122, 59, 112, 98, 118, 103, 97, 118, 103};
    }

    static {
        A01();
    }

    public C0987Vh(List<C0533Dg> list) {
        this.A04 = list;
        this.A05 = new InterfaceC0512Cb[list.size()];
    }

    private boolean A02(IV iv, int i) {
        if (iv.A04() == 0) {
            return false;
        }
        if (iv.A0E() != i) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A46(IV iv) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(iv, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(iv, 0)) {
                return;
            }
            int iA06 = iv.A06();
            int iA04 = iv.A04();
            for (InterfaceC0512Cb output : this.A05) {
                iv.A0Y(iA06);
                output.AE4(iv, iA04);
            }
            this.A01 += iA04;
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void A4T(CR cr, C0536Dj c0536Dj) {
        int i = 0;
        while (true) {
            InterfaceC0512Cb[] interfaceC0512CbArr = this.A05;
            String[] strArr = A07;
            if (strArr[7].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[6] = "6Yign7KSgGvnaQ3UG";
            strArr2[0] = "Q7U";
            if (i < interfaceC0512CbArr.length) {
                C0533Dg c0533Dg = this.A04.get(i);
                c0536Dj.A05();
                InterfaceC0512Cb interfaceC0512CbAF1 = cr.AF1(c0536Dj.A03(), 3);
                interfaceC0512CbAF1.A5S(Format.A0A(c0536Dj.A04(), A00(0, 19, 88), null, -1, 0, Collections.singletonList(c0533Dg.A02), c0533Dg.A01, null));
                this.A05[i] = interfaceC0512CbAF1;
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACl() {
        if (this.A03) {
            for (InterfaceC0512Cb interfaceC0512Cb : this.A05) {
                interfaceC0512Cb.AE5(this.A02, 1, this.A01, 0, null);
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void ACm(long j, boolean z) {
        if (!z) {
            return;
        }
        this.A03 = true;
        this.A02 = j;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.DV
    public final void AE8() {
        this.A03 = false;
    }
}
