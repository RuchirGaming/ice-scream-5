package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import com.google.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AP {
    public static byte[] A0F;
    public static String[] A0G = {"veEP335vIU", "oLB3f1kinZ5WOxb9JrKF9bI12rnC7Hj4", "JTOn230cVZ0r3ImY4sjYKOAnliXJWsYG", "qI3jAuZXuqqi9ieUnmB3HYz1RRsZ6ptY", "FV6PRsoISyO05pqLoteca44", "2aqdzlIyDZTOMtMqQXI", "yc78GsDKEqwKVvSYIw58zbgjS6oh7wuT", "vKvp49qN2fZ5TwJRBPfaEcKl4xZFQEWJ"};
    public long A00;
    public AP A01;
    public AQ A02;
    public TrackGroupArray A03;
    public HH A04;
    public boolean A05;
    public boolean A06;
    public HH A07;
    public final V3 A08;
    public final Object A09;
    public final InterfaceC0585Fi[] A0A;
    public final boolean[] A0B;
    public final FN A0C;
    public final HG A0D;
    public final InterfaceC0468Ah[] A0E;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0F = new byte[]{42, 66, 65, 70, 62, 45, 66, 79, 70, 76, 65, 37, 76, 73, 65, 66, 79, 50, 71, 84, 75, 81, 70, 2, 84, 71, 78, 71, 67, 85, 71, 2, 72, 67, 75, 78, 71, 70, Ascii.DLE};
    }

    static {
        A01();
    }

    public AP(InterfaceC0468Ah[] interfaceC0468AhArr, long j, HG hg, HJ hj, FN fn, Object obj, AQ aq) {
        this.A0E = interfaceC0468AhArr;
        this.A00 = j - aq.A03;
        this.A0D = hg;
        this.A0C = fn;
        this.A09 = I6.A01(obj);
        this.A02 = aq;
        this.A0A = new InterfaceC0585Fi[interfaceC0468AhArr.length];
        this.A0B = new boolean[interfaceC0468AhArr.length];
        V3 v3A4O = fn.A4O(aq.A04, hj);
        this.A08 = aq.A02 != Long.MIN_VALUE ? new C0498Bm(v3A4O, true, 0L, aq.A02) : v3A4O;
    }

    private void A02(HH hh) {
        int i = 0;
        while (true) {
            int i2 = hh.A00;
            String[] strArr = A0G;
            if (strArr[1].charAt(21) != strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[2] = "zTmDI2eB0pskJnfpVdGiT2gSjaG941UO";
            strArr2[3] = "GwIuNKKr0Vh704cWvV3fzSTRpdmwONBr";
            if (i < i2) {
                boolean zA00 = hh.A00(i);
                HD hdA00 = hh.A01.A00(i);
                if (zA00 && hdA00 != null) {
                    hdA00.A56();
                }
                i++;
            } else {
                return;
            }
        }
    }

    private void A03(HH hh) {
        HH hh2 = this.A07;
        this.A07 = hh;
        HH hh3 = this.A07;
        if (hh3 != null) {
            A02(hh3);
        }
    }

    private void A04(InterfaceC0585Fi[] interfaceC0585FiArr) {
        int i = 0;
        while (true) {
            InterfaceC0468Ah[] interfaceC0468AhArr = this.A0E;
            if (i < interfaceC0468AhArr.length) {
                if (interfaceC0468AhArr[i].A7b() == 5 && this.A04.A00(i)) {
                    interfaceC0585FiArr[i] = new V8();
                }
                i++;
            } else {
                return;
            }
        }
    }

    private void A05(InterfaceC0585Fi[] interfaceC0585FiArr) {
        int i = 0;
        while (true) {
            InterfaceC0468Ah[] interfaceC0468AhArr = this.A0E;
            if (i < interfaceC0468AhArr.length) {
                if (interfaceC0468AhArr[i].A7b() == 5) {
                    interfaceC0585FiArr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final long A06() {
        if (this.A06) {
            return this.A08.A6w();
        }
        return 0L;
    }

    public final long A07() {
        return this.A00;
    }

    public final long A08(long j) {
        return j - A07();
    }

    public final long A09(long j) {
        return A07() + j;
    }

    public final long A0A(long j, boolean z) {
        return A0B(j, z, new boolean[this.A0E.length]);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d A[SYNTHETIC] */
    public final long A0B(long j, boolean z, boolean[] zArr) {
        boolean z2;
        int i = 0;
        while (true) {
            boolean z3 = false;
            if (i >= this.A04.A00) {
                break;
            }
            boolean[] zArr2 = this.A0B;
            if (!z && this.A04.A02(this.A07, i)) {
                z3 = true;
            }
            zArr2[i] = z3;
            i++;
        }
        A05(this.A0A);
        A03(this.A04);
        if (A0G[7].charAt(5) != '9') {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[4] = "QjaNyuHuRXZwiIdLefV3JnB";
        strArr[5] = "qMpMOgpNZnnJVrHuPMC";
        HE he = this.A04.A01;
        long jAEE = this.A08.AEE(he.A01(), this.A0B, this.A0A, zArr, j);
        A04(this.A0A);
        this.A05 = false;
        int i2 = 0;
        while (true) {
            InterfaceC0585Fi[] interfaceC0585FiArr = this.A0A;
            if (i2 < interfaceC0585FiArr.length) {
                InterfaceC0585Fi interfaceC0585Fi = interfaceC0585FiArr[i2];
                if (A0G[7].charAt(5) != '9') {
                    String[] strArr2 = A0G;
                    strArr2[4] = "ECZNN42Owql1H3dvmIySnd1";
                    strArr2[5] = "Y1ZBsUrBheVlA6CxnB4";
                    if (interfaceC0585Fi != null) {
                        I6.A04(this.A04.A00(i2));
                        if (this.A0E[i2].A7b() != 5) {
                            this.A05 = true;
                        }
                    } else {
                        if (he.A00(i2) == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        I6.A04(z2);
                    }
                } else {
                    A0G[0] = "F5cg";
                    if (interfaceC0585Fi != null) {
                        I6.A04(this.A04.A00(i2));
                        if (this.A0E[i2].A7b() != 5) {
                            this.A05 = true;
                        }
                    } else {
                        if (he.A00(i2) == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        I6.A04(z2);
                    }
                }
                i2++;
            } else {
                return jAEE;
            }
        }
    }

    public final long A0C(boolean z) {
        if (!this.A06) {
            return this.A02.A03;
        }
        long jA5q = this.A08.A5q();
        if (jA5q == Long.MIN_VALUE && z) {
            AQ aq = this.A02;
            String[] strArr = A0G;
            if (strArr[1].charAt(21) != strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            A0G[0] = "Yxep602BeUF0L8l";
            return aq.A01;
        }
        return jA5q;
    }

    public final void A0D() {
        A03(null);
        try {
            if (this.A02.A02 != Long.MIN_VALUE) {
                this.A0C.ADX(((C0498Bm) this.A08).A05);
            } else {
                this.A0C.ADX(this.A08);
            }
        } catch (RuntimeException e) {
            Log.e(A00(0, 17, 116), A00(17, 22, 121), e);
        }
    }

    public final void A0E(float f) throws A9 {
        this.A06 = true;
        this.A03 = this.A08.A7a();
        A0I(f);
        long jA0A = A0A(this.A02.A03, false);
        this.A00 += this.A02.A03 - jA0A;
        this.A02 = this.A02.A01(jA0A);
    }

    public final void A0F(long j) {
        this.A08.A48(A08(j));
    }

    public final void A0G(long j) {
        if (this.A06) {
            this.A08.ADO(A08(j));
        }
    }

    public final boolean A0H() {
        return this.A06 && (!this.A05 || this.A08.A5q() == Long.MIN_VALUE);
    }

    public final boolean A0I(float f) throws A9 {
        HH hhA0T = this.A0D.A0T(this.A0E, this.A03);
        if (hhA0T.A01(this.A07)) {
            return false;
        }
        this.A04 = hhA0T;
        for (HD trackSelection : this.A04.A01.A01()) {
            if (trackSelection != null) {
                trackSelection.ABa(f);
            }
        }
        return true;
    }
}
