package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6L, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C6L {
    public final AnonymousClass61 A00;
    public final Map<Integer, C03736h> A01;
    public final AtomicBoolean A02 = new AtomicBoolean();

    public C6L(AnonymousClass61 anonymousClass61, Map<Integer, C03736h> map) {
        this.A00 = anonymousClass61;
        this.A01 = map;
        this.A02.compareAndSet(false, true);
    }

    private int A00(int i) {
        if (this.A00.A0e(i) != null) {
            return this.A00.A0e(i).intValue();
        }
        return this.A00.A0R();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.66 != com.facebook.ads.internal.botdetection.interval.buffer.CircularBuffer<com.facebook.ads.internal.botdetection.signals.model.signal_value.SignalValueTypeDef> */
    private synchronized void A01(AbstractC03916z abstractC03916z, C03736h c03736h) {
        int iA00 = c03736h.A00();
        Map<Integer, AnonymousClass66<AbstractC03916z>> mapA03 = C03786m.A01().A03();
        if (mapA03.containsKey(Integer.valueOf(iA00))) {
            AnonymousClass66<AbstractC03916z> anonymousClass66 = mapA03.get(Integer.valueOf(iA00));
            AbstractC03916z abstractC03916zA02 = anonymousClass66 != null ? anonymousClass66.A02() : null;
            if (anonymousClass66 == null) {
                anonymousClass66 = new AnonymousClass66<>(A00(iA00));
            }
            if (!abstractC03916z.A0B(abstractC03916zA02, c03736h.A03())) {
                anonymousClass66.A04(abstractC03916z);
                C03786m.A01().A04(iA00, anonymousClass66, abstractC03916z.A05());
            }
        } else {
            AnonymousClass66<AbstractC03916z> anonymousClass67 = new AnonymousClass66<>(A00(iA00));
            anonymousClass67.A04(abstractC03916z);
            C03786m.A01().A04(iA00, anonymousClass67, abstractC03916z.A05());
        }
    }

    @SuppressLint({"CatchGeneralException"})
    public final void A02(AbstractC03916z abstractC03916z, C6K c6k) {
        if (!this.A02.get()) {
            return;
        }
        try {
            switch (c6k) {
                case A0E:
                    C03736h c03736h = this.A01.get(10800);
                    if (abstractC03916z == null || c03736h == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h);
                    }
                    break;
                case A03:
                    C03736h c03736h2 = this.A01.get(10810);
                    if (abstractC03916z == null || c03736h2 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h2);
                    }
                    break;
                case A09:
                    C03736h c03736h3 = this.A01.get(10812);
                    if (abstractC03916z == null || c03736h3 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h3);
                    }
                    break;
                case A06:
                    C03736h c03736h4 = this.A01.get(10813);
                    if (abstractC03916z == null || c03736h4 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h4);
                    }
                    break;
                case A0A:
                    C03736h c03736h5 = this.A01.get(10814);
                    if (abstractC03916z == null || c03736h5 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h5);
                    }
                    break;
                case A0B:
                    C03736h c03736h6 = this.A01.get(10815);
                    if (abstractC03916z == null || c03736h6 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h6);
                    }
                    break;
                case A0D:
                    C03736h c03736h7 = this.A01.get(10816);
                    if (abstractC03916z == null || c03736h7 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h7);
                    }
                    break;
                case A08:
                    C03736h c03736h8 = this.A01.get(10817);
                    if (abstractC03916z == null || c03736h8 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h8);
                    }
                    break;
                case A05:
                    C03736h c03736h9 = this.A01.get(10818);
                    if (abstractC03916z == null || c03736h9 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h9);
                    }
                    break;
                case A04:
                    C03736h c03736h10 = this.A01.get(10819);
                    if (abstractC03916z == null || c03736h10 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h10);
                    }
                    break;
                case A0C:
                    C03736h c03736h11 = this.A01.get(10820);
                    if (abstractC03916z == null || c03736h11 == null) {
                        return;
                    } else {
                        A01(abstractC03916z, c03736h11);
                    }
                    break;
            }
        } catch (Throwable th) {
            C6D.A03(th);
        }
    }
}
