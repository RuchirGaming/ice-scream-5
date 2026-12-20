package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class FY {
    public static String[] A04 = {"HGHzNcawqnVFgJx8ceQNwcxcn1SDkpDb", "AD2ta0a", "biSUTEi4nYJndXTTLsT", "38FOXeSW4cnwnxdXp60to", "WtyRCcfaPM", "iLolo35", "fvJAwdggv90DLF", "FbA7S8K"};
    public final int A00;

    @Nullable
    public final FL A01;
    public final long A02;
    public final CopyOnWriteArrayList<FX> A03;

    public FY() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public FY(CopyOnWriteArrayList<FX> copyOnWriteArrayList, int i, @Nullable FL fl, long j) {
        this.A03 = copyOnWriteArrayList;
        this.A00 = i;
        this.A01 = fl;
        this.A02 = j;
    }

    private long A00(long j) {
        long jA01 = A3.A01(j);
        if (jA01 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j2 = this.A02;
        if (A04[2].length() != 19) {
            throw new RuntimeException();
        }
        A04[7] = "vQJR5ZN";
        return j2 + jA01;
    }

    private void A01(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    @CheckResult
    public final FY A02(int i, @Nullable FL fl, long j) {
        return new FY(this.A03, i, fl, j);
    }

    public final void A03() {
        I6.A04(this.A01 != null);
        for (FX listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new FO(this, listenerAndHandler.A01));
        }
    }

    public final void A04() {
        I6.A04(this.A01 != null);
        for (FX listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new FP(this, listenerAndHandler.A01));
        }
    }

    public final void A05() {
        I6.A04(this.A01 != null);
        Iterator<FX> it = this.A03.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            if (A04[7].length() != 7) {
                throw new RuntimeException();
            }
            A04[2] = "JAadAeVCHcunsRCfoQL";
            if (zHasNext) {
                FX listenerAndHandler = it.next();
                A01(listenerAndHandler.A00, new FU(this, listenerAndHandler.A01));
            } else {
                return;
            }
        }
    }

    public final void A06(int i, @Nullable Format format, int i2, @Nullable Object obj, long j) {
        A0C(new C0577Fa(1, i, format, i2, obj, A00(j), C.TIME_UNSET));
    }

    public final void A07(Handler handler, InterfaceC0578Fb interfaceC0578Fb) {
        I6.A03((handler == null || interfaceC0578Fb == null) ? false : true);
        this.A03.add(new FX(handler, interfaceC0578Fb));
    }

    public final void A08(FZ fz, C0577Fa c0577Fa) {
        for (FX fx : this.A03) {
            A01(fx.A00, new FS(this, fx.A01, fz, c0577Fa));
        }
    }

    public final void A09(FZ fz, C0577Fa c0577Fa) {
        for (FX fx : this.A03) {
            A01(fx.A00, new FR(this, fx.A01, fz, c0577Fa));
        }
    }

    public final void A0A(FZ fz, C0577Fa c0577Fa) {
        for (FX fx : this.A03) {
            A01(fx.A00, new FQ(this, fx.A01, fz, c0577Fa));
        }
    }

    public final void A0B(FZ fz, C0577Fa c0577Fa, IOException iOException, boolean z) {
        for (FX listenerAndHandler : this.A03) {
            A01(listenerAndHandler.A00, new FT(this, listenerAndHandler.A01, fz, c0577Fa, iOException, z));
        }
    }

    public final void A0C(C0577Fa c0577Fa) {
        for (FX fx : this.A03) {
            A01(fx.A00, new FW(this, fx.A01, c0577Fa));
        }
    }

    public final void A0D(InterfaceC0578Fb interfaceC0578Fb) {
        for (FX fx : this.A03) {
            if (fx.A01 == interfaceC0578Fb) {
                this.A03.remove(fx);
            }
        }
    }

    public final void A0E(HV hv, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3) {
        A0A(new FZ(hv, j3, 0L, 0L), new C0577Fa(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0F(HV hv, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        A08(new FZ(hv, j3, j4, j5), new C0577Fa(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0G(HV hv, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        A09(new FZ(hv, j3, j4, j5), new C0577Fa(i, i2, format, i3, obj, A00(j), A00(j2)));
    }

    public final void A0H(HV hv, int i, int i2, @Nullable Format format, int i3, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, IOException iOException, boolean z) {
        A0B(new FZ(hv, j3, j4, j5), new C0577Fa(i, i2, format, i3, obj, A00(j), A00(j2)), iOException, z);
    }
}
