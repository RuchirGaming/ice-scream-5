package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SE implements InterfaceC0806Og {
    public static byte[] A01;
    public final /* synthetic */ C04409f A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-49, -53, -64, -40};
    }

    public SE(C04409f c04409f) {
        this.A00 = c04409f;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0806Og
    public final void ACS(String str, JSONObject jSONObject) {
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AEq();
            if (JD.A1E(this.A00.A07)) {
                this.A00.A07.A09().AAH();
            }
        }
        this.A00.A0F.A0c(str, jSONObject);
    }
}
