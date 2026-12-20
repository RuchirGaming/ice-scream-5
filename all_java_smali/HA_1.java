package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class HA extends AsyncTask<AbstractC0869Qr, Void, InterfaceC0856Qe> implements InterfaceC0866Qo {
    public static byte[] A04;
    public static String[] A05 = {"ISBjHjbUPhJT7DGB2JvjH8pRJ4THrNWM", "OPg7gsPnZP3QsQWue6lzrISH1J86h", "XeTxlXzdRCOD7SBCy0O7kO4k", "wF1PTlVBDnka4lPn0WIHxf3evs", "myOhX4xCY5Mi9IbsU0pUOVW5bZkAtWyQ", "1AepsAli0TWWKf1w83zMf6wttDUWZa9Z", "XTBsgsEzxuO7TTQvYMtR1VxTZpUl2a6R", "C8VCTESPpZtI8Zr0pzMJK5rADprlDNCz"};
    public InterfaceC0858Qg A00;
    public C0618Gr A01;
    public Exception A02;
    public Executor A03;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 101);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{-18, Ascii.EM, -14, Ascii.RS, Ascii.RS, Ascii.SUB, -4, Ascii.SI, Ascii.ESC, Ascii.US, Ascii.SI, Ascii.GS, Ascii.RS, -2, Ascii.VT, Ascii.GS, Ascii.NAK, -54, Ascii.RS, Ascii.VT, Ascii.NAK, Ascii.SI, Ascii.GS, -54, Ascii.SI, 34, Ascii.VT, Ascii.CR, Ascii.RS, Ascii.SYN, 35, -54, Ascii.EM, Ascii.CAN, Ascii.SI, -54, Ascii.VT, Ascii.FS, 17, Ascii.US, Ascii.ETB, Ascii.SI, Ascii.CAN, Ascii.RS, -54, Ascii.EM, Ascii.DLE, -54, Ascii.RS, 35, Ascii.SUB, Ascii.SI, -54, -14, Ascii.RS, Ascii.RS, Ascii.SUB, -4, Ascii.SI, Ascii.ESC, Ascii.US, Ascii.SI, Ascii.GS, Ascii.RS, Ascii.SI, Ascii.ESC, Ascii.ESC, Ascii.ETB, -25, 57, 44, 56, 60, 44, 58, 59, -25, 45, 40, 48, 51, 44, 43, 1, -25, -20, 58, 36, 80, 80, 76, -4, 78, 65, 79, 76, 75, 74, 79, 65, -4, 69, 79, -4, 74, 81, 72, 72, -67, -48, -34, -37, -38, -39, -34, -48, -91, -117, -112, -49, -117, -109, -112, -34, -108, -91, 117, -112, -34};
    }

    static {
        A02();
    }

    public HA(C0618Gr c0618Gr, InterfaceC0858Qg interfaceC0858Qg, Executor executor) {
        this.A01 = c0618Gr;
        this.A00 = interfaceC0858Qg;
        this.A03 = executor;
    }

    private final InterfaceC0856Qe A00(AbstractC0869Qr... abstractC0869QrArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            if (abstractC0869QrArr != null) {
                try {
                    if (abstractC0869QrArr.length > 0) {
                        InterfaceC0856Qe interfaceC0856QeA0J = this.A01.A0J(abstractC0869QrArr[0]);
                        if (interfaceC0856QeA0J != null) {
                            String.format(Locale.US, A01(108, 21, 6), Integer.valueOf(interfaceC0856QeA0J.A7U()), interfaceC0856QeA0J.getUrl(), interfaceC0856QeA0J.A5m());
                        }
                        if (interfaceC0856QeA0J != null) {
                            return interfaceC0856QeA0J;
                        }
                        throw new IllegalStateException(A01(87, 21, 119));
                    }
                } catch (Exception e) {
                    this.A02 = e;
                    String.format(Locale.US, A01(64, 23, 98), e.getMessage());
                    cancel(true);
                    return null;
                }
            }
            throw new IllegalArgumentException(A01(0, 64, 69));
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
            String[] strArr = A05;
            if (strArr[6].charAt(29) != strArr[5].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[6] = "7Z9SEUfEEdRKQwGPWQmPRdvkxtWIqa6k";
            strArr2[5] = "25jJFjyuRcytvXC4wurkJewgVtIZaaql";
            return null;
        }
    }

    private final void A03(InterfaceC0856Qe interfaceC0856Qe) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.AAA(interfaceC0856Qe);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0866Qo
    public final void A5E(AbstractC0869Qr abstractC0869Qr) {
        super.executeOnExecutor(this.A03, abstractC0869Qr);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ InterfaceC0856Qe doInBackground(AbstractC0869Qr[] abstractC0869QrArr) throws Throwable {
        if (C0715Kn.A02(this)) {
            return null;
        }
        try {
            return A00(abstractC0869QrArr);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.AAX(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(InterfaceC0856Qe interfaceC0856Qe) throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            A03(interfaceC0856Qe);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
