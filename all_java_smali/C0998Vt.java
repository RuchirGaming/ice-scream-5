package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0998Vt implements CP {
    public static byte[] A03;
    public static final CS A04;
    public CR A00;
    public DL A01;
    public boolean A02;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{95, 120, 112, 117, 124, 125, 57, 109, 118, 57, 125, 124, 109, 124, 107, 116, 112, 119, 124, 57, 123, 112, 109, 106, 109, 107, 124, 120, 116, 57, 109, 96, 105, 124};
    }

    static {
        A02();
        A04 = new C0999Vu();
    }

    public static IV A00(IV iv) {
        iv.A0Y(0);
        return iv;
    }

    private boolean A03(CQ cq) throws InterruptedException, IOException {
        DH dh = new DH();
        if (!dh.A03(cq, true) || (dh.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(dh.A00, 8);
        IV iv = new IV(length);
        cq.ACp(iv.A00, 0, length);
        IV scratch = A00(iv);
        if (C1000Vv.A04(scratch)) {
            this.A01 = new C1000Vv();
        } else {
            IV scratch2 = A00(iv);
            if (C0995Vq.A06(scratch2)) {
                this.A01 = new C0995Vq();
            } else {
                IV scratch3 = A00(iv);
                if (!C0997Vs.A04(scratch3)) {
                    return false;
                }
                this.A01 = new C0997Vs();
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A00 = cr;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        if (this.A01 == null) {
            if (A03(cq)) {
                cq.ADr();
            } else {
                throw new AS(A01(0, 34, 107));
            }
        }
        if (!this.A02) {
            InterfaceC0512Cb interfaceC0512CbAF1 = this.A00.AF1(0, 1);
            this.A00.A5A();
            this.A01.A06(this.A00, interfaceC0512CbAF1);
            this.A02 = true;
        }
        return this.A01.A02(cq, cw);
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        DL dl = this.A01;
        if (dl != null) {
            dl.A05(j, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        try {
            return A03(cq);
        } catch (AS unused) {
            return false;
        }
    }
}
