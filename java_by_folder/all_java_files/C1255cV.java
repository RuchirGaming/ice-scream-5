package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1255cV extends AbstractRunnableC0722Kv {
    public static byte[] A03;
    public final /* synthetic */ C1287d1 A00;
    public final /* synthetic */ C02531p A01;
    public final /* synthetic */ F8 A02;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{32, 5, 0, 17, Ascii.NAK, 4, 19, 65, Ascii.NAK, 8, Ascii.FF, 4, Ascii.SO, Ascii.DC4, Ascii.NAK, 79};
    }

    public C1255cV(F8 f8, C02531p c02531p, C1287d1 c1287d1) {
        this.A02 = f8;
        this.A01 = c02531p;
        this.A00 = c1287d1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A02.A0N(this.A01);
        this.A02.A0K(this.A00);
        this.A02.AAW(new K3(AdErrorType.NETWORK_ERROR, A00(0, 16, 43)));
    }
}
