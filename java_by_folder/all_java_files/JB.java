package com.facebook.ads.redexgen.X;

import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Messenger;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class JB {
    public static byte[] A06;
    public Messenger A00;
    public boolean A01 = false;
    public final ServiceConnection A02 = new JA(this);
    public final XT A03;
    public final String A04;
    public final String A05;

    static {
        A06();
    }

    public static String A05(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A06 = new byte[]{-35, -50, -33, -50, -38, -20, -50, -37, -20, -30, -30, -42, -47, -18, -33, -16, -33, -21, -3, -18, -16, -19, -14, -19, -31, -19, -22, -3, -12, -29, -16, -15, -25, -19, -20, 6, -9, 8, -9, 3, Ascii.NAK, 8, -5, 7, Ascii.VT, -5, 9, 10, Ascii.NAK, -1, -6, -67, -50, -48, -40, -50, -44, -46, -100, -48, -36, -38, -35, -36, -37, -46, -37, -31, -115, -37, -36, -31, -115, -45, -36, -30, -37, -47, -115, -36, -33, -115, -38, -42, -32, -32, -42, -37, -44, -115, -35, -46, -33, -38, -42, -32, -32, -42, -36, -37, -32, -12, Ascii.SYN, 19, 7, 9, Ascii.ETB, Ascii.ETB, Ascii.CR, Ascii.DC2, Ascii.VT, -60, Ascii.SYN, 9, Ascii.NAK, Ascii.EM, 9, Ascii.ETB, Ascii.CAN, -33, -21, -23, -86, -30, -35, -33, -31, -34, -21, -21, -25, -86, -35, -15, -32, -27, -31, -22, -33, -31, -22, -31, -16, -13, -21, -18, -25, -86, -67, -15, -32, -27, -31, -22, -33, -31, -54, -31, -16, -13, -21, -18, -25, -49, -31, -18, -14, -27, -33, -31, 66, 78, 76, Ascii.CR, 69, SignedBytes.MAX_POWER_OF_TWO, 66, 68, 65, 78, 78, 74, Ascii.CR, 74, SignedBytes.MAX_POWER_OF_TWO, 83, SignedBytes.MAX_POWER_OF_TWO, 77, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, Ascii.FS, Ascii.SI, Ascii.VT, 34, Ascii.CR, Ascii.CAN, Ascii.NAK, Ascii.DLE, Ascii.CR, 32, Ascii.NAK, Ascii.ESC, Ascii.SUB};
    }

    public JB(XT xt, String str, String str2) {
        this.A03 = xt;
        this.A05 = str;
        this.A04 = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bundle A00() {
        Bundle bundle = new Bundle();
        bundle.putInt(A05(13, 22, 60), 1);
        bundle.putString(A05(0, 13, 43), this.A04);
        bundle.putString(A05(35, 16, 84), this.A05);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(int i, C04228n c04228n) {
        this.A03.A06().A8q(A05(PsExtractor.PRIVATE_STREAM_1, 14, 74), i, c04228n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(int i, C04228n c04228n) {
        c04228n.A03(1);
        this.A03.A06().A8r(A05(PsExtractor.PRIVATE_STREAM_1, 14, 74), i, c04228n);
    }

    public final void A0C() {
        A08(C04218m.A1h, new C04228n(A05(101, 18, 66), this.A05));
        Intent intent = new Intent();
        intent.setClassName(A05(170, 19, 125), A05(119, 51, 26));
        try {
            if (!this.A03.bindService(intent, this.A02, 1)) {
                A08(C04218m.A1d, new C04228n(A05(51, 50, 11)));
                this.A03.unbindService(this.A02);
            }
        } catch (Exception e) {
            A07(C04218m.A1c, new C04228n(e));
        }
    }
}
