package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0660Ih {
    public static String[] A03 = {"65cMlekakVUIMLtYd2qVn8RcZ0adnk1M", "UjyIGuEYWfjJHNBaVK1tpUnDezxozlQO", "8TtcshNmMrpBHoTy3Jx7PSsI4WaoiE", "opOgbEamfowehMTo5e", "TsJIn0", "EhVZCkSBDk6mMyTg5zdzmerfhGbFv5ld", "Eri8EAzeqOX6dLYscfL5OJU1HmdTNDem", "nefT9Ttk6cyPRqOW12bbBLbtHnReAUgq"};
    public long A00;
    public long A01;
    public volatile long A02 = C.TIME_UNSET;

    public C0660Ih(long j) {
        A02(j);
    }

    public static long A00(long j) {
        return (1000000 * j) / 90000;
    }

    public static long A01(long j) {
        return (90000 * j) / 1000000;
    }

    private final synchronized void A02(long j) {
        long j2 = this.A02;
        if (A03[4].length() != 6) {
            throw new RuntimeException();
        }
        A03[4] = "LzgDaR";
        I6.A04(j2 == C.TIME_UNSET);
        this.A00 = j;
    }

    public final long A03() {
        return this.A00;
    }

    public final long A04() {
        if (this.A02 != C.TIME_UNSET) {
            long j = this.A02;
            String[] strArr = A03;
            if (strArr[1].charAt(3) == strArr[7].charAt(3)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[1] = "a2e4BTQtBTIbtdID7RtsbeiIoOOOiE5j";
            strArr2[7] = "T6brmwdtMhRZgX81oiPgAK3x7yaW2pG8";
            return this.A01 + j;
        }
        long j2 = this.A00;
        String[] strArr3 = A03;
        if (strArr3[6].charAt(9) == strArr3[0].charAt(9)) {
            throw new RuntimeException();
        }
        A03[4] = "vWaoyi";
        return j2 != Long.MAX_VALUE ? j2 : C.TIME_UNSET;
    }

    public final long A05() {
        if (this.A00 == Long.MAX_VALUE) {
            return 0L;
        }
        long j = this.A02;
        if (A03[4].length() != 6) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[1] = "iob8LfiWSdIXeaYrhNgyOnbM2i0L2mJ3";
        strArr[7] = "rhCREaYiIoksCalrOiAV4Z6SpW6PjrFh";
        return j == C.TIME_UNSET ? C.TIME_UNSET : this.A01;
    }

    public final long A06(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.A02 != C.TIME_UNSET) {
            this.A02 = j;
        } else {
            long j2 = this.A00;
            if (j2 != Long.MAX_VALUE) {
                this.A01 = j2 - j;
            }
            synchronized (this) {
                this.A02 = j;
                notifyAll();
            }
        }
        return this.A01 + j;
    }

    public final long A07(long j) {
        if (j == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        if (this.A02 != C.TIME_UNSET) {
            long jA01 = A01(this.A02);
            long closestWrapCount = (4294967296L + jA01) / 8589934592L;
            long j2 = ((closestWrapCount - 1) * 8589934592L) + j;
            long j3 = (8589934592L * closestWrapCount) + j;
            long jAbs = Math.abs(j2 - jA01);
            long ptsWrapBelow = Math.abs(j3 - jA01);
            if (jAbs >= ptsWrapBelow) {
                j2 = j3;
            }
            j = j2;
        }
        return A06(A00(j));
    }

    public final void A08() {
        this.A02 = C.TIME_UNSET;
    }
}
