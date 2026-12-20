package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1236cA extends AbstractC02260o {
    public static byte[] A01;
    public static String[] A02 = {"7kSkrPID5YMo1WnvaMIgpKB6WIhQPZTc", "kYnVnFR0h3Yv", "", "4OZGrpocgzJPR2XOpe36kiptmUtlR1IY", "AELVZqmE3v", "ezzX0t3o6v3ClFiCUOYeN27kq8G", "mBbxV2ZqaJcWXY", "eL94qTtIFL"};
    public final /* synthetic */ C1234c8 A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-28, -13, -20, -53, -41, -42, -36, -38, -41, -44, -44, -51, -38, -120, -47, -37, -120, -42, -35, -44, -44};
    }

    static {
        A01();
    }

    public C1236cA(C1234c8 c1234c8) {
        this.A00 = c1234c8;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A06() {
        this.A00.A09.onRewardServerFailed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A07() {
        this.A00.A09.onRewardServerSuccess();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A08() {
        this.A00.A09.onRewardedVideoCompleted();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A09() {
        this.A00.A09.onRewardedVideoActivityDestroyed();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0A() {
        this.A00.A09.onRewardedVideoClosed();
        this.A00.A05.A05();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0C() {
        this.A00.A09.onAdClicked(this.A00.A0A.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0D() {
        this.A00.A09.onLoggingImpression(this.A00.A0A.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0F(InterfaceC02250n interfaceC02250n) {
        if (this.A00.A03 == null) {
            this.A00.A08.A06().A8q(A00(0, 3, 70), C04218m.A0F, new C04228n(A00(3, 18, 43)));
            return;
        }
        C1234c8 c1234c8 = this.A00;
        c1234c8.A06 = c1234c8.A03.A0E();
        AbstractC1274co abstractC1274co = (AbstractC1274co) interfaceC02250n;
        if (this.A00.A0A.A03 != null) {
            abstractC1274co.A01(this.A00.A0A.A03);
        }
        AnonymousClass21 anonymousClass21 = this.A00.A0A;
        int iA0D = abstractC1274co.A0D();
        String[] strArr = A02;
        if (strArr[4].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "61YjDYRNNN";
        strArr2[7] = "vT3ubuaNP5";
        anonymousClass21.A00 = iA0D;
        this.A00.A07 = true;
        C1234c8 c1234c9 = this.A00;
        c1234c9.A02 = c1234c9.A03.A0T();
        this.A00.A09.onAdLoaded(this.A00.A0A.A00());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02260o
    public final void A0G(K3 k3) {
        this.A00.A0B(true);
        this.A00.A0A.A0B.A0D().A2a(C0749Ly.A01(this.A00.A01), k3.A03().getErrorCode(), k3.A04());
        this.A00.A09.onError(this.A00.A0A.A00(), LK.A00(k3));
    }
}
