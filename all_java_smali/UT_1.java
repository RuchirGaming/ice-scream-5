package com.facebook.ads.redexgen.X;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UT implements InterfaceC0636Hj {
    public static String[] A03 = {"zA1HDLVhPd9PsL9PenCbpcrAKXxlN0d6", "FLS1DqH1RbizqOpj", "1z8O9NEtb5xyjYGA", "8w8GUSv0BTEQmaLhHrYTkFjQIFXWxu0p", "o1jGjvwpoOOHSDmJh0w1BZ4ZQReO8O7V", "", "IXAYHKYtOagUrLCRc2OBPi2ErH2JE5Q2", "ufrZt7t49gDVq6vRzV1VlqPqnp3Kfu3W"};
    public HandlerC0630Hd<? extends InterfaceC0631He> A00;
    public IOException A01;
    public final ExecutorService A02;

    public UT(String str) {
        this.A02 = C0664Il.A0T(str);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hc != com.facebook.ads.internal.exoplayer2.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.He> */
    public final <T extends InterfaceC0631He> long A04(T loadable, InterfaceC0629Hc<T> interfaceC0629Hc, int i) {
        Looper looperMyLooper = Looper.myLooper();
        I6.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC0630Hd(this, looperMyLooper, loadable, interfaceC0629Hc, i, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i) throws IOException {
        IOException iOException = this.A01;
        if (iOException == null) {
            HandlerC0630Hd<? extends InterfaceC0631He> handlerC0630Hd = this.A00;
            if (handlerC0630Hd != null) {
                if (A03[0].charAt(1) != 'f') {
                    String[] strArr = A03;
                    strArr[2] = "ShO16ogjgPVIHMzl";
                    strArr[1] = "8gZONBnlwtDMou1V";
                    if (i == Integer.MIN_VALUE) {
                        i = handlerC0630Hd.A03;
                    }
                    handlerC0630Hd.A05(i);
                    return;
                }
                throw new RuntimeException();
            }
            return;
        }
        throw iOException;
    }

    public final void A07(@Nullable InterfaceC0632Hf interfaceC0632Hf) {
        HandlerC0630Hd<? extends InterfaceC0631He> handlerC0630Hd = this.A00;
        if (handlerC0630Hd != null) {
            handlerC0630Hd.A07(true);
        }
        if (interfaceC0632Hf != null) {
            this.A02.execute(new RunnableC0633Hg(interfaceC0632Hf));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
