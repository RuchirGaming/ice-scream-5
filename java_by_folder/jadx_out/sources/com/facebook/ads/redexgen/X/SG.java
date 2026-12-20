package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SG extends QY {
    public static byte[] A01;
    public final /* synthetic */ C04409f A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-30, -15, -22, -35, -26, -15};
    }

    public SG(C04409f c04409f) {
        this.A00 = c04409f;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        if (!this.A00.A0B.A07()) {
            this.A00.A0B.A05();
            Map<String, String> mapA05 = new C0796Nu().A03(this.A00.A0H).A02(this.A00.A0B).A05();
            String strA0O = this.A00.A0F.A0O();
            if (!TextUtils.isEmpty(strA0O)) {
                String htmlHashSum = A00(0, 6, 61);
                mapA05.put(htmlHashSum, strA0O);
            }
            JT jt = this.A00.A08;
            String htmlHashSum2 = this.A00.A06.A0Q();
            jt.A8v(htmlHashSum2, mapA05);
            this.A00.A07.A0D().A2Y();
            String htmlHashSum3 = this.A00.A06.A0S();
            AnonymousClass26.A00(htmlHashSum3);
            if (this.A00.A0C != null) {
                MU mu = this.A00.A0C;
                String htmlHashSum4 = this.A00.A0D.A6i();
                mu.A3q(htmlHashSum4);
            }
        }
    }
}
