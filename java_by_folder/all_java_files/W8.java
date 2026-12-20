package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class W8 implements CP {
    public static byte[] A0E;
    public static String[] A0F = {"ydp2W5xsf3wxxmCItZRtLRLpaCcQN61V", "ZzeQ67WJ6", "MfxT7BiZm", "QAZkmCdKFAHfN7ilsO4NsWCm7AIOdsAB", "uXA2W", "sq6CLgUZZ", "GhmTF3RrY3ydpwpSZCJZy8aIHeXkOr61", "710SvX7FP4z"};
    public static final CS A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public CR A04;
    public InterfaceC0512Cb A05;
    public W9 A06;
    public Metadata A07;
    public final int A08;
    public final long A09;
    public final CT A0A;
    public final CU A0B;
    public final CV A0C;
    public final IV A0D;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0E = new byte[]{117, 82, 90, 83, 97, 87, 83, SignedBytes.MAX_POWER_OF_TWO, 81, 90, 87, 86, Ascii.DC2, 70, 93, 93, Ascii.DC2, 95, 83, 92, 75, Ascii.DC2, 80, 75, 70, 87, 65, Ascii.FS, 0, Ascii.DC4, 4, Ascii.US, Ascii.VT, 58, 61, 52};
    }

    static {
        A05();
        A0G = new WA();
        A0J = C0664Il.A08(A04(32, 4, 79));
        A0H = C0664Il.A08(A04(0, 4, 32));
        A0I = C0664Il.A08(A04(28, 4, 74));
    }

    public W8() {
        this(0);
    }

    public W8(int i) {
        this(i, C.TIME_UNSET);
    }

    public W8(int i, long j) {
        this.A08 = i;
        this.A09 = j;
        this.A0D = new IV(10);
        this.A0C = new CV();
        this.A0A = new CT();
        this.A02 = C.TIME_UNSET;
        this.A0B = new CU();
    }

    private int A00(CQ cq) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            cq.ADr();
            String[] strArr = A0F;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[0] = "k6Z5PTGWNQqxWVGEWp2g14fMjsllqw2H";
            strArr2[6] = "hJNgcdrxKvM79jF48EqDHnrsGOClnbxU";
            if (!cq.ACq(this.A0D.A00, 0, 4, true)) {
                return -1;
            }
            this.A0D.A0Y(0);
            int iA08 = this.A0D.A08();
            if (!A06(iA08, this.A01) || CV.A00(iA08) == -1) {
                cq.AEh(1);
                this.A01 = 0;
                return 0;
            }
            CV.A04(iA08, this.A0C);
            if (this.A02 == C.TIME_UNSET) {
                this.A02 = this.A06.A7X(cq.A79());
                if (this.A09 != C.TIME_UNSET) {
                    this.A02 += this.A09 - this.A06.A7X(0L);
                }
            }
            this.A00 = this.A0C.A02;
        }
        int iAE3 = this.A05.AE3(cq, this.A00, true);
        if (iAE3 == -1) {
            return -1;
        }
        this.A00 -= iAE3;
        if (this.A00 > 0) {
            return 0;
        }
        this.A05.AE5(this.A02 + ((this.A03 * 1000000) / ((long) this.A0C.A03)), 1, this.A0C.A02, 0, null);
        this.A03 += (long) this.A0C.A04;
        this.A00 = 0;
        return 0;
    }

    public static int A01(IV iv, int i) {
        if (iv.A07() >= i + 4) {
            iv.A0Y(i);
            int iA08 = iv.A08();
            if (iA08 == A0J || iA08 == A0H) {
                return iA08;
            }
        }
        if (iv.A07() >= 40) {
            iv.A0Y(36);
            int iA09 = iv.A08();
            int i2 = A0I;
            if (iA09 == i2) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    private W9 A02(CQ cq) throws InterruptedException, IOException {
        cq.ACp(this.A0D.A00, 0, 4);
        this.A0D.A0Y(0);
        CV.A04(this.A0D.A08(), this.A0C);
        return new D6(cq.A6p(), cq.A79(), this.A0C);
    }

    private W9 A03(CQ cq) throws InterruptedException, IOException {
        IV iv = new IV(this.A0C.A02);
        cq.ACp(iv.A00, 0, this.A0C.A02);
        int i = 21;
        if ((this.A0C.A05 & 1) != 0) {
            if (this.A0C.A01 != 1) {
                i = 36;
            }
        } else {
            int seekHeader = this.A0C.A01;
            if (seekHeader == 1) {
                i = 13;
            }
        }
        int iA01 = A01(iv, i);
        int seekHeader2 = A0J;
        if (iA01 != seekHeader2) {
            int seekHeader3 = A0H;
            if (iA01 != seekHeader3) {
                int seekHeader4 = A0I;
                if (iA01 == seekHeader4) {
                    D4 d4A00 = D4.A00(cq.A6p(), cq.A79(), this.A0C, iv);
                    cq.AEh(this.A0C.A02);
                    return d4A00;
                }
                cq.ADr();
                return null;
            }
        }
        D0 d0A01 = D0.A01(cq.A6p(), cq.A79(), this.A0C, iv);
        if (d0A01 != null && !this.A0A.A03()) {
            cq.ADr();
            int seekHeader5 = i + 141;
            cq.A3J(seekHeader5);
            cq.ACp(this.A0D.A00, 0, 3);
            this.A0D.A0Y(0);
            CT ct = this.A0A;
            int seekHeader6 = this.A0D.A0G();
            ct.A04(seekHeader6);
        }
        int seekHeader7 = this.A0C.A02;
        cq.AEh(seekHeader7);
        if (d0A01 == null || d0A01.A8Y()) {
            return d0A01;
        }
        int seekHeader8 = A0H;
        if (iA01 == seekHeader8) {
            return A02(cq);
        }
        return d0A01;
    }

    public static boolean A06(int i, long j) {
        return ((long) ((-128000) & i)) == ((-128000) & j);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x004b A[EDGE_INSN: B:68:0x004b->B:23:0x004b BREAK  A[LOOP:0: B:18:0x003d->B:69:0x003d], SYNTHETIC] */
    private boolean A07(CQ cq, boolean z) throws InterruptedException, IOException {
        int iA00;
        String[] strArr;
        int i;
        int searchedBytes = 0;
        int searchLimitBytes = 0;
        int headerData = 0;
        int searchedBytes2 = 0;
        int i2 = z ? 16384 : 131072;
        cq.ADr();
        if (cq.A79() == 0) {
            this.A07 = this.A0B.A00(cq, (this.A08 & 2) != 0 ? CT.A04 : null);
            Metadata metadata = this.A07;
            if (metadata != null) {
                this.A0A.A05(metadata);
            }
            headerData = (int) cq.A74();
            if (!z) {
                cq.AEh(headerData);
            }
        }
        while (true) {
            if (!cq.ACq(this.A0D.A00, 0, 4, searchedBytes > 0)) {
                break;
            }
            this.A0D.A0Y(0);
            int iA08 = this.A0D.A08();
            if (searchLimitBytes != 0) {
                boolean zA06 = A06(iA08, searchLimitBytes);
                String[] strArr2 = A0F;
                if (strArr2[2].length() == strArr2[5].length()) {
                    String[] strArr3 = A0F;
                    strArr3[2] = "nssPeb4tx";
                    strArr3[5] = "z93zYtEja";
                    if (zA06) {
                        iA00 = CV.A00(iA08);
                        if (iA00 != -1) {
                            searchedBytes++;
                            if (searchedBytes == 1) {
                                CV.A04(iA08, this.A0C);
                                strArr = A0F;
                                if (strArr[1].length() == strArr[4].length()) {
                                    String[] strArr4 = A0F;
                                    strArr4[0] = "7zrNMK9WlizC5ZgtVSnCLN45BdGxm2zl";
                                    strArr4[6] = "9rqhFN3Qk74SkJ0Nh6RYQs7QnFKhXl33";
                                    searchLimitBytes = iA08;
                                }
                            } else if (searchedBytes == 4) {
                                break;
                            }
                            cq.A3J(iA00 - 4);
                        }
                    }
                    i = searchedBytes2 + 1;
                    if (searchedBytes2 == i2) {
                        if (z) {
                            return false;
                        }
                        throw new AS(A04(4, 24, 46));
                    }
                    searchedBytes = 0;
                    searchLimitBytes = 0;
                    if (z) {
                        cq.ADr();
                        cq.A3J(headerData + i);
                    } else {
                        cq.AEh(1);
                    }
                    searchedBytes2 = i;
                }
                throw new RuntimeException();
            }
            iA00 = CV.A00(iA08);
            if (iA00 != -1) {
                i = searchedBytes2 + 1;
                if (searchedBytes2 == i2) {
                    if (z) {
                        return false;
                    }
                    throw new AS(A04(4, 24, 46));
                }
                searchedBytes = 0;
                searchLimitBytes = 0;
                if (z) {
                    cq.ADr();
                    cq.A3J(headerData + i);
                } else {
                    cq.AEh(1);
                }
                searchedBytes2 = i;
            } else {
                searchedBytes++;
                if (searchedBytes == 1) {
                    CV.A04(iA08, this.A0C);
                    strArr = A0F;
                    if (strArr[1].length() == strArr[4].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr5 = A0F;
                    strArr5[0] = "7zrNMK9WlizC5ZgtVSnCLN45BdGxm2zl";
                    strArr5[6] = "9rqhFN3Qk74SkJ0Nh6RYQs7QnFKhXl33";
                    searchLimitBytes = iA08;
                } else if (searchedBytes == 4) {
                    break;
                    break;
                }
                cq.A3J(iA00 - 4);
            }
        }
        if (z) {
            cq.AEh(headerData + searchedBytes2);
        } else {
            cq.ADr();
        }
        this.A01 = searchLimitBytes;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A04 = cr;
        this.A05 = this.A04.AF1(0, 1);
        this.A04.A5A();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        if (this.A01 == 0) {
            try {
                A07(cq, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.A06 == null) {
            this.A06 = A03(cq);
            W9 w9 = this.A06;
            if (w9 == null || (!w9.A8Y() && (this.A08 & 1) != 0)) {
                W9 w9A02 = A02(cq);
                String[] strArr = A0F;
                if (strArr[2].length() != strArr[5].length()) {
                    throw new RuntimeException();
                }
                A0F[3] = "vRoDRHRtSRtNnEEJ64K4r5ogXxosELXw";
                this.A06 = w9A02;
            }
            this.A04.AEA(this.A06);
            this.A05.A5S(Format.A05(null, this.A0C.A06, null, -1, 4096, this.A0C.A01, this.A0C.A03, -1, this.A0A.A00, this.A0A.A01, null, null, 0, null, (this.A08 & 2) != 0 ? null : this.A07));
        }
        return A00(cq);
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        this.A01 = 0;
        this.A02 = C.TIME_UNSET;
        this.A03 = 0L;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        return A07(cq, true);
    }
}
