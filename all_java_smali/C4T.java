package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4T, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C4T {
    public static String[] A02 = {"hO0SXlIn7n5HXEBLx", "jESNVpuYnHPlnh4DZ", "CDLwN7DwmtArlNd144q1QIOvLDqs4yZF", "JntNhgZ58kYFXbwiJ6hzeVdvPNGn00kF", "yTsWpbzmHeCmcQEDkb0QkT5J3TV6CkfD", "Lh9pded4Clz2", "gnDNjs3GBImfOnnM5uEQWokXBd1c", "C4tnEN178k9sL9bIxtVolUttiI5dEdE5"};
    public SparseArray<C4S> A00 = new SparseArray<>();
    public int A01 = 0;

    private final long A00(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        long j3 = j / 4;
        String[] strArr = A02;
        if (strArr[3].charAt(9) != strArr[7].charAt(9)) {
            throw new RuntimeException();
        }
        A02[4] = "GTVZcsVJP0WVKaHbsMtSVk9gu6Gyk4Ss";
        return (j3 * 3) + (j2 / 4);
    }

    private C4S A01(int i) {
        C4S c4s = this.A00.get(i);
        if (c4s == null) {
            C4S c4s2 = new C4S();
            this.A00.put(i, c4s2);
            return c4s2;
        }
        return c4s;
    }

    private final void A02() {
        for (int i = 0; i < this.A00.size(); i++) {
            this.A00.valueAt(i).A03.clear();
        }
    }

    public final AbstractC03194e A03(int i) {
        C4S c4s = this.A00.get(i);
        if (c4s != null && !c4s.A03.isEmpty()) {
            ArrayList<AbstractC03194e> arrayList = c4s.A03;
            if (A02[4].charAt(1) != 'T') {
                throw new RuntimeException();
            }
            A02[6] = "6zOEmNGiTAHU1v9SGa3";
            return arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public final void A04() {
        this.A01--;
    }

    public final void A05(int i, long j) {
        C4S c4sA01 = A01(i);
        c4sA01.A01 = A00(c4sA01.A01, j);
    }

    public final void A06(int i, long j) {
        C4S c4sA01 = A01(i);
        c4sA01.A02 = A00(c4sA01.A02, j);
    }

    public final void A07(C4A c4a) {
        this.A01++;
    }

    public final void A08(C4A c4a, C4A c4a2, boolean z) {
        if (c4a != null) {
            A04();
        }
        if (!z && this.A01 == 0) {
            A02();
        }
        if (c4a2 != null) {
            A07(c4a2);
        }
    }

    public final void A09(AbstractC03194e abstractC03194e) {
        int iA0H = abstractC03194e.A0H();
        ArrayList<AbstractC03194e> arrayList = A01(iA0H).A03;
        if (this.A00.get(iA0H).A00 <= arrayList.size()) {
            return;
        }
        abstractC03194e.A0Q();
        String[] strArr = A02;
        if (strArr[3].charAt(9) != strArr[7].charAt(9)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[1] = "TnDeXYrDbfmyODeGX";
        strArr2[5] = "ziritv0xfrad";
        arrayList.add(abstractC03194e);
    }

    public final boolean A0A(int i, long j, long j2) {
        long j3 = A01(i).A01;
        return j3 == 0 || j + j3 < j2;
    }

    public final boolean A0B(int i, long j, long j2) {
        long j3 = A01(i).A02;
        return j3 == 0 || j + j3 < j2;
    }
}
