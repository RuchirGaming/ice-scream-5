package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1248cO implements AnonymousClass11 {
    public static byte[] A07;
    public static String[] A08 = {"NdU3dTBV9vpPy6YybD2Qky8Xp9oiymUK", "iGXlqhzjj4re98AW13mRmUxQt0ip7heY", "i4JUsV98mtHDxTx4GI", "uX4rqc35PVKyGMlab4Ievks4AeXTKuCR", "rLO13ppjW7wMy", "YX8F9O1K3gbo5OniWABn3Un2bmHHQded", "vQnjhTu4uDmsPPd6tCmWM2PRV3nZ7tVA", "6doRqStA7fW6oocsKlayDSgQ6jqa5ScM"};
    public final /* synthetic */ long A03;
    public final /* synthetic */ F6 A04;
    public final /* synthetic */ AnonymousClass92 A05;
    public final /* synthetic */ Runnable A06;
    public boolean A02 = false;
    public boolean A01 = false;
    public boolean A00 = false;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 102);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{57, 46, 46, 51, 46, 67, 93, 73};
    }

    static {
        A01();
    }

    public C1248cO(F6 f6, Runnable runnable, long j, AnonymousClass92 anonymousClass92) {
        this.A04 = f6;
        this.A06 = runnable;
        this.A03 = j;
        this.A05 = anonymousClass92;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass11
    public final void ABL(C1284cy c1284cy) {
        if (!this.A00) {
            this.A00 = true;
            this.A04.A05(this.A05.A03(AnonymousClass96.A03), null);
        }
        if (this.A04.A06 != null) {
            this.A04.A06.A0C();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass11
    public final void ABM(C1284cy c1284cy) {
        if (c1284cy != this.A04.A00) {
            return;
        }
        this.A04.A0C().removeCallbacks(this.A06);
        F6 f6 = this.A04;
        f6.A01 = c1284cy;
        f6.A06.A0F(c1284cy);
        if (!this.A02) {
            this.A02 = true;
            this.A04.A05(this.A05.A03(AnonymousClass96.A05), this.A04.A01(this.A03));
        }
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass11
    public final void ABN(C1284cy c1284cy) {
        if (!this.A01) {
            this.A01 = true;
            F6 f6 = this.A04;
            AnonymousClass92 anonymousClass92 = this.A05;
            AnonymousClass96 anonymousClass96 = AnonymousClass96.A04;
            String[] strArr = A08;
            if (strArr[3].charAt(16) != strArr[0].charAt(16)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[3] = "w5hMaJohNUScvyTMb6YchiksjKW7iU2S";
            strArr2[0] = "lwejxTPFHVjkcDrib15s3w6szJ9sWeR6";
            f6.A05(anonymousClass92.A03(anonymousClass96), null);
        }
        this.A04.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass11
    public final void ABP(C1284cy c1284cy, K3 k3) {
        if (c1284cy != this.A04.A00) {
            return;
        }
        this.A04.A0C().removeCallbacks(this.A06);
        this.A04.A0K(c1284cy);
        if (!this.A02) {
            this.A02 = true;
            Map mapA01 = this.A04.A01(this.A03);
            mapA01.put(A00(0, 5, 58), String.valueOf(k3.A03().getErrorCode()));
            mapA01.put(A00(5, 3, 72), String.valueOf(k3.A04()));
            this.A04.A05(this.A05.A03(AnonymousClass96.A05), mapA01);
        }
        this.A04.AAW(k3);
    }
}
