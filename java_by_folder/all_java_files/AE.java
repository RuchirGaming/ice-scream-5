package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class AE implements Runnable {
    public static byte[] A02;
    public final /* synthetic */ DT A00;
    public final /* synthetic */ C0466Af A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-20, Ascii.US, Ascii.SYN, -9, 19, 8, 32, Ascii.FF, Ascii.EM, -16, Ascii.DC4, Ascii.ETB, 19, -16, Ascii.NAK, Ascii.ESC, Ascii.FF, Ascii.EM, Ascii.NAK, 8, 19, -30, -5, -14, 5, -3, -14, -16, 1, -14, -15, -83, -14, -1, -1, -4, -1, -83, -15, -14, -7, -10, 3, -14, -1, -10, -5, -12, -83, -6, -14, 0, 0, -18, -12, -14, -83, -4, -5, -83, -14, 5, 1, -14, -1, -5, -18, -7, -83, 1, -11, -1, -14, -18, -15, -69};
    }

    public AE(DT dt, C0466Af c0466Af) {
        this.A00 = dt;
        this.A01 = c0466Af;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.A0X(this.A01);
            } catch (A9 e) {
                Log.e(A00(0, 21, 48), A00(21, 55, 22), e);
                throw new RuntimeException(e);
            }
        } catch (Throwable e2) {
            C0715Kn.A00(e2, this);
        }
    }
}
