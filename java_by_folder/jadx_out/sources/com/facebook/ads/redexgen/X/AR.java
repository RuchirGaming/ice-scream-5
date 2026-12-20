package com.facebook.ads.redexgen.X;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AR {
    public static String[] A0C = {"L0u3smBC6U6OaYtXppAd31iOC3v5Qhxz", "mD", "DMmTpdJrujAgbmCwwmXMokmpSOB8XVVu", "Fa0SCWKpXCwAFqaC3HE", "LFAAfAeIJjtENyizMXbJJCIXxkMYQ2BS", "EOXOixXcPNGoqbhwUMphXmxbz6TL9K", "ydRMenJrqCbsHYuDZ17G4nGASKkEf2si", "4zZeHgY0eMzISLpxtPc37pmrQXWGSxn"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public AP A04;
    public AP A05;
    public AP A06;
    public AbstractC0474Ao A07;
    public Object A08;
    public boolean A09;
    public final C0472Am A0A = new C0472Am();
    public final C0473An A0B = new C0473An();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private AQ A02(int i, long j, long j2) {
        FL fl = new FL(i, j2);
        this.A07.A09(fl.A02, this.A0A);
        int iA04 = this.A0A.A04(j);
        long jA09 = iA04 == -1 ? Long.MIN_VALUE : this.A0A.A09(iA04);
        boolean zA0A = A0A(fl, jA09);
        return new AQ(fl, j, jA09, C.TIME_UNSET, jA09 == Long.MIN_VALUE ? this.A0A.A07() : jA09, zA0A, A0B(fl, zA0A));
    }

    private long A00(int i) {
        int oldFrontPeriodIndex;
        Object obj = this.A07.A0A(i, this.A0A, true).A03;
        int i2 = this.A0A.A00;
        Object obj2 = this.A08;
        if (obj2 != null && (oldFrontPeriodIndex = this.A07.A04(obj2)) != -1) {
            int oldFrontWindowIndex = this.A07.A09(oldFrontPeriodIndex, this.A0A).A00;
            if (oldFrontWindowIndex == i2) {
                return this.A03;
            }
        }
        for (AP apA0E = A0E(); apA0E != null; apA0E = apA0E.A01) {
            if (apA0E.A09.equals(obj)) {
                return apA0E.A02.A04.A03;
            }
        }
        for (AP apA0E2 = A0E(); apA0E2 != null; apA0E2 = apA0E2.A01) {
            int iA04 = this.A07.A04(apA0E2.A09);
            if (iA04 != -1) {
                int holderWindowIndex = this.A07.A09(iA04, this.A0A).A00;
                if (holderWindowIndex == i2) {
                    return apA0E2.A02.A04.A03;
                }
            }
        }
        long j = this.A02;
        this.A02 = 1 + j;
        return j;
    }

    private AQ A01(int i, int i2, int i3, long durationUs, long j) {
        long jA06;
        FL fl = new FL(i, i2, i3, j);
        boolean zA0A = A0A(fl, Long.MIN_VALUE);
        boolean zA0B = A0B(fl, zA0A);
        long jA0A = this.A07.A09(fl.A02, this.A0A).A0A(fl.A00, fl.A01);
        if (i3 == this.A0A.A02(i2)) {
            jA06 = this.A0A.A06();
        } else {
            jA06 = 0;
        }
        return new AQ(fl, jA06, Long.MIN_VALUE, durationUs, jA0A, zA0A, zA0B);
    }

    @Nullable
    private AQ A03(AP ap, long j) {
        long jLongValue;
        AQ aq = ap.A02;
        if (aq.A06) {
            int iA03 = this.A07.A03(aq.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            if (iA03 == -1) {
                return null;
            }
            int i = this.A07.A0A(iA03, this.A0A, true).A00;
            Object obj = this.A0A.A03;
            long j2 = aq.A04.A03;
            if (this.A07.A0B(i, this.A0B).A00 == iA03) {
                long windowSequenceNumber = ap.A07();
                Pair<Integer, Long> pairA08 = this.A07.A08(this.A0B, this.A0A, i, C.TIME_UNSET, Math.max(0L, (windowSequenceNumber + aq.A01) - j));
                if (pairA08 == null) {
                    return null;
                }
                Object nextPeriodUid = pairA08.first;
                iA03 = ((Integer) nextPeriodUid).intValue();
                Object nextPeriodUid2 = pairA08.second;
                jLongValue = ((Long) nextPeriodUid2).longValue();
                Object nextPeriodUid3 = ap.A01;
                if (nextPeriodUid3 != null && ap.A01.A09.equals(obj)) {
                    j2 = ap.A01.A02.A04.A03;
                } else {
                    j2 = this.A02;
                    long startPositionUs = j2 + 1;
                    this.A02 = startPositionUs;
                }
            } else {
                jLongValue = 0;
            }
            return A06(A07(iA03, jLongValue, j2), jLongValue, jLongValue);
        }
        FL currentPeriodId = aq.A04;
        this.A07.A09(currentPeriodId.A02, this.A0A);
        if (currentPeriodId.A01()) {
            int adGroupIndex = currentPeriodId.A00;
            int iA01 = this.A0A.A01(adGroupIndex);
            if (iA01 == -1) {
                return null;
            }
            int adCountInCurrentAdGroup = this.A0A.A03(adGroupIndex, currentPeriodId.A01);
            if (adCountInCurrentAdGroup < iA01) {
                if (!this.A0A.A0E(adGroupIndex, adCountInCurrentAdGroup)) {
                    return null;
                }
                return A01(currentPeriodId.A02, adGroupIndex, adCountInCurrentAdGroup, aq.A00, currentPeriodId.A03);
            }
            return A02(currentPeriodId.A02, aq.A00, currentPeriodId.A03);
        }
        long j3 = aq.A02;
        if (A0C[6].charAt(23) != 'A') {
            throw new RuntimeException();
        }
        A0C[1] = "6G";
        if (j3 != Long.MIN_VALUE) {
            int iA05 = this.A0A.A05(aq.A02);
            if (iA05 == -1) {
                return A02(currentPeriodId.A02, aq.A02, currentPeriodId.A03);
            }
            int iA02 = this.A0A.A02(iA05);
            if (!this.A0A.A0E(iA05, iA02)) {
                return null;
            }
            return A01(currentPeriodId.A02, iA05, iA02, aq.A02, currentPeriodId.A03);
        }
        int iA00 = this.A0A.A00();
        if (iA00 == 0) {
            return null;
        }
        int i2 = iA00 - 1;
        if (this.A0A.A09(i2) != Long.MIN_VALUE || this.A0A.A0D(i2)) {
            return null;
        }
        int adGroupCount = this.A0A.A02(i2);
        if (!this.A0A.A0E(i2, adGroupCount)) {
            return null;
        }
        long jA07 = this.A0A.A07();
        int i3 = currentPeriodId.A02;
        long contentDurationUs = currentPeriodId.A03;
        return A01(i3, i2, adGroupCount, jA07, contentDurationUs);
    }

    private AQ A04(AQ aq, FL fl) {
        long jA07;
        long j = aq.A03;
        long endPositionUs = aq.A02;
        boolean zA0A = A0A(fl, endPositionUs);
        boolean zA0B = A0B(fl, zA0A);
        this.A07.A09(fl.A02, this.A0A);
        boolean isLastInPeriod = fl.A01();
        if (isLastInPeriod) {
            jA07 = this.A0A.A0A(fl.A00, fl.A01);
        } else {
            if (A0C[2].charAt(30) != 'V') {
                throw new RuntimeException();
            }
            A0C[2] = "zTzAUiYM1BrQqeObFTyCKDEgqKKR2HVC";
            jA07 = endPositionUs == Long.MIN_VALUE ? this.A0A.A07() : endPositionUs;
        }
        return new AQ(fl, j, endPositionUs, aq.A00, jA07, zA0A, zA0B);
    }

    private AQ A05(AT at) {
        return A06(at.A04, at.A01, at.A02);
    }

    private AQ A06(FL fl, long j, long j2) {
        this.A07.A09(fl.A02, this.A0A);
        if (fl.A01()) {
            if (!this.A0A.A0E(fl.A00, fl.A01)) {
                return null;
            }
            return A01(fl.A02, fl.A00, fl.A01, j, fl.A03);
        }
        return A02(fl.A02, j2, fl.A03);
    }

    private FL A07(int i, long j, long j2) {
        this.A07.A09(i, this.A0A);
        int iA05 = this.A0A.A05(j);
        if (iA05 == -1) {
            return new FL(i, j2);
        }
        return new FL(i, iA05, this.A0A.A02(iA05), j2);
    }

    private boolean A08() {
        AP apA0E = A0E();
        if (apA0E == null) {
            return true;
        }
        while (true) {
            int iA03 = this.A07.A03(apA0E.A02.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            while (apA0E.A01 != null && !apA0E.A02.A06) {
                apA0E = apA0E.A01;
            }
            if (iA03 == -1 || apA0E.A01 == null || apA0E.A01.A02.A04.A02 != iA03) {
                break;
            }
            apA0E = apA0E.A01;
        }
        boolean zA0S = A0S(apA0E);
        apA0E.A02 = A04(apA0E.A02, apA0E.A02.A04);
        if (!zA0S) {
            return true;
        }
        boolean zA0P = A0P();
        if (A0C[7].length() != 31) {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[3] = "GuDKwHudSgXHMcEdzJg";
        strArr[5] = "TrxgVcYEVqGsLQMDNrMk5TDxlvQhmk";
        return !zA0P;
    }

    private boolean A09(AP ap, AQ aq) {
        AQ aq2 = ap.A02;
        return aq2.A03 == aq.A03 && aq2.A02 == aq.A02 && aq2.A04.equals(aq.A04);
    }

    private boolean A0A(FL fl, long j) {
        int iA00 = this.A07.A09(fl.A02, this.A0A).A00();
        if (iA00 == 0) {
            return true;
        }
        int i = iA00 - 1;
        boolean zA01 = fl.A01();
        if (this.A0A.A09(i) != Long.MIN_VALUE) {
            return !zA01 && j == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(i);
        if (postrollAdCount == -1) {
            return false;
        }
        if (zA01 && fl.A00 == i && fl.A01 == postrollAdCount + (-1)) {
            return true;
        }
        return !zA01 && this.A0A.A02(i) == postrollAdCount;
    }

    private boolean A0B(FL fl, boolean z) {
        return !this.A07.A0B(this.A07.A09(fl.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(fl.A02, this.A0A, this.A0B, this.A01, this.A09) && z;
    }

    public final AP A0C() {
        AP ap = this.A05;
        if (ap != null) {
            if (ap == this.A06) {
                this.A06 = ap.A01;
            }
            this.A05.A0D();
            this.A00--;
            if (this.A00 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            this.A05 = this.A05.A01;
        } else {
            AP ap2 = this.A04;
            this.A05 = ap2;
            this.A06 = ap2;
        }
        return this.A05;
    }

    public final AP A0D() {
        AP ap = this.A06;
        I6.A04((ap == null || ap.A01 == null) ? false : true);
        if (A0C[7].length() != 31) {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "7koWfuH1ta1EVLUWQFGgmnLKJoN2uwxl";
        strArr[0] = "1LlHzPavDhI1SmiN1gPMgWkfsuEkohyV";
        this.A06 = this.A06.A01;
        return this.A06;
    }

    public final AP A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final AP A0F() {
        return this.A04;
    }

    public final AP A0G() {
        return this.A05;
    }

    public final AP A0H() {
        return this.A06;
    }

    @Nullable
    public final AQ A0I(long j, AT at) {
        AP ap = this.A04;
        if (ap == null) {
            return A05(at);
        }
        return A03(ap, j);
    }

    public final AQ A0J(AQ aq, int i) {
        return A04(aq, aq.A04.A00(i));
    }

    public final V3 A0K(InterfaceC0468Ah[] interfaceC0468AhArr, HG hg, HJ hj, FN fn, Object obj, AQ aq) {
        long jA07;
        AP ap = this.A04;
        if (ap != null) {
            jA07 = ap.A07() + this.A04.A02.A01;
        } else {
            jA07 = aq.A03;
        }
        AP ap2 = new AP(interfaceC0468AhArr, jA07, hg, hj, fn, obj, aq);
        if (this.A04 != null) {
            I6.A04(A0P());
            this.A04.A01 = ap2;
        }
        this.A08 = null;
        this.A04 = ap2;
        this.A00++;
        return ap2.A08;
    }

    public final FL A0L(int i, long j) {
        return A07(i, j, A00(i));
    }

    public final void A0M(long j) {
        AP ap = this.A04;
        if (ap != null) {
            ap.A0G(j);
        }
    }

    public final void A0N(AbstractC0474Ao abstractC0474Ao) {
        this.A07 = abstractC0474Ao;
    }

    public final void A0O(boolean z) {
        AP apA0E = A0E();
        if (apA0E != null) {
            this.A08 = z ? apA0E.A09 : null;
            this.A03 = apA0E.A02.A04.A03;
            apA0E.A0D();
            A0S(apA0E);
        } else if (!z) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        AP ap = this.A04;
        return ap == null || (!ap.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != C.TIME_UNSET && this.A00 < 100);
    }

    public final boolean A0R(int i) {
        this.A01 = i;
        return A08();
    }

    public final boolean A0S(AP ap) {
        I6.A04(ap != null);
        boolean z = false;
        this.A04 = ap;
        while (ap.A01 != null) {
            ap = ap.A01;
            if (ap == this.A06) {
                this.A06 = this.A05;
                z = true;
            }
            ap.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z;
    }

    public final boolean A0T(V3 v3) {
        AP ap = this.A04;
        return ap != null && ap.A08 == v3;
    }

    public final boolean A0U(FL fl, long j) {
        int iA03 = fl.A02;
        AP ap = null;
        for (AP apA0E = A0E(); apA0E != null; apA0E = apA0E.A01) {
            if (ap == null) {
                apA0E.A02 = A0J(apA0E.A02, iA03);
            } else {
                if (iA03 != -1) {
                    Object obj = apA0E.A09;
                    if (A0C[2].charAt(30) != 'V') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0C;
                    strArr[4] = "cRCq0i1JCmFgPvSHr0NI30IAvGtOkPUO";
                    strArr[0] = "aqPjT6JpLbsnsfh6iIpVbm4IivKwupA2";
                    if (obj.equals(this.A07.A0A(iA03, this.A0A, true).A03)) {
                        AQ aqA03 = A03(ap, j);
                        if (aqA03 == null) {
                            return true ^ A0S(ap);
                        }
                        apA0E.A02 = A0J(apA0E.A02, iA03);
                        if (!A09(apA0E, aqA03)) {
                            return true ^ A0S(ap);
                        }
                    }
                }
                return true ^ A0S(ap);
            }
            if (apA0E.A02.A06) {
                iA03 = this.A07.A03(iA03, this.A0A, this.A0B, this.A01, this.A09);
            }
            ap = apA0E;
        }
        return true;
    }

    public final boolean A0V(boolean z) {
        this.A09 = z;
        return A08();
    }
}
