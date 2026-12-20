package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class DT implements Handler.Callback, V4, HF, FM, A6, InterfaceC0464Ad {
    public static byte[] A0V;
    public static String[] A0W = {"86glHvEVsTHsOarjgO3yrK", "TuAJpp7uzbfmMtpdLTRiZnKK78MiZtWb", "2J1ujHTPZohQZteX1j6kCS7zhajZ8mZI", "eCxkC7v7XtRVNueTNXvbthBaIEqCwNNl", "l3Yyub2xLFiYeWCCac", "TG0XkoHYQCfebcNj4J", "6SVWI1Jvh0Z3jrcRBB9hLc8AjjQAtTry", "lVbeqNrXIfO7zu9EZv7JtI"};
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public AI A04;
    public AT A05;
    public FN A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public InterfaceC1018Wn[] A0C;
    public final long A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final C1021Wq A0G;
    public final InterfaceC1019Wo A0H;
    public final AO A0J;
    public final C0472Am A0L;
    public final C0473An A0M;
    public final HG A0N;
    public final HH A0O;
    public final I9 A0P;
    public final IJ A0Q;
    public final ArrayList<AG> A0R;
    public final boolean A0S;
    public final InterfaceC1018Wn[] A0T;
    public final InterfaceC0468Ah[] A0U;
    public final AR A0K = new AR();
    public C0471Ak A06 = C0471Ak.A03;
    public final AH A0I = new AH(null);

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0V, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0K() {
        A0V = new byte[]{40, Ascii.NAK, 2, 61, 1, Ascii.FF, Ascii.DC4, 8, Ascii.US, 36, 0, Ascii.GS, 1, 36, 3, Ascii.EM, 8, Ascii.US, 3, Ascii.FF, 1, 40, Ascii.NAK, 2, 61, 1, Ascii.FF, Ascii.DC4, 8, Ascii.US, 36, 0, Ascii.GS, 1, 36, 3, Ascii.EM, 8, Ascii.US, 3, Ascii.FF, 1, 87, 37, Ascii.FF, 3, 9, 1, 8, Ascii.US, Ascii.EM, 55, 62, 63, 34, 57, 62, 55, 112, 61, 53, 35, 35, 49, 55, 53, 35, 112, 35, 53, 62, 36, 112, 49, 54, 36, 53, 34, 112, 34, 53, 60, 53, 49, 35, 53, 126, 71, 96, 122, 107, 124, 96, 111, 98, 46, 124, 123, 96, 122, 103, 99, 107, 46, 107, 124, 124, 97, 124, 32, 50, Ascii.SO, 3, Ascii.ESC, 0, 3, 1, 9, 66, 7, Ascii.DLE, Ascii.DLE, Ascii.CR, Ascii.DLE, 76, 102, 90, SignedBytes.MAX_POWER_OF_TWO, 71, 86, 80, Ascii.NAK, 80, 71, 71, 90, 71, Ascii.ESC, 74, 109, 118, 105, 57, 127, 120, 112, 117, 124, 125, 55, 119, 124, SignedBytes.MAX_POWER_OF_TWO, 124, 126, 118, 68, 124, 97, 120};
    }

    static {
        A0K();
    }

    public DT(InterfaceC1018Wn[] interfaceC1018WnArr, HG hg, HH hh, AO ao, boolean z, int i, boolean z2, Handler handler, InterfaceC1019Wo interfaceC1019Wo, I9 i9) {
        this.A0T = interfaceC1018WnArr;
        this.A0N = hg;
        this.A0O = hh;
        this.A0J = ao;
        this.A08 = z;
        this.A02 = i;
        this.A0B = z2;
        this.A0E = handler;
        this.A0H = interfaceC1019Wo;
        this.A0P = i9;
        this.A0D = ao.A5j();
        this.A0S = ao.ADt();
        this.A05 = new AT(AbstractC0474Ao.A01, C.TIME_UNSET, TrackGroupArray.A04, hh);
        this.A0U = new InterfaceC0468Ah[interfaceC1018WnArr.length];
        for (int i2 = 0; i2 < interfaceC1018WnArr.length; i2++) {
            interfaceC1018WnArr[i2].AEN(i2);
            this.A0U[i2] = interfaceC1018WnArr[i2].A5u();
        }
        this.A0G = new C1021Wq(this, i9);
        this.A0R = new ArrayList<>();
        this.A0C = new InterfaceC1018Wn[0];
        this.A0M = new C0473An();
        this.A0L = new C0472Am();
        hg.A00(this);
        this.A0F = new HandlerThread(A06(21, 29, 15), -16);
        this.A0F.start();
        this.A0Q = i9.A4H(this.A0F.getLooper(), this);
    }

    private int A00() {
        AbstractC0474Ao abstractC0474Ao = this.A05.A03;
        if (abstractC0474Ao.A0E()) {
            return 0;
        }
        return abstractC0474Ao.A0B(abstractC0474Ao.A05(this.A0B), this.A0M).A00;
    }

    private int A01(int i, AbstractC0474Ao abstractC0474Ao, AbstractC0474Ao abstractC0474Ao2) {
        int maxIterations = i;
        int iA04 = -1;
        int iA00 = abstractC0474Ao.A00();
        for (int i2 = 0; i2 < iA00 && iA04 == -1; i2++) {
            maxIterations = abstractC0474Ao.A03(maxIterations, this.A0L, this.A0M, this.A02, this.A0B);
            if (maxIterations == -1) {
                break;
            }
            iA04 = abstractC0474Ao2.A04(abstractC0474Ao.A0A(maxIterations, this.A0L, true).A03);
        }
        return iA04;
    }

    private long A02(FL fl, long j) throws A9 {
        return A03(fl, j, this.A0K.A0G() != this.A0K.A0H());
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    private long A03(FL fl, long j, boolean z) throws A9 {
        boolean z2;
        String[] strArr;
        A0H();
        this.A09 = false;
        A0N(2);
        AP apA0G = this.A0K.A0G();
        AP newPlayingPeriodHolder = apA0G;
        while (newPlayingPeriodHolder != null) {
            if (A0t(fl, j, newPlayingPeriodHolder)) {
                this.A0K.A0S(newPlayingPeriodHolder);
                break;
            }
            newPlayingPeriodHolder = this.A0K.A0C();
        }
        if (apA0G != newPlayingPeriodHolder || z) {
            InterfaceC1018Wn[] interfaceC1018WnArr = this.A0C;
            if (A0W[5].length() == 18) {
                A0W[4] = "MfZ5b0v7S5HL";
                for (InterfaceC1018Wn interfaceC1018Wn : interfaceC1018WnArr) {
                    if (A0W[6].charAt(23) != 'j') {
                        A0W[4] = "gre2iAEzIfwakAGQE6Y0w4gvRDGAgj";
                        A0b(interfaceC1018Wn);
                    }
                }
                this.A0C = new InterfaceC1018Wn[0];
                apA0G = null;
                if (newPlayingPeriodHolder != null) {
                    A0V(apA0G);
                    z2 = newPlayingPeriodHolder.A05;
                    strArr = A0W;
                    if (strArr[1].charAt(27) != strArr[2].charAt(27)) {
                        A0W[5] = "xpv6IUpjcorvZnU437";
                        if (z2) {
                            j = newPlayingPeriodHolder.A08.AED(j);
                            newPlayingPeriodHolder.A08.A4n(j - this.A0D, this.A0S);
                        }
                        A0P(j);
                        A09();
                    }
                } else {
                    this.A0K.A0O(true);
                    A0P(j);
                }
                this.A0Q.AEF(2);
                return j;
            }
        } else {
            if (newPlayingPeriodHolder != null) {
                A0V(apA0G);
                z2 = newPlayingPeriodHolder.A05;
                strArr = A0W;
                if (strArr[1].charAt(27) != strArr[2].charAt(27)) {
                    A0W[5] = "xpv6IUpjcorvZnU437";
                    if (z2) {
                        j = newPlayingPeriodHolder.A08.AED(j);
                        newPlayingPeriodHolder.A08.A4n(j - this.A0D, this.A0S);
                    }
                    A0P(j);
                    A09();
                }
            } else {
                this.A0K.A0O(true);
                A0P(j);
            }
            this.A0Q.AEF(2);
            return j;
        }
        throw new RuntimeException();
    }

    private Pair<Integer, Long> A04(AI ai, boolean z) {
        int iA01;
        AbstractC0474Ao abstractC0474Ao = this.A05.A03;
        AbstractC0474Ao abstractC0474Ao2 = ai.A02;
        if (abstractC0474Ao.A0E()) {
            return null;
        }
        if (abstractC0474Ao2.A0E()) {
            abstractC0474Ao2 = abstractC0474Ao;
        }
        try {
            Pair<Integer, Long> pairA07 = abstractC0474Ao2.A07(this.A0M, this.A0L, ai.A00, ai.A01);
            if (abstractC0474Ao == abstractC0474Ao2) {
                return pairA07;
            }
            int iA04 = abstractC0474Ao.A04(abstractC0474Ao2.A0A(((Integer) pairA07.first).intValue(), this.A0L, true).A03);
            if (iA04 != -1) {
                Integer numValueOf = Integer.valueOf(iA04);
                Object obj = pairA07.second;
                if (A0W[5].length() != 18) {
                    throw new RuntimeException();
                }
                A0W[4] = "NzmvKaw5D7qN";
                return Pair.create(numValueOf, obj);
            }
            if (!z || (iA01 = A01(((Integer) pairA07.first).intValue(), abstractC0474Ao2, abstractC0474Ao)) == -1) {
                return null;
            }
            int i = abstractC0474Ao.A09(iA01, this.A0L).A00;
            String[] strArr = A0W;
            if (strArr[1].charAt(27) == strArr[2].charAt(27)) {
                return A05(abstractC0474Ao, i, C.TIME_UNSET);
            }
            A0W[4] = "Yw40DLhiFndXC7wfBusX4OUMnHZHVu";
            return A05(abstractC0474Ao, i, C.TIME_UNSET);
        } catch (IndexOutOfBoundsException unused) {
            throw new AN(abstractC0474Ao, ai.A00, ai.A01);
        }
    }

    private Pair<Integer, Long> A05(AbstractC0474Ao abstractC0474Ao, int i, long j) {
        return abstractC0474Ao.A07(this.A0M, this.A0L, i, j);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0080  */
    /* JADX WARN: Code duplicated, block: B:56:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0155  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x0198  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d9  */
    private void A07() throws A9, IOException {
        long jAFA = this.A0P.AFA();
        A0I();
        if (!this.A0K.A0P()) {
            A0B();
            A0R(jAFA, 10L);
            return;
        }
        AP apA0G = this.A0K.A0G();
        C0661Ii.A02(A06(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 10, 113));
        A0J();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        apA0G.A08.A4n(this.A05.A0A - this.A0D, this.A0S);
        boolean z = true;
        boolean renderersReadyOrEnded = true;
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0C) {
            interfaceC1018Wn.ADf(this.A03, jElapsedRealtime);
            boolean z2 = true;
            if (z) {
                boolean zA8J = interfaceC1018Wn.A8J();
                String[] strArr = A0W;
                if (strArr[0].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0W[5] = "7MZ43Mfosz2cVY7YLE";
                if (zA8J) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (A0W[5].length() != 18) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0W;
            strArr2[1] = "fzNe8vrGdkAB7w8Spfiah9EVMBtgHYCD";
            strArr2[2] = "yf8JTWMsX4Kj3fiI7V6gWL7AnmER89HT";
            boolean rendererReadyOrEnded = interfaceC1018Wn.A8U() || interfaceC1018Wn.A8J() || A0s(interfaceC1018Wn);
            if (!rendererReadyOrEnded) {
                interfaceC1018Wn.A9Q();
            }
            if (!renderersReadyOrEnded || !rendererReadyOrEnded) {
                z2 = false;
            }
            renderersReadyOrEnded = z2;
        }
        if (!renderersReadyOrEnded) {
            A0B();
        }
        long playingPeriodDurationUs = apA0G.A02.A01;
        if (z && (playingPeriodDurationUs == C.TIME_UNSET || playingPeriodDurationUs <= this.A05.A0A)) {
            AQ aq = apA0G.A02;
            if (A0W[3].charAt(0) != 'c') {
                String[] strArr3 = A0W;
                strArr3[0] = "wV9HOTo1O64nuX5ISvKSbD";
                strArr3[7] = "bxDx4NmgY0h2jOwlZLjnQH";
                if (aq.A05) {
                    A0N(4);
                    A0H();
                } else if (this.A05.A00 != 2) {
                    if (this.A05.A00 == 3) {
                        this.A09 = this.A08;
                        if (A0W[4].length() == 29) {
                            throw new RuntimeException();
                        }
                        A0W[5] = "etImyFrMwyU7Uaqc08";
                        A0N(2);
                        A0H();
                    }
                } else if (this.A05.A00 == 3) {
                    this.A09 = this.A08;
                    if (A0W[4].length() == 29) {
                        throw new RuntimeException();
                    }
                    A0W[5] = "etImyFrMwyU7Uaqc08";
                    A0N(2);
                    A0H();
                }
            }
            throw new RuntimeException();
        }
        if (this.A05.A00 != 2 && A0u(renderersReadyOrEnded)) {
            A0N(3);
            if (this.A08) {
                A0G();
            }
        } else if (this.A05.A00 == 3 && (this.A0C.length != 0 ? !renderersReadyOrEnded : !A0q())) {
            this.A09 = this.A08;
            if (A0W[4].length() == 29) {
                throw new RuntimeException();
            }
            A0W[5] = "etImyFrMwyU7Uaqc08";
            A0N(2);
            A0H();
        }
        AT at = this.A05;
        String[] strArr4 = A0W;
        if (strArr4[1].charAt(27) == strArr4[2].charAt(27)) {
            throw new RuntimeException();
        }
        A0W[4] = "xlSDIVprGLpZzqi21Os";
        if (at.A00 == 2) {
            for (InterfaceC1018Wn interfaceC1018Wn2 : this.A0C) {
                interfaceC1018Wn2.A9Q();
            }
        }
        boolean z3 = this.A08;
        String[] strArr5 = A0W;
        if (strArr5[0].length() != strArr5[7].length()) {
            if (z3) {
                if (this.A05.A00 != 3) {
                    A0R(jAFA, 10L);
                }
            }
            C0661Ii.A00();
        }
        String[] strArr6 = A0W;
        strArr6[0] = "A8R7VCW6d20zhsH9TJ0X19";
        strArr6[7] = "kPu9qHLeO477rnG8ZKl3CX";
        if (z3) {
            if (this.A05.A00 != 3) {
                A0R(jAFA, 10L);
            }
        }
        C0661Ii.A00();
        if (this.A05.A00 == 2) {
            A0R(jAFA, 10L);
        } else if (this.A0C.length != 0 && this.A05.A00 != 4) {
            A0R(jAFA, 1000L);
        } else {
            this.A0Q.ADc(2);
        }
        C0661Ii.A00();
    }

    private void A08() {
        A0N(4);
        A0o(false, true, false);
    }

    private void A09() {
        AP apA0F = this.A0K.A0F();
        long jA06 = apA0F.A06();
        if (jA06 == Long.MIN_VALUE) {
            A0k(false);
            return;
        }
        long bufferedDurationUs = jA06 - apA0F.A08(this.A03);
        boolean zAEZ = this.A0J.AEZ(bufferedDurationUs, this.A0G.A78().A01);
        A0k(zAEZ);
        if (zAEZ) {
            long nextLoadPositionUs = this.A03;
            apA0F.A0F(nextLoadPositionUs);
        }
    }

    private void A0A() {
        int i;
        if (this.A0I.A06(this.A05)) {
            Handler handler = this.A0E;
            int i2 = this.A0I.A01;
            if (this.A0I.A03) {
                i = this.A0I.A00;
            } else {
                i = -1;
            }
            handler.obtainMessage(0, i2, i, this.A05).sendToTarget();
            this.A0I.A05(this.A05);
        }
    }

    private void A0B() throws IOException {
        AP apA0F = this.A0K.A0F();
        AP apA0H = this.A0K.A0H();
        if (apA0F != null && !apA0F.A06) {
            if (apA0H != null) {
                AP readingPeriodHolder = apA0H.A01;
                if (readingPeriodHolder != apA0F) {
                    return;
                }
            }
            for (InterfaceC1018Wn renderer : this.A0C) {
                if (!renderer.A7w()) {
                    return;
                }
            }
            apA0F.A08.A9O();
        }
    }

    private void A0C() throws IOException {
        this.A0K.A0M(this.A03);
        if (this.A0K.A0Q()) {
            AQ aqA0I = this.A0K.A0I(this.A03, this.A05);
            if (aqA0I == null) {
                this.A07.A9P();
                return;
            }
            this.A0K.A0K(this.A0U, this.A0N, this.A0J.A5e(), this.A07, this.A05.A03.A0A(aqA0I.A04.A02, this.A0L, true).A03, aqA0I).ACy(this, aqA0I.A03);
            A0k(true);
        }
    }

    private void A0D() {
        A0o(true, true, true);
        this.A0J.ABq();
        A0N(1);
        this.A0F.quit();
        synchronized (this) {
            this.A0A = true;
            notifyAll();
        }
    }

    private void A0E() throws A9 {
        if (!this.A0K.A0P()) {
            return;
        }
        float f = this.A0G.A78().A01;
        AP apA0H = this.A0K.A0H();
        boolean z = true;
        for (AP apA0G = this.A0K.A0G(); apA0G != null; apA0G = apA0G.A01) {
            boolean selectionsChangedForReadPeriod = apA0G.A06;
            if (!selectionsChangedForReadPeriod) {
                return;
            }
            if (!apA0G.A0I(f)) {
                if (apA0G == apA0H) {
                    z = false;
                }
            } else {
                if (z) {
                    AP apA0G2 = this.A0K.A0G();
                    boolean zA0S = this.A0K.A0S(apA0G2);
                    boolean[] zArr = new boolean[this.A0T.length];
                    long jA0B = apA0G2.A0B(this.A05.A0A, zA0S, zArr);
                    A0i(apA0G2.A03, apA0G2.A04);
                    if (this.A05.A00 != 4 && jA0B != this.A05.A0A) {
                        AT at = this.A05;
                        this.A05 = at.A04(at.A04, jA0B, this.A05.A01);
                        this.A0I.A04(4);
                        A0P(jA0B);
                    }
                    int i = 0;
                    int enabledRendererCount = this.A0T.length;
                    boolean[] zArr2 = new boolean[enabledRendererCount];
                    int i2 = 0;
                    while (true) {
                        InterfaceC1018Wn[] interfaceC1018WnArr = this.A0T;
                        if (i2 >= interfaceC1018WnArr.length) {
                            this.A05 = this.A05.A05(apA0G2.A03, apA0G2.A04);
                            A0p(zArr2, i);
                            break;
                        }
                        InterfaceC1018Wn interfaceC1018Wn = interfaceC1018WnArr[i2];
                        zArr2[i2] = interfaceC1018Wn.A7Q() != 0;
                        InterfaceC0585Fi interfaceC0585Fi = apA0G2.A0A[i2];
                        if (interfaceC0585Fi != null) {
                            i++;
                        }
                        if (zArr2[i2]) {
                            InterfaceC0585Fi interfaceC0585FiA7V = interfaceC1018Wn.A7V();
                            if (A0W[4].length() == 29) {
                                throw new RuntimeException();
                            }
                            A0W[4] = "CIOLNyaJNw";
                            if (interfaceC0585Fi != interfaceC0585FiA7V) {
                                A0b(interfaceC1018Wn);
                            } else if (zArr[i2]) {
                                interfaceC1018Wn.ADs(this.A03);
                            }
                        }
                        i2++;
                    }
                } else {
                    this.A0K.A0S(apA0G);
                    if (apA0G.A06) {
                        apA0G.A0A(Math.max(apA0G.A02.A03, apA0G.A08(this.A03)), false);
                        A0i(apA0G.A03, apA0G.A04);
                    }
                }
                if (this.A05.A00 != 4) {
                    A09();
                    A0J();
                    this.A0Q.AEF(2);
                    return;
                }
                return;
            }
        }
    }

    private void A0F() {
        for (int size = this.A0R.size() - 1; size >= 0; size--) {
            if (!A0r(this.A0R.get(size))) {
                this.A0R.get(size).A03.A0A(false);
                this.A0R.remove(size);
            }
        }
        Collections.sort(this.A0R);
    }

    private void A0G() throws A9 {
        this.A09 = false;
        this.A0G.A05();
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0C) {
            interfaceC1018Wn.start();
        }
    }

    private void A0H() throws A9 {
        this.A0G.A06();
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0C) {
            A0c(interfaceC1018Wn);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    private void A0I() throws A9, IOException {
        boolean z;
        InterfaceC0585Fi interfaceC0585Fi;
        InterfaceC0585Fi sampleStream;
        int i;
        DT dt = this;
        FN fn = dt.A07;
        if (fn == null) {
            return;
        }
        if (dt.A01 > 0) {
            fn.A9P();
            return;
        }
        A0C();
        AP apA0F = dt.A0K.A0F();
        if (apA0F == null || apA0F.A0H()) {
            dt.A0k(false);
        } else if (!dt.A05.A08) {
            A09();
        }
        if (!dt.A0K.A0P()) {
            return;
        }
        AP apA0G = dt.A0K.A0G();
        AP apA0H = dt.A0K.A0H();
        boolean z2 = false;
        while (true) {
            boolean z3 = dt.A08;
            String[] strArr = A0W;
            if (strArr[1].charAt(27) == strArr[2].charAt(27)) {
                throw new RuntimeException();
            }
            A0W[6] = "0oLwhKi5Kra6RCRQth8cI0tAgv4BlfMk";
            if (z3 && apA0G != apA0H && dt.A03 >= apA0G.A01.A00) {
                if (z2) {
                    A0A();
                }
                boolean advancedPlayingPeriod = apA0G.A02.A06;
                if (advancedPlayingPeriod) {
                    i = 0;
                } else {
                    i = 3;
                }
                AP ap = apA0G;
                apA0G = dt.A0K.A0C();
                dt.A0V(ap);
                dt.A05 = dt.A05.A04(apA0G.A02.A04, apA0G.A02.A03, apA0G.A02.A00);
                dt.A0I.A04(i);
                A0J();
                z2 = true;
            } else if (apA0H.A02.A05) {
                int i2 = 0;
                while (true) {
                    InterfaceC1018Wn[] interfaceC1018WnArr = dt.A0T;
                    if (i2 < interfaceC1018WnArr.length) {
                        InterfaceC1018Wn interfaceC1018Wn = interfaceC1018WnArr[i2];
                        InterfaceC0585Fi interfaceC0585Fi2 = apA0H.A0A[i2];
                        if (interfaceC0585Fi2 != null) {
                            InterfaceC0585Fi sampleStream2 = interfaceC1018Wn.A7V();
                            if (sampleStream2 == interfaceC0585Fi2 && interfaceC1018Wn.A7w()) {
                                interfaceC1018Wn.AEL();
                            }
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            } else {
                if (apA0H.A01 == null || !apA0H.A01.A06) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    InterfaceC1018Wn[] interfaceC1018WnArr2 = dt.A0T;
                    int length = interfaceC1018WnArr2.length;
                    int i4 = A0W[3].charAt(0);
                    if (i4 != 99) {
                        A0W[4] = "ghsgso7PHHKUfGJDBRDWa58h1rLx";
                        if (i3 >= length) {
                            break;
                        }
                        InterfaceC1018Wn interfaceC1018Wn2 = interfaceC1018WnArr2[i3];
                        interfaceC0585Fi = apA0H.A0A[i3];
                        sampleStream = interfaceC1018Wn2.A7V();
                        if (sampleStream != interfaceC0585Fi) {
                            if (interfaceC0585Fi == null && !interfaceC1018Wn2.A7w()) {
                                return;
                            } else {
                                i3++;
                            }
                        } else {
                            return;
                        }
                    } else {
                        String[] strArr2 = A0W;
                        strArr2[1] = "W3Zxvi1uQeiwcOM1a3uIixoX4KFWrQEX";
                        strArr2[2] = "hMjrL9hJ9zdobOz7Vqnbeo3Jken9e002";
                        if (i3 >= length) {
                            break;
                        }
                        InterfaceC1018Wn interfaceC1018Wn3 = interfaceC1018WnArr2[i3];
                        interfaceC0585Fi = apA0H.A0A[i3];
                        sampleStream = interfaceC1018Wn3.A7V();
                        if (sampleStream != interfaceC0585Fi) {
                            return;
                        }
                        if (interfaceC0585Fi == null) {
                        }
                        i3++;
                    }
                }
                HH hh = apA0H.A04;
                AP apA0D = dt.A0K.A0D();
                HH hh2 = apA0D.A04;
                long jADH = apA0D.A08.ADH();
                if (A0W[4].length() != 29) {
                    A0W[6] = "vjt4oSs9hMr9NwWN4mwojUjVUYrN8cQ6";
                    if (jADH != C.TIME_UNSET) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (jADH != C.TIME_UNSET) {
                    z = true;
                } else {
                    z = false;
                }
                int i5 = 0;
                while (true) {
                    InterfaceC1018Wn[] interfaceC1018WnArr3 = dt.A0T;
                    int i6 = interfaceC1018WnArr3.length;
                    if (i5 < i6) {
                        InterfaceC1018Wn interfaceC1018Wn4 = interfaceC1018WnArr3[i5];
                        boolean rendererWasEnabled = hh.A00(i5);
                        if (rendererWasEnabled) {
                            if (z) {
                                interfaceC1018Wn4.AEL();
                            } else if (interfaceC1018Wn4.A8G()) {
                                continue;
                            } else {
                                HD hdA00 = hh2.A01.A00(i5);
                                boolean zA00 = hh2.A00(i5);
                                boolean z4 = dt.A0U[i5].A7b() == 5;
                                C0469Ai c0469Ai = hh.A03[i5];
                                C0469Ai[] c0469AiArr = hh2.A03;
                                String[] strArr3 = A0W;
                                if (strArr3[1].charAt(27) == strArr3[2].charAt(27)) {
                                    throw new RuntimeException();
                                }
                                A0W[5] = "Ap10Ra2l8gLZ0YRne2";
                                C0469Ai newConfig = c0469AiArr[i5];
                                if (zA00 && newConfig.equals(c0469Ai) && !z4) {
                                    Format[] formatArrA0v = A0v(hdA00);
                                    InterfaceC0585Fi[] interfaceC0585FiArr = apA0D.A0A;
                                    if (A0W[3].charAt(0) == 'c') {
                                        throw new RuntimeException();
                                    }
                                    A0W[5] = "P6QWonkpaKbLAx4pgk";
                                    interfaceC1018Wn4.ADh(formatArrA0v, interfaceC0585FiArr[i5], apA0D.A07());
                                } else {
                                    interfaceC1018Wn4.AEL();
                                }
                            }
                        }
                        i5++;
                        dt = this;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private void A0J() throws A9 {
        long jA0C;
        if (!this.A0K.A0P()) {
            return;
        }
        AP apA0G = this.A0K.A0G();
        long jADH = apA0G.A08.ADH();
        if (jADH != C.TIME_UNSET) {
            A0P(jADH);
            long periodPositionUs = this.A05.A0A;
            if (jADH != periodPositionUs) {
                AT at = this.A05;
                this.A05 = at.A04(at.A04, jADH, this.A05.A01);
                this.A0I.A04(4);
            }
        } else {
            this.A03 = this.A0G.A04();
            long jA08 = apA0G.A08(this.A03);
            A0Q(this.A05.A0A, jA08);
            this.A05.A0A = jA08;
        }
        AT at2 = this.A05;
        if (this.A0C.length == 0) {
            jA0C = apA0G.A02.A01;
        } else {
            jA0C = apA0G.A0C(true);
        }
        at2.A09 = jA0C;
    }

    private void A0L(float f) {
        for (AP apA0E = this.A0K.A0E(); apA0E != null; apA0E = apA0E.A01) {
            if (apA0E.A04 != null) {
                for (HD trackSelection : apA0E.A04.A01.A01()) {
                    if (trackSelection != null) {
                        trackSelection.ABa(f);
                    }
                }
            }
        }
    }

    private void A0M(int i) throws A9 {
        this.A02 = i;
        if (!this.A0K.A0R(i)) {
            A0j(true);
        }
    }

    private void A0N(int i) {
        if (this.A05.A00 != i) {
            this.A05 = this.A05.A02(i);
        }
    }

    private void A0O(int i, boolean z, int i2) throws A9 {
        AP apA0G = this.A0K.A0G();
        InterfaceC1018Wn interfaceC1018Wn = this.A0T[i];
        this.A0C[i2] = interfaceC1018Wn;
        if (interfaceC1018Wn.A7Q() == 0) {
            C0469Ai c0469Ai = apA0G.A04.A03[i];
            Format[] formatArrA0v = A0v(apA0G.A04.A01.A00(i));
            boolean z2 = this.A08 && this.A05.A00 == 3;
            interfaceC1018Wn.A57(c0469Ai, formatArrA0v, apA0G.A0A[i], this.A03, !z && z2, apA0G.A07());
            this.A0G.A09(interfaceC1018Wn);
            if (z2) {
                interfaceC1018Wn.start();
            }
        }
    }

    private void A0P(long j) throws A9 {
        if (this.A0K.A0P()) {
            AP apA0G = this.A0K.A0G();
            if (A0W[4].length() == 29) {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[0] = "3Dp2X759xi1gKy2gc8ykMJ";
            strArr[7] = "GcHSrS1OF4oxjH6XmPjhKR";
            j = apA0G.A09(j);
        }
        this.A03 = j;
        this.A0G.A07(this.A03);
        for (InterfaceC1018Wn interfaceC1018Wn : this.A0C) {
            interfaceC1018Wn.ADs(this.A03);
        }
    }

    private void A0Q(long j, long j2) throws A9 {
        AG ag;
        if (this.A0R.isEmpty() || this.A05.A04.A01()) {
            return;
        }
        if (this.A05.A02 == j) {
            j--;
        }
        int i = this.A05.A04.A02;
        int i2 = this.A00;
        AG ag2 = i2 > 0 ? this.A0R.get(i2 - 1) : null;
        while (ag2 != null) {
            if (ag2.A00 <= i) {
                int i3 = ag2.A00;
                if (A0W[3].charAt(0) == 'c') {
                    throw new RuntimeException();
                }
                String[] strArr = A0W;
                strArr[0] = "ZbbXGQ7fBHqOH9bFx5EieA";
                strArr[7] = "wqQaVgv9yDX8FIaCovLxd4";
                if (i3 != i || ag2.A01 <= j) {
                    break;
                }
            }
            this.A00--;
            int i4 = this.A00;
            ag2 = i4 > 0 ? this.A0R.get(i4 - 1) : null;
        }
        if (this.A00 < this.A0R.size()) {
            ag = this.A0R.get(this.A00);
        } else {
            ag = null;
        }
        while (ag != null && ag.A02 != null && (ag.A00 < i || (ag.A00 == i && ag.A01 <= j))) {
            this.A00++;
            if (this.A00 < this.A0R.size()) {
                ag = this.A0R.get(this.A00);
            } else {
                ag = null;
            }
        }
        while (ag != null && ag.A02 != null && ag.A00 == i && ag.A01 > j && ag.A01 <= j2) {
            A0Z(ag.A03);
            if (ag.A03.A0B() || ag.A03.A0D()) {
                this.A0R.remove(this.A00);
            } else {
                this.A00++;
            }
            if (this.A00 < this.A0R.size()) {
                ag = this.A0R.get(this.A00);
            } else {
                ag = null;
            }
        }
    }

    private void A0R(long j, long j2) {
        this.A0Q.ADc(2);
        this.A0Q.AEG(2, j + j2);
    }

    private void A0S(AF af) throws A9 {
        Object playingPeriodUid;
        if (af.A01 != this.A07) {
            return;
        }
        AbstractC0474Ao abstractC0474Ao = this.A05.A03;
        AbstractC0474Ao abstractC0474Ao2 = af.A00;
        Object manifest = af.A02;
        this.A0K.A0N(abstractC0474Ao2);
        this.A05 = this.A05.A03(abstractC0474Ao2, manifest);
        A0F();
        int i = this.A01;
        if (i > 0) {
            this.A0I.A03(i);
            this.A01 = 0;
            AI ai = this.A04;
            if (ai != null) {
                Pair<Integer, Long> pairA04 = A04(ai, true);
                this.A04 = null;
                if (pairA04 == null) {
                    A08();
                    return;
                }
                int iIntValue = ((Integer) pairA04.first).intValue();
                long jLongValue = ((Long) pairA04.second).longValue();
                FL flA0L = this.A0K.A0L(iIntValue, jLongValue);
                this.A05 = this.A05.A04(flA0L, flA0L.A01() ? 0L : jLongValue, jLongValue);
                return;
            }
            if (this.A05.A02 != C.TIME_UNSET) {
                return;
            }
            boolean zA0E = abstractC0474Ao2.A0E();
            String[] strArr = A0W;
            if (strArr[1].charAt(27) == strArr[2].charAt(27)) {
                throw new RuntimeException();
            }
            A0W[4] = "lH2oXw2RUPBHBuRA0";
            if (zA0E) {
                A08();
                return;
            }
            Pair<Integer, Long> pairA05 = A05(abstractC0474Ao2, abstractC0474Ao2.A05(this.A0B), C.TIME_UNSET);
            int iIntValue2 = ((Integer) pairA05.first).intValue();
            long jLongValue2 = ((Long) pairA05.second).longValue();
            FL flA0L2 = this.A0K.A0L(iIntValue2, jLongValue2);
            this.A05 = this.A05.A04(flA0L2, flA0L2.A01() ? 0L : jLongValue2, jLongValue2);
            return;
        }
        int i2 = this.A05.A04.A02;
        long j = this.A05.A01;
        if (abstractC0474Ao.A0E()) {
            if (!abstractC0474Ao2.A0E()) {
                FL flA0L3 = this.A0K.A0L(i2, j);
                AT at = this.A05;
                long startPositionUs = flA0L3.A01() ? 0L : j;
                this.A05 = at.A04(flA0L3, startPositionUs, j);
                return;
            }
            return;
        }
        AP apA0E = this.A0K.A0E();
        if (apA0E == null) {
            C0472Am c0472Am = this.A0L;
            if (A0W[3].charAt(0) != 'c') {
                String[] strArr2 = A0W;
                strArr2[0] = "AIgzGczszMkheYOO0l2WDA";
                strArr2[7] = "AQm6fITMTu1q9a2hy8bL0W";
                playingPeriodUid = abstractC0474Ao.A0A(i2, c0472Am, true).A03;
            } else {
                A0W[6] = "kxPd1uECtZJZCmNWUxsBgkB7loYAAl3C";
                playingPeriodUid = abstractC0474Ao.A0A(i2, c0472Am, true).A03;
            }
        } else {
            playingPeriodUid = apA0E.A09;
        }
        int iA04 = abstractC0474Ao2.A04(playingPeriodUid);
        if (iA04 == -1) {
            int iA01 = A01(i2, abstractC0474Ao, abstractC0474Ao2);
            if (iA01 == -1) {
                A08();
                return;
            }
            Pair<Integer, Long> pairA06 = A05(abstractC0474Ao2, abstractC0474Ao2.A09(iA01, this.A0L).A00, C.TIME_UNSET);
            int iIntValue3 = ((Integer) pairA06.first).intValue();
            long jLongValue3 = ((Long) pairA06.second).longValue();
            FL flA0L4 = this.A0K.A0L(iIntValue3, jLongValue3);
            abstractC0474Ao2.A0A(iIntValue3, this.A0L, true);
            if (apA0E != null) {
                Object obj = this.A0L.A03;
                apA0E.A02 = apA0E.A02.A00(-1);
                while (apA0E.A01 != null) {
                    apA0E = apA0E.A01;
                    if (apA0E.A09.equals(obj)) {
                        apA0E.A02 = this.A0K.A0J(apA0E.A02, iIntValue3);
                    } else {
                        apA0E.A02 = apA0E.A02.A00(-1);
                    }
                }
            }
            this.A05 = this.A05.A04(flA0L4, A02(flA0L4, flA0L4.A01() ? 0L : jLongValue3), jLongValue3);
            return;
        }
        if (iA04 != i2) {
            AT atA01 = this.A05.A01(iA04);
            if (A0W[4].length() == 29) {
                throw new RuntimeException();
            }
            A0W[4] = "bxSLNYRWzgoGTszax8Z4I";
            this.A05 = atA01;
        }
        FL fl = this.A05.A04;
        if (fl.A01()) {
            FL flA0L5 = this.A0K.A0L(iA04, j);
            if (!flA0L5.equals(fl)) {
                this.A05 = this.A05.A04(flA0L5, A02(flA0L5, flA0L5.A01() ? 0L : j), j);
                return;
            }
        }
        if (!this.A0K.A0U(fl, this.A03)) {
            A0j(false);
        }
    }

    private void A0T(AI ai) throws Throwable {
        long contentPositionUs;
        FL flA0L;
        long jLongValue;
        boolean z;
        this.A0I.A03(1);
        Pair<Integer, Long> pairA04 = A04(ai, true);
        try {
            try {
                if (pairA04 == null) {
                    flA0L = new FL(A00());
                    jLongValue = C.TIME_UNSET;
                    contentPositionUs = C.TIME_UNSET;
                    z = true;
                } else {
                    int iIntValue = ((Integer) pairA04.first).intValue();
                    contentPositionUs = ((Long) pairA04.second).longValue();
                    flA0L = this.A0K.A0L(iIntValue, contentPositionUs);
                    if (flA0L.A01()) {
                        jLongValue = 0;
                        String[] strArr = A0W;
                        if (strArr[0].length() == strArr[7].length()) {
                            A0W[3] = "i2wx9svvSsraq7xK4Hb6P8jzWPWvECua";
                            z = true;
                        }
                        throw new RuntimeException();
                    }
                    jLongValue = ((Long) pairA04.second).longValue();
                    z = ai.A01 == C.TIME_UNSET;
                }
                if (this.A07 != null && this.A01 <= 0) {
                    try {
                        if (jLongValue != C.TIME_UNSET) {
                            long jA5b = jLongValue;
                            if (flA0L.equals(this.A05.A04)) {
                                AP apA0G = this.A0K.A0G();
                                String[] strArr2 = A0W;
                                if (strArr2[0].length() == strArr2[7].length()) {
                                    A0W[3] = "hQgZLd0P1yiuMRtM5yatEhywmfTa4Rur";
                                    if (apA0G != null && jA5b != 0) {
                                        jA5b = apA0G.A08.A5b(jA5b, this.A06);
                                    }
                                    if (A3.A01(jA5b) == A3.A01(this.A05.A0A)) {
                                        this.A05 = this.A05.A04(flA0L, this.A05.A0A, contentPositionUs);
                                        if (z) {
                                            this.A0I.A04(2);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                throw new RuntimeException();
                            }
                            long jA02 = A02(flA0L, jA5b);
                            z |= jLongValue != jA02;
                            jLongValue = jA02;
                        } else {
                            A0N(4);
                            A0o(false, true, false);
                        }
                    } catch (Throwable th) {
                        th = th;
                        this.A05 = this.A05.A04(flA0L, jLongValue, contentPositionUs);
                        if (z) {
                            this.A0I.A04(2);
                        }
                        throw th;
                    }
                } else {
                    this.A04 = ai;
                }
                this.A05 = this.A05.A04(flA0L, jLongValue, contentPositionUs);
                if (z) {
                    this.A0I.A04(2);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void A0V(@Nullable AP ap) throws A9 {
        AP apA0G = this.A0K.A0G();
        if (apA0G == null || ap == apA0G) {
            return;
        }
        int i = 0;
        boolean[] zArr = new boolean[this.A0T.length];
        int i2 = 0;
        while (true) {
            InterfaceC1018Wn[] interfaceC1018WnArr = this.A0T;
            if (i2 >= interfaceC1018WnArr.length) {
                break;
            }
            InterfaceC1018Wn interfaceC1018Wn = interfaceC1018WnArr[i2];
            zArr[i2] = interfaceC1018Wn.A7Q() != 0;
            if (apA0G.A04.A00(i2)) {
                i++;
            }
            if (zArr[i2] && (!apA0G.A04.A00(i2) || (interfaceC1018Wn.A8G() && interfaceC1018Wn.A7V() == ap.A0A[i2]))) {
                A0b(interfaceC1018Wn);
            }
            i2++;
        }
        AT at = this.A05;
        if (A0W[6].charAt(23) == 'j') {
            throw new RuntimeException();
        }
        String[] strArr = A0W;
        strArr[0] = "YeyTuc4hJN2cviDoFTSuVw";
        strArr[7] = "y3cCzPpceybwtUTWhAu8hu";
        this.A05 = at.A05(apA0G.A03, apA0G.A04);
        A0p(zArr, i);
    }

    private void A0W(AU au) {
        this.A0G.AET(au);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0X(C0466Af c0466Af) throws A9 {
        if (c0466Af.A0D()) {
            return;
        }
        try {
            c0466Af.A04().A7q(c0466Af.A00(), c0466Af.A09());
        } finally {
            c0466Af.A0A(true);
        }
    }

    private void A0Y(C0466Af c0466Af) throws A9 {
        if (c0466Af.A02() == C.TIME_UNSET) {
            A0Z(c0466Af);
            return;
        }
        if (this.A07 == null || this.A01 > 0) {
            this.A0R.add(new AG(c0466Af));
            return;
        }
        AG ag = new AG(c0466Af);
        if (A0r(ag)) {
            ArrayList<AG> arrayList = this.A0R;
            String[] strArr = A0W;
            if (strArr[0].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0W[6] = "bdowkwDe22b4JBVUMCxt2Emm6YTTpUJh";
            arrayList.add(ag);
            Collections.sort(this.A0R);
            return;
        }
        c0466Af.A0A(false);
    }

    private void A0Z(C0466Af c0466Af) throws A9 {
        if (c0466Af.A03().getLooper() == this.A0Q.A6q()) {
            A0X(c0466Af);
            if (this.A05.A00 == 3 || this.A05.A00 == 2) {
                this.A0Q.AEF(2);
                return;
            }
            return;
        }
        this.A0Q.A9b(15, c0466Af).sendToTarget();
    }

    private void A0a(C0466Af c0466Af) {
        c0466Af.A03().post(new AE(this, c0466Af));
    }

    private void A0b(InterfaceC1018Wn interfaceC1018Wn) throws A9 {
        this.A0G.A08(interfaceC1018Wn);
        A0c(interfaceC1018Wn);
        interfaceC1018Wn.A4l();
    }

    private void A0c(InterfaceC1018Wn interfaceC1018Wn) throws A9 {
        if (interfaceC1018Wn.A7Q() == 2) {
            interfaceC1018Wn.stop();
        }
    }

    private void A0d(C0471Ak c0471Ak) {
        this.A06 = c0471Ak;
    }

    private void A0e(V3 v3) {
        if (!this.A0K.A0T(v3)) {
            return;
        }
        this.A0K.A0M(this.A03);
        A09();
    }

    private void A0f(V3 v3) throws A9 {
        if (!this.A0K.A0T(v3)) {
            return;
        }
        AP apA0F = this.A0K.A0F();
        apA0F.A0E(this.A0G.A78().A01);
        A0i(apA0F.A03, apA0F.A04);
        if (!this.A0K.A0P()) {
            A0P(this.A0K.A0C().A02.A03);
            A0V(null);
        }
        A09();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0586Fj
    /* JADX INFO: renamed from: A0g, reason: merged with bridge method [inline-methods] */
    public final void AAD(V3 v3) {
        this.A0Q.A9b(10, v3).sendToTarget();
    }

    private void A0h(FN fn, boolean z, boolean z2) {
        this.A01++;
        A0o(true, z, z2);
        this.A0J.onPrepared();
        this.A07 = fn;
        A0N(2);
        fn.AD1(this.A0H, true, this);
        this.A0Q.AEF(2);
    }

    private void A0i(TrackGroupArray trackGroupArray, HH hh) {
        this.A0J.ACI(this.A0T, trackGroupArray, hh.A01);
    }

    private void A0j(boolean z) throws A9 {
        FL fl = this.A0K.A0G().A02.A04;
        long jA03 = A03(fl, this.A05.A0A, true);
        long newPositionUs = this.A05.A0A;
        if (jA03 != newPositionUs) {
            AT at = this.A05;
            this.A05 = at.A04(fl, jA03, at.A01);
            if (z) {
                this.A0I.A04(4);
            }
        }
    }

    private void A0k(boolean z) {
        if (this.A05.A08 != z) {
            this.A05 = this.A05.A06(z);
        }
    }

    private void A0l(boolean z) throws A9 {
        this.A09 = false;
        this.A08 = z;
        if (!z) {
            A0H();
            A0J();
        } else {
            if (this.A05.A00 == 3) {
                A0G();
                if (A0W[4].length() == 29) {
                    throw new RuntimeException();
                }
                A0W[6] = "X2QfJ1e23pCpGilE5nvaFXYxLnWx3Vax";
                this.A0Q.AEF(2);
                return;
            }
            if (this.A05.A00 != 2) {
                return;
            }
            this.A0Q.AEF(2);
        }
    }

    private void A0m(boolean z) throws A9 {
        this.A0B = z;
        if (!this.A0K.A0V(z)) {
            A0j(true);
        }
    }

    private void A0n(boolean z, boolean z2) {
        A0o(true, z, z);
        this.A0I.A03(this.A01 + (z2 ? 1 : 0));
        this.A01 = 0;
        this.A0J.ACB();
        A0N(1);
    }

    private void A0o(boolean z, boolean z2, boolean z3) {
        Object obj;
        long j;
        TrackGroupArray trackGroupArray;
        HH hh;
        FN fn;
        this.A0Q.ADc(2);
        this.A09 = false;
        this.A0G.A06();
        this.A03 = 0L;
        for (InterfaceC1018Wn renderer : this.A0C) {
            try {
                A0b(renderer);
            } catch (A9 | RuntimeException e) {
                Log.e(A06(0, 21, 15), A06(TsExtractor.TS_STREAM_TYPE_DTS, 12, 123), e);
            }
        }
        this.A0C = new InterfaceC1018Wn[0];
        AR ar = this.A0K;
        String[] strArr = A0W;
        if (strArr[1].charAt(27) == strArr[2].charAt(27)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0W;
        strArr2[0] = "2WNzaDjkqcOaPFAy0QOPwI";
        strArr2[7] = "unAKX8spYNQMyMddShLfR5";
        ar.A0O(!z2);
        A0k(false);
        if (z2) {
            this.A04 = null;
        }
        if (z3) {
            this.A0K.A0N(AbstractC0474Ao.A01);
            for (AG ag : this.A0R) {
                if (A0W[5].length() != 18) {
                    throw new RuntimeException();
                }
                A0W[6] = "oYGfQB8mGDj6jmVX6XAe4nZE0DoRm7Og";
                ag.A03.A0A(false);
            }
            this.A0R.clear();
            this.A00 = 0;
        }
        AbstractC0474Ao abstractC0474Ao = z3 ? AbstractC0474Ao.A01 : this.A05.A03;
        if (z3) {
            obj = null;
        } else {
            obj = this.A05.A07;
        }
        FL fl = z2 ? new FL(A00()) : this.A05.A04;
        long j2 = C.TIME_UNSET;
        if (z2) {
            j = -9223372036854775807L;
        } else {
            j = this.A05.A0A;
        }
        if (!z2) {
            j2 = this.A05.A01;
        }
        int i = this.A05.A00;
        if (z3) {
            trackGroupArray = TrackGroupArray.A04;
        } else {
            AT at = this.A05;
            if (A0W[5].length() != 18) {
                trackGroupArray = at.A05;
            } else {
                String[] strArr3 = A0W;
                strArr3[1] = "udHBd6VluCWpjwypGpbQkm44C5lEXr7W";
                strArr3[2] = "ikIjUWR3chEMULYYaopllYxVSgtPleKx";
                trackGroupArray = at.A05;
            }
        }
        if (z3) {
            hh = this.A0O;
        } else {
            hh = this.A05.A06;
        }
        this.A05 = new AT(abstractC0474Ao, obj, fl, j, j2, i, false, trackGroupArray, hh);
        if (z && (fn = this.A07) != null) {
            fn.ADZ(this);
            this.A07 = null;
        }
    }

    private void A0p(boolean[] zArr, int i) throws A9 {
        this.A0C = new InterfaceC1018Wn[i];
        int enabledRendererCount = 0;
        AP apA0G = this.A0K.A0G();
        for (int i2 = 0; i2 < this.A0T.length; i2++) {
            if (apA0G.A04.A00(i2)) {
                A0O(i2, zArr[i2], enabledRendererCount);
                enabledRendererCount++;
            }
        }
    }

    private boolean A0q() {
        AP apA0G = this.A0K.A0G();
        long j = apA0G.A02.A01;
        return j == C.TIME_UNSET || this.A05.A0A < j || (apA0G.A01 != null && (apA0G.A01.A06 || apA0G.A01.A02.A04.A01()));
    }

    private boolean A0r(AG ag) {
        if (ag.A02 == null) {
            Pair<Integer, Long> pairA04 = A04(new AI(ag.A03.A08(), ag.A03.A01(), A3.A00(ag.A03.A02())), false);
            if (pairA04 == null) {
                return false;
            }
            ag.A01(((Integer) pairA04.first).intValue(), ((Long) pairA04.second).longValue(), this.A05.A03.A0A(((Integer) pairA04.first).intValue(), this.A0L, true).A03);
        } else {
            int iA04 = this.A05.A03.A04(ag.A02);
            if (iA04 == -1) {
                return false;
            }
            ag.A00 = iA04;
        }
        return true;
    }

    private boolean A0s(InterfaceC1018Wn interfaceC1018Wn) {
        AP apA0H = this.A0K.A0H();
        return apA0H.A01 != null && apA0H.A01.A06 && interfaceC1018Wn.A7w();
    }

    private boolean A0t(FL fl, long j, AP ap) {
        if (fl.equals(ap.A02.A04) && ap.A06) {
            this.A05.A03.A09(ap.A02.A04.A02, this.A0L);
            int iA04 = this.A0L.A04(j);
            if (iA04 == -1 || this.A0L.A09(iA04) == ap.A02.A02) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a A[PHI: r3
      0x006a: PHI (r3v2 long) = (r3v1 long), (r3v4 long) binds: [B:25:0x009e, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    private boolean A0u(boolean z) {
        long jA0C;
        AO ao;
        long bufferedPositionUs;
        if (this.A0C.length == 0) {
            return A0q();
        }
        String[] strArr = A0W;
        if (strArr[0].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0W;
        strArr2[0] = "XitCw2lYTMNoWfZ3MNfhmS";
        strArr2[7] = "pjSmPGutCkFid20LDJR8Tk";
        if (!z) {
            return false;
        }
        if (!this.A05.A08) {
            return true;
        }
        AP apA0F = this.A0K.A0F();
        String[] strArr3 = A0W;
        if (strArr3[1].charAt(27) != strArr3[2].charAt(27)) {
            A0W[5] = "c9QtbAseiMx42ehTAZ";
            jA0C = apA0F.A0C(!apA0F.A02.A05);
            if (jA0C != Long.MIN_VALUE) {
                ao = this.A0J;
                bufferedPositionUs = this.A03;
                if (ao.AEc(jA0C - apA0F.A08(bufferedPositionUs), this.A0G.A78().A01, this.A09)) {
                    return false;
                }
            }
        } else {
            String[] strArr4 = A0W;
            strArr4[1] = "5BPuibQqZ5NKjWZyuTION1z1lHkA3o6b";
            strArr4[2] = "lue4BzZmQF8ChJf2GK4Pk4NwU097v1o6";
            jA0C = apA0F.A0C(!apA0F.A02.A05);
            if (jA0C != Long.MIN_VALUE) {
                ao = this.A0J;
                bufferedPositionUs = this.A03;
                if (ao.AEc(jA0C - apA0F.A08(bufferedPositionUs), this.A0G.A78().A01, this.A09)) {
                    return false;
                }
            }
        }
        return true;
    }

    @NonNull
    public static Format[] A0v(HD hd) {
        int length = hd != null ? hd.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = hd.A6d(i);
            if (A0W[3].charAt(0) == 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A0W;
            strArr[1] = "cHoAaTwhCyKnC5gIlgOheFkD17ImOLE4";
            strArr[2] = "NdVO49IoL7wvUQC4on3mokgCd3AJvc50";
        }
        return formatArr;
    }

    public final Looper A0w() {
        return this.A0F.getLooper();
    }

    public final synchronized void A0x() {
        if (this.A0A) {
            return;
        }
        this.A0Q.AEF(7);
        boolean z = false;
        while (!this.A0A) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        if (A0W[3].charAt(0) == 'c') {
            throw new RuntimeException();
        }
        A0W[5] = "ci8xVCbgf6WZorAiSg";
    }

    public final void A0y(AbstractC0474Ao abstractC0474Ao, int i, long j) {
        this.A0Q.A9b(3, new AI(abstractC0474Ao, i, j)).sendToTarget();
    }

    public final void A0z(FN fn, boolean z, boolean z2) {
        this.A0Q.A9a(0, z ? 1 : 0, z2 ? 1 : 0, fn).sendToTarget();
    }

    public final void A10(boolean z) {
        this.A0Q.A9Z(1, z ? 1 : 0, 0).sendToTarget();
    }

    public final void A11(boolean z) {
        this.A0Q.A9Z(6, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.A6
    public final void ABZ(AU au) {
        this.A0E.obtainMessage(1, au).sendToTarget();
        A0L(au.A01);
    }

    @Override // com.facebook.ads.redexgen.X.V4
    public final void ABh(V3 v3) {
        this.A0Q.A9b(9, v3).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.FM
    public final void AC6(FN fn, AbstractC0474Ao abstractC0474Ao, Object obj) {
        this.A0Q.A9b(8, new AF(fn, abstractC0474Ao, obj)).sendToTarget();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0464Ad
    public final synchronized void AEH(C0466Af c0466Af) {
        if (this.A0A) {
            Log.w(A06(0, 21, 15), A06(50, 37, 50));
            c0466Af.A0A(false);
        } else {
            this.A0Q.A9b(14, c0466Af).sendToTarget();
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        String strA06 = A06(0, 21, 15);
        try {
            switch (message.what) {
                case 0:
                    A0h((FN) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    A0l(message.arg1 != 0);
                    break;
                case 2:
                    A07();
                    break;
                case 3:
                    A0T((AI) message.obj);
                    break;
                case 4:
                    A0W((AU) message.obj);
                    break;
                case 5:
                    A0d((C0471Ak) message.obj);
                    break;
                case 6:
                    A0n(message.arg1 != 0, true);
                    break;
                case 7:
                    A0D();
                    return true;
                case 8:
                    A0S((AF) message.obj);
                    break;
                case 9:
                    A0f((V3) message.obj);
                    break;
                case 10:
                    A0e((V3) message.obj);
                    break;
                case 11:
                    A0E();
                    break;
                case 12:
                    A0M(message.arg1);
                    break;
                case 13:
                    A0m(message.arg1 != 0);
                    break;
                case 14:
                    A0Y((C0466Af) message.obj);
                    break;
                case 15:
                    A0a((C0466Af) message.obj);
                    break;
                default:
                    return false;
            }
            A0A();
        } catch (A9 e) {
            Log.e(strA06, A06(110, 15, 0), e);
            A0n(false, false);
            this.A0E.obtainMessage(2, e).sendToTarget();
            A0A();
        } catch (IOException e2) {
            Log.e(strA06, A06(125, 13, 87), e2);
            A0n(false, false);
            this.A0E.obtainMessage(2, A9.A00(e2)).sendToTarget();
            A0A();
        } catch (RuntimeException e3) {
            Log.e(strA06, A06(87, 23, 108), e3);
            A0n(false, false);
            this.A0E.obtainMessage(2, A9.A02(e3)).sendToTarget();
            if (A0W[6].charAt(23) == 'j') {
                throw new RuntimeException();
            }
            A0W[5] = "BLVAUEtDSJNWXrvjpr";
            A0A();
        }
        return true;
    }
}
