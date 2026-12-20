package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.google.android.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class AbstractC0474Ao {
    public static String[] A00 = {"jU13W9NSebta1ZmimveRwiImSwvynw8G", "bR9yhpeYgYLfxjGn405sIF1CLUaNKRNv", "y6GS60dgSiOKDJGhj3wt9T6pcdF3KRzS", "kAdv6lw0fV2hZ8Ef8nLl5eDcrpXJ", "gDoO0sRHxUPo6SrSL989dqr7yWBZykVP", "xoqdGlgoaRmw7wZuwViSR5WxyeJjGGpo", "tn8QhSSQsmhaZqBgPW05rXLjjsf9pF2E", "LT5aPkpwV7"};
    public static final AbstractC0474Ao A01 = new C1016Wl();

    public abstract int A00();

    public abstract int A01();

    public abstract int A04(Object obj);

    public abstract C0472Am A0A(int i, C0472Am c0472Am, boolean z);

    public abstract C0473An A0D(int i, C0473An c0473An, boolean z, long j);

    public int A02(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == A06(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            if (i == A06(z)) {
                return A05(z);
            }
            return i + 1;
        }
        throw new IllegalStateException();
    }

    public final int A03(int nextWindowIndex, C0472Am c0472Am, C0473An c0473An, int i, boolean z) {
        int i2 = A09(nextWindowIndex, c0472Am).A00;
        if (A0B(i2, c0473An).A01 == nextWindowIndex) {
            int iA02 = A02(i2, i, z);
            if (iA02 == -1) {
                return -1;
            }
            return A0B(iA02, c0473An).A00;
        }
        return nextWindowIndex + 1;
    }

    public int A05(boolean z) {
        return A0E() ? -1 : 0;
    }

    public int A06(boolean z) {
        if (A0E()) {
            return -1;
        }
        return A01() - 1;
    }

    public final Pair<Integer, Long> A07(C0473An c0473An, C0472Am c0472Am, int i, long j) {
        return A08(c0473An, c0472Am, i, j, 0L);
    }

    public final Pair<Integer, Long> A08(C0473An c0473An, C0472Am c0472Am, int i, long j, long j2) {
        I6.A00(i, 0, A01());
        A0D(i, c0473An, false, j2);
        if (j == C.TIME_UNSET) {
            j = c0473An.A01();
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = c0473An.A00;
        long jA03 = c0473An.A03() + j;
        long jA07 = A09(i2, c0472Am).A07();
        while (jA07 != C.TIME_UNSET) {
            if (A00[7].length() == 24) {
                throw new RuntimeException();
            }
            A00[7] = "t4u2YUU8OEdoMFYJ2jQWzxX4wha";
            if (jA03 < jA07 || i2 >= c0473An.A01) {
                break;
            }
            jA03 -= jA07;
            i2++;
            jA07 = A09(i2, c0472Am).A07();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(jA03));
    }

    public final C0472Am A09(int i, C0472Am c0472Am) {
        return A0A(i, c0472Am, false);
    }

    public final C0473An A0B(int i, C0473An c0473An) {
        return A0C(i, c0473An, false);
    }

    public final C0473An A0C(int i, C0473An c0473An, boolean z) {
        return A0D(i, c0473An, z, 0L);
    }

    public final boolean A0E() {
        return A01() == 0;
    }

    public final boolean A0F(int i, C0472Am c0472Am, C0473An c0473An, int i2, boolean z) {
        return A03(i, c0472Am, c0473An, i2, z) == -1;
    }
}
