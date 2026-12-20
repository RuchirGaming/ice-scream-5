package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.common.base.Ascii;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TZ implements InterfaceC0858Qg {
    public static byte[] A03;
    public final /* synthetic */ long A00;
    public final /* synthetic */ KU A01;
    public final /* synthetic */ KX A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{100, 105, 99, 51, 49, 52, 53, 50, Ascii.DC2, 68, 70, Ascii.NAK, 70, 19, 65, 17, 1, Ascii.CAN, 4, 5, Ascii.SO, 51, 40, 46, 59, 63, 34, 36, 37, 113, 107, 108, 90, 77, 73, 90, 77, Ascii.US, 90, 77, 77, 80, 77, Ascii.US, 80, 92, 92, 74, 77, 77, 90, 91, 75, 125, 106, 110, 125, 106, 56, 106, 125, 104, 116, 113, 125, 124, 56, 107, 109, 123, 123, 125, 107, 107, 126, 109, 116, 116, 97, 75, 74, 103, 75, 73, 84, 72, 65, 80, 65, 95, 94, 117, 66, 66, 95, 66};
    }

    public TZ(KX kx, KU ku, long j) {
        this.A02 = kx;
        this.A01 = ku;
        this.A00 = j;
    }

    private final void A02(C0870Qs c0870Qs) {
        KT.A06(this.A01);
        try {
            InterfaceC0856Qe interfaceC0856QeA00 = c0870Qs.A00();
            if (interfaceC0856QeA00 != null) {
                String errorMsg = interfaceC0856QeA00.A5m();
                C0703Ka c0703KaA06 = this.A02.A04.A06(this.A02.A03, errorMsg, this.A00);
                if (c0703KaA06.A01() == KZ.A03) {
                    TV tv = (TV) c0703KaA06;
                    String finalErrMessage = tv.A04();
                    AdErrorType adErrorTypeAdErrorTypeFromCode = AdErrorType.adErrorTypeFromCode(tv.A03(), AdErrorType.ERROR_MESSAGE);
                    if (finalErrMessage != null) {
                        errorMsg = finalErrMessage;
                    }
                    this.A02.A03.A0D().A2j(C0749Ly.A01(this.A02.A00), adErrorTypeAdErrorTypeFromCode.getErrorCode(), errorMsg, adErrorTypeAdErrorTypeFromCode.isPublicError());
                    this.A02.A0D(K3.A01(adErrorTypeAdErrorTypeFromCode, errorMsg));
                    return;
                }
            }
            AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
            String message = c0870Qs.getMessage();
            this.A02.A03.A0D().A2j(C0749Ly.A01(this.A02.A00), adErrorType.getErrorCode(), message, adErrorType.isPublicError());
            this.A02.A0D(K3.A01(adErrorType, message));
        } catch (JSONException e) {
            AdErrorType adErrorType2 = AdErrorType.NETWORK_ERROR;
            String message2 = c0870Qs.getMessage();
            C0R c0rA0D = this.A02.A03.A0D();
            long jA01 = C0749Ly.A01(this.A02.A00);
            int errorCode = adErrorType2.getErrorCode();
            StringBuilder sb = new StringBuilder();
            String errorMessage = A00(16, 15, 65);
            sb.append(errorMessage);
            String errorMessage2 = e.getMessage();
            sb.append(errorMessage2);
            c0rA0D.A2j(jA01, errorCode, sb.toString(), adErrorType2.isPublicError());
            this.A02.A0D(K3.A01(adErrorType2, message2));
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAA(InterfaceC0856Qe interfaceC0856Qe) {
        KI.A05(A00(79, 10, 46), A00(52, 27, 18), A00(8, 8, 45));
        if (interfaceC0856Qe != null) {
            String strA5m = interfaceC0856Qe.A5m();
            KT.A06(this.A01);
            this.A02.A0M(strA5m, this.A00, this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0858Qg
    public final void AAX(Exception exc) {
        KI.A05(A00(89, 7, 58), A00(31, 21, 53), A00(0, 8, 90));
        if (C0870Qs.class.equals(exc.getClass())) {
            A02((C0870Qs) exc);
            return;
        }
        AdErrorType adErrorType = AdErrorType.NETWORK_ERROR;
        String message = exc.getMessage();
        this.A02.A03.A0D().A2j(C0749Ly.A01(this.A02.A00), adErrorType.getErrorCode(), message, adErrorType.isPublicError());
        this.A02.A0D(K3.A01(adErrorType, message));
    }
}
