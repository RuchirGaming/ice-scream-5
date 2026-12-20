package com.facebook.ads.redexgen.X;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1061Ye implements InterfaceC03766k {
    public static byte[] A01;
    public final /* synthetic */ YQ A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{123, -71, -72, -86, -111, -100};
    }

    public C1061Ye(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (this.A00.A06 != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < i; i++) {
                sb.append(this.A00.A06[i]);
                int i2 = this.A00.A06.length;
                if (i != i2 - 1) {
                    sb.append(A00(0, 1, 29));
                }
            }
            AbstractC03916z signalValueTypeDef = this.A00.A08(AnonymousClass78.A08(sb.toString().getBytes(A00(1, 5, 16)), AnonymousClass77.A06));
            return signalValueTypeDef;
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
