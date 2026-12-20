package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class Z8 implements InterfaceC03766k {
    public final /* synthetic */ Z3 A00;

    public Z8(Z3 z3) {
        this.A00 = z3;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        return this.A00.A0C(new HashMap<String, Integer>() { // from class: com.facebook.ads.redexgen.X.6d
            public static byte[] A01;

            static {
                A01();
            }

            public static String A00(int i, int i2, int i3) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
                for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
                    bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 15);
                }
                return new String(bArrCopyOfRange);
            }

            public static void A01() {
                A01 = new byte[]{123, -13};
            }

            {
                put(A00(1, 1, 109), Integer.valueOf(this.A00.A00.A01.widthPixels));
                put(A00(0, 1, 4), Integer.valueOf(this.A00.A00.A01.heightPixels));
            }
        });
    }
}
