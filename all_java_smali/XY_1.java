package com.facebook.ads.redexgen.X;

import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class XY extends AbstractRunnableC0722Kv {
    public static byte[] A02;
    public final /* synthetic */ XX A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{117, 87, 85, 94, 83, Ascii.SYN, 80, 87, 95, 90, Ascii.CAN, 77, 111, 109, 102, 107, 46, 125, 123, 109, 109, 107, 125, 125, 32};
    }

    public XY(XX xx, AtomicBoolean atomicBoolean) {
        this.A00 = xx;
        this.A01 = atomicBoolean;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                this.A00.A02.A0G(EnumC0677Ja.A0H);
                C7M.A02(this.A00.A02.A04, this.A00.A01, C7M.A00, A00(11, 14, 17), this.A00.A02.A00);
                this.A00.A02.A0R();
                this.A00.A00.AAC();
                return;
            }
            this.A00.A02.A0G(EnumC0677Ja.A0G);
            C7M.A02(this.A00.A02.A04, this.A00.A01, C7M.A04, A00(0, 11, 41), this.A00.A02.A00);
            this.A00.A02.A0S();
            this.A00.A00.AA5();
        }
    }
}
