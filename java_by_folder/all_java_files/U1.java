package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class U1 implements InterfaceC0858Qg {
    public static byte[] A00;
    public static String[] A01 = {"XEdsDf1ZbmPdObC9OTEW2z8", "P58GYLlTlw8ULSmid4", "Mge4MDnEmweXwYPX4YofvB", "Ml9Qgu3DLJEhAVMYvCD1k2vZQtwOfhBB", "E1ltw8QxIeAvk6pflmFLXm8YnaEq6i", "JKuYCHjaj2TXENBLxEiyXLq9QhlooG47", "FRLGU9mx00WiiljPewQioxO6UtPhxOrA", "0cr7cMD0TGsotYn7hqiGPP2awzQMRhBn"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            int i5 = (bArrCopyOfRange[i4] - i3) - 117;
            String[] strArr = A01;
            if (strArr[3].charAt(0) == strArr[6].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "sKECfnlovjgTE3hUnC6hiyxfwSx6iZYU";
            strArr2[6] = "FWGh7KUlNSgjRKrBTTVWdRGVuB2lw617";
            bArrCopyOfRange[i4] = (byte) i5;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-12, Ascii.DC2, Ascii.US, -40, 37, -47, Ascii.NAK, Ascii.SUB, 36, 33, Ascii.DC2, 37, Ascii.DC4, Ascii.EM, -47, Ascii.DC4, 32, 38, Ascii.US, 37, Ascii.SYN, 35, 36, -33, 1, 38, 48, 45, Ascii.RS, 49, 32, 37, 34, 33, -35, 32, 44, 50, 43, 49, 34, 47, 48, -21, -35, Ascii.SI, 34, 48, 45, 44, 43, 48, 34, -9, -35};
    }

    static {
        A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAA(InterfaceC0856Qe interfaceC0856Qe) {
        if (BuildConfigApi.isDebug() && interfaceC0856Qe != null) {
            String str = A00(24, 31, 72) + interfaceC0856Qe.A5m();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAX(Exception exc) {
        if (BuildConfigApi.isDebug()) {
            Log.e(C0681Je.A00(), A00(0, 24, 60), exc);
        }
    }
}
