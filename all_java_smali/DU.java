package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.source.TrackGroupArray;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.ironsource.sdk.analytics.omid.OMIDManager;
import com.ironsource.sdk.constants.Events;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class DU implements InterfaceC1019Wo {
    public static byte[] A0M;
    public static String[] A0N = {"FdQu0fmyjo2y", "53g7H5tUmq98heWq", "c", "OWB4F6Jbct6Ly4JY", "NHyc4CVBcI41", "VuRuzyUBfoaB1KqcrIY9ro", InneractiveMediationDefs.GENDER_MALE, "Ea4pNsdJDJP"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;

    @Nullable
    public A9 A05;
    public AT A06;
    public AU A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Handler A0C;
    public final Handler A0D;
    public final DT A0E;
    public final C0472Am A0F;
    public final C0473An A0G;
    public final HG A0H;
    public final HH A0I;
    public final ArrayDeque<AD> A0J;
    public final CopyOnWriteArraySet<AX> A0K;
    public final InterfaceC1018Wn[] A0L;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0M, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0N[7].length() == 1) {
                throw new RuntimeException();
            }
            A0N[7] = "NVWBbKH";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 75);
            i4++;
        }
    }

    public static void A03() {
        A0M = new byte[]{108, Ascii.ETB, 126, 67, 84, 107, 87, 90, 66, 94, 73, 114, 86, 75, 87, SignedBytes.MAX_POWER_OF_TWO, 125, 106, 85, 105, 100, 124, 96, 119, 73, 108, 103, 42, 55, 43, 61, 43, 49, 54, 17, Ascii.SYN, Ascii.VT, 95, Ascii.ESC, 44, 37, 44, 40, 58, 44, 105, SignedBytes.MAX_POWER_OF_TWO, 72, 53, 78, 50, 36, 36, 42, Ascii.NAK, 46, 97, 40, 38, 47, 46, 51, 36, 37, 97, 35, 36, 34, 32, 52, 50, 36, 97, 32, 47, 97, 32, 37, 97, 40, 50, 97, 49, 45, 32, 56, 40, 47, 38};
    }

    static {
        A03();
    }

    @SuppressLint({"HandlerLeak"})
    public DU(InterfaceC1018Wn[] interfaceC1018WnArr, HG hg, AO ao, I9 i9) {
        Log.i(A02(2, 13, 112), A02(33, 5, 52) + Integer.toHexString(System.identityHashCode(this)) + A02(0, 2, 7) + A02(15, 18, 78) + A02(47, 3, 94) + C0664Il.A04 + A02(46, 1, 86));
        I6.A04(interfaceC1018WnArr.length > 0);
        this.A0L = (InterfaceC1018Wn[]) I6.A01(interfaceC1018WnArr);
        this.A0H = (HG) I6.A01(hg);
        this.A0A = false;
        this.A03 = 0;
        this.A0B = false;
        this.A0K = new CopyOnWriteArraySet<>();
        this.A0I = new HH(new C0469Ai[interfaceC1018WnArr.length], new HD[interfaceC1018WnArr.length], null);
        this.A0G = new C0473An();
        this.A0F = new C0472Am();
        this.A07 = AU.A04;
        this.A0C = new AC(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.A06 = new AT(AbstractC0474Ao.A01, 0L, TrackGroupArray.A04, this.A0I);
        this.A0J = new ArrayDeque<>();
        this.A0E = new DT(interfaceC1018WnArr, hg, this.A0I, ao, this.A0A, this.A03, this.A0B, this.A0C, this, i9);
        this.A0D = new Handler(this.A0E.A0w());
    }

    private long A00(long j) {
        long jA01 = A3.A01(j);
        if (!this.A06.A04.A01()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            return jA01 + this.A0F.A08();
        }
        return jA01;
    }

    private AT A01(boolean z, boolean z2, int i) {
        if (z) {
            this.A01 = 0;
            this.A00 = 0;
            this.A04 = 0L;
        } else {
            this.A01 = A6E();
            this.A00 = A07();
            this.A04 = A6B();
        }
        AT at = new AT(z2 ? AbstractC0474Ao.A01 : this.A06.A03, z2 ? null : this.A06.A07, this.A06.A04, this.A06.A02, this.A06.A01, i, false, z2 ? TrackGroupArray.A04 : this.A06.A05, z2 ? this.A0I : this.A06.A06);
        String[] strArr = A0N;
        if (strArr[6].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        A0N[7] = "Xqr2ExcYOBi8j1Q";
        return at;
    }

    private void A04(AT at, int i, boolean z, int timelineChangeReason) {
        int i2;
        AT atA04 = at;
        this.A02 -= i;
        if (this.A02 == 0) {
            if (atA04.A02 == C.TIME_UNSET) {
                atA04 = atA04.A04(atA04.A04, 0L, atA04.A01);
            }
            if (!this.A06.A03.A0E() || this.A08) {
                AbstractC0474Ao abstractC0474Ao = atA04.A03;
                String[] strArr = A0N;
                if (strArr[1].length() == strArr[3].length()) {
                    A0N[7] = "oGDG41JiAsT7PCq0";
                    if (abstractC0474Ao.A0E()) {
                        this.A00 = 0;
                        this.A01 = 0;
                        String[] strArr2 = A0N;
                        if (strArr2[6].length() == strArr2[2].length()) {
                            String[] strArr3 = A0N;
                            strArr3[1] = "vrOcQin3pszluGLq";
                            strArr3[3] = "REI4M31lEJcbEC2a";
                            this.A04 = 0L;
                        }
                    }
                }
                throw new RuntimeException();
            }
            if (this.A08) {
                i2 = 0;
            } else {
                i2 = 2;
            }
            boolean z2 = this.A09;
            this.A08 = false;
            this.A09 = false;
            A05(atA04, z, timelineChangeReason, i2, z2, false);
        }
    }

    private void A05(AT at, boolean z, int i, int i2, boolean z2, boolean z3) {
        boolean z4 = !this.A0J.isEmpty();
        this.A0J.addLast(new AD(at, this.A06, this.A0K, this.A0H, z, i, i2, z2, this.A0A, z3));
        this.A06 = at;
        if (z4) {
            return;
        }
        while (!this.A0J.isEmpty()) {
            this.A0J.peekFirst().A00();
            this.A0J.removeFirst();
        }
    }

    private boolean A06() {
        return this.A06.A03.A0E() || this.A02 > 0;
    }

    public final int A07() {
        if (A06()) {
            return this.A00;
        }
        return this.A06.A04.A02;
    }

    public final void A08(int i) {
        A09(i, C.TIME_UNSET);
    }

    public final void A09(int i, long j) {
        long jA00;
        AbstractC0474Ao abstractC0474Ao = this.A06.A03;
        if (i >= 0) {
            boolean zA0E = abstractC0474Ao.A0E();
            if (A0N[5].length() == 22) {
                String[] strArr = A0N;
                strArr[6] = "k";
                strArr[2] = "F";
                if (zA0E || i < abstractC0474Ao.A01()) {
                    this.A09 = true;
                    this.A02++;
                    boolean zA0B = A0B();
                    if (A0N[7].length() != 1) {
                        String[] strArr2 = A0N;
                        strArr2[1] = "iOLxdGxzjtj8VTTv";
                        strArr2[3] = "k2rTYfByBhCiNj1b";
                        if (zA0B) {
                            String strA02 = A02(2, 13, 112);
                            String[] strArr3 = A0N;
                            if (strArr3[4].length() == strArr3[0].length()) {
                                A0N[7] = "fs0FIhTd6T569fWM98lB5KOUS";
                                Log.w(strA02, A02(50, 39, 10));
                                this.A0C.obtainMessage(0, 1, -1, this.A06).sendToTarget();
                                return;
                            }
                        } else {
                            this.A01 = i;
                            if (abstractC0474Ao.A0E()) {
                                if (A0N[7].length() == 1) {
                                    throw new RuntimeException();
                                }
                                A0N[5] = "dOqGbPzaS7jKfyvdUFqkQf";
                                this.A04 = j == C.TIME_UNSET ? 0L : j;
                                this.A00 = 0;
                            } else {
                                if (j == C.TIME_UNSET) {
                                    jA00 = abstractC0474Ao.A0B(i, this.A0G).A01();
                                } else {
                                    jA00 = A3.A00(j);
                                }
                                Pair<Integer, Long> pairA07 = abstractC0474Ao.A07(this.A0G, this.A0F, i, jA00);
                                this.A04 = A3.A01(jA00);
                                this.A00 = ((Integer) pairA07.first).intValue();
                            }
                            this.A0E.A0y(abstractC0474Ao, i, A3.A00(j));
                            for (AX ax : this.A0K) {
                                String[] strArr4 = A0N;
                                if (strArr4[4].length() != strArr4[0].length()) {
                                    throw new RuntimeException();
                                }
                                String[] strArr5 = A0N;
                                strArr5[1] = "l5NWk5x9vooO50uu";
                                strArr5[3] = "FcAzQ8glamB386Jq";
                                ax.ABf(1);
                            }
                            return;
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        throw new AN(abstractC0474Ao, i, j);
    }

    public final void A0A(Message message) {
        int i = message.what;
        if (i == 0) {
            A04((AT) message.obj, message.arg1, message.arg2 != -1, message.arg2);
            return;
        }
        if (i != 1) {
            String[] strArr = A0N;
            if (strArr[4].length() == strArr[0].length()) {
                A0N[5] = "7KT5lT3IIkvardi0cOE285";
                if (i == 2) {
                    A9 a9 = (A9) message.obj;
                    this.A05 = a9;
                    Iterator<AX> it = this.A0K.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        String[] strArr2 = A0N;
                        if (strArr2[4].length() != strArr2[0].length()) {
                            throw new RuntimeException();
                        }
                        A0N[7] = "lr70Wm3MPuK1";
                        if (zHasNext) {
                            it.next().ABb(a9);
                        } else {
                            return;
                        }
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        } else {
            AU au = (AU) message.obj;
            if (!this.A07.equals(au)) {
                this.A07 = au;
                CopyOnWriteArraySet<AX> copyOnWriteArraySet = this.A0K;
                String[] strArr3 = A0N;
                if (strArr3[6].length() == strArr3[2].length()) {
                    String[] strArr4 = A0N;
                    strArr4[1] = "XPkhdR3hZ8JGZkbg";
                    strArr4[3] = "HitM1md97HqEAHyx";
                    Iterator<AX> it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        it2.next().ABZ(au);
                    }
                    return;
                }
            } else {
                return;
            }
        }
        throw new RuntimeException();
    }

    public final boolean A0B() {
        return !A06() && this.A06.A04.A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void A3D(AX ax) {
        this.A0K.add(ax);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1019Wo
    public final C0466Af A4J(InterfaceC0465Ae interfaceC0465Ae) {
        return new C0466Af(this.A0E, interfaceC0465Ae, this.A06.A03, A6E(), this.A0D);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A5o() {
        long jA5p = A5p();
        long jA6N = A6N();
        if (jA5p != C.TIME_UNSET) {
            String[] strArr = A0N;
            if (strArr[6].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0N;
            strArr2[6] = OMIDManager.OMID_PARTNER_VERSION;
            strArr2[2] = Events.ORIGIN_NATIVE;
            if (jA6N != C.TIME_UNSET) {
                String[] strArr3 = A0N;
                if (strArr3[4].length() != strArr3[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A0N;
                strArr4[6] = "w";
                strArr4[2] = "D";
                if (jA6N == 0) {
                    return 100;
                }
                return C0664Il.A06((int) ((100 * jA5p) / jA6N), 0, 100);
            }
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A5p() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A09);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A66() {
        if (A0B()) {
            this.A06.A03.A09(this.A06.A04.A02, this.A0F);
            return this.A0F.A08() + A3.A01(this.A06.A01);
        }
        return A6B();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A68() {
        if (A0B()) {
            return this.A06.A04.A00;
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A69() {
        if (A0B()) {
            return this.A06.A04.A01;
        }
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A6B() {
        if (A06()) {
            return this.A04;
        }
        return A00(this.A06.A0A);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final AbstractC0474Ao A6D() {
        return this.A06.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final int A6E() {
        if (A06()) {
            return this.A01;
        }
        return this.A06.A03.A09(this.A06.A04.A02, this.A0F).A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final long A6N() {
        AbstractC0474Ao abstractC0474Ao = this.A06.A03;
        if (abstractC0474Ao.A0E()) {
            return C.TIME_UNSET;
        }
        if (A0B()) {
            FL fl = this.A06.A04;
            abstractC0474Ao.A09(fl.A02, this.A0F);
            return A3.A01(this.A0F.A0A(fl.A00, fl.A01));
        }
        return abstractC0474Ao.A0B(A6E(), this.A0G).A02();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final boolean A77() {
        return this.A0A;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1019Wo
    public final void ACz(FN fn, boolean z, boolean z2) {
        this.A05 = null;
        AT atA01 = A01(z, z2, 2);
        this.A08 = true;
        this.A02++;
        this.A0E.A0z(fn, z, z2);
        A05(atA01, false, 4, 1, false, false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void ADS() {
        StringBuilder sb = new StringBuilder();
        sb.append(A02(38, 8, 2));
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(A02(0, 2, 7));
        sb.append(A02(15, 18, 78));
        String strA02 = A02(47, 3, 94);
        sb.append(strA02);
        sb.append(C0664Il.A04);
        sb.append(strA02);
        sb.append(AJ.A00());
        sb.append(A02(46, 1, 86));
        Log.i(A02(2, 13, 112), sb.toString());
        this.A0E.A0x();
        this.A0C.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEB(long j) {
        A09(A6E(), j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEC() {
        A08(A6E());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AES(boolean z) {
        if (this.A0A != z) {
            this.A0A = z;
            this.A0E.A10(z);
            A05(this.A06, false, 4, 1, false, true);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0463Ac
    public final void AEs(boolean z) {
        if (z) {
            this.A05 = null;
        }
        AT atA01 = A01(z, z, 1);
        this.A02++;
        this.A0E.A11(z);
        A05(atA01, false, 4, 1, false, false);
    }
}
