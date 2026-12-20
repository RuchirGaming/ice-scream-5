package com.facebook.ads.redexgen.X;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class B2 implements UL, Comparator<C0647Hu> {
    public static String[] A03 = {"qrCZDebBZXOMsu5PI8FdamZv", "usPTrKdLrE7MLvxS6mJMRwkls4hZpcPz", "BDrpv9J1bckqz2zbQbGMwvdv", "cHdTuf55w1r5Lcr9n47avjSAGBdp9rLc", "v1mI", "NFtkBlX9Mz", "lz", "jBDMosIM65rjrOuIbY8WA7ZUxyDm84U3"};
    public long A00;
    public final long A01;
    public final TreeSet<C0647Hu> A02 = new TreeSet<>(this);

    public B2(long j) {
        this.A01 = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C0647Hu c0647Hu, C0647Hu c0647Hu2) {
        if (c0647Hu.A00 - c0647Hu2.A00 == 0) {
            return c0647Hu.compareTo(c0647Hu2);
        }
        return c0647Hu.A00 < c0647Hu2.A00 ? -1 : 1;
    }

    private void A01(InterfaceC0643Hq interfaceC0643Hq, long j) {
        while (this.A00 + j > this.A01) {
            boolean zIsEmpty = this.A02.isEmpty();
            if (A03[4].length() == 25) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[0] = "3qXh8T5e4LOlD1IWJEc6SNWF";
            strArr[2] = "YJzC3pPkQPrTmiUzc4g95RWz";
            if (!zIsEmpty) {
                try {
                    interfaceC0643Hq.ADd(this.A02.first());
                } catch (C0641Ho unused) {
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0642Hp
    public final void AC7(InterfaceC0643Hq interfaceC0643Hq, C0647Hu c0647Hu) {
        this.A02.add(c0647Hu);
        this.A00 += c0647Hu.A01;
        A01(interfaceC0643Hq, 0L);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0642Hp
    public final void AC8(InterfaceC0643Hq interfaceC0643Hq, C0647Hu c0647Hu) {
        this.A02.remove(c0647Hu);
        this.A00 -= c0647Hu.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0642Hp
    public final void AC9(InterfaceC0643Hq interfaceC0643Hq, C0647Hu c0647Hu, C0647Hu c0647Hu2) {
        AC8(interfaceC0643Hq, c0647Hu);
        AC7(interfaceC0643Hq, c0647Hu2);
    }

    @Override // com.facebook.ads.redexgen.X.UL
    public final void ACA(InterfaceC0643Hq interfaceC0643Hq, String str, long j, long j2) {
        A01(interfaceC0643Hq, j2);
    }
}
