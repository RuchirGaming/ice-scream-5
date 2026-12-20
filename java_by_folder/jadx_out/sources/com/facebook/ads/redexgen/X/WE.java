package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class WE implements Ch {
    public static byte[] A07;
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0514Cj A03;
    public final byte[] A06 = new byte[8];
    public final ArrayDeque<C0513Cg> A05 = new ArrayDeque<>();
    public final C0515Co A04 = new C0515Co();

    static {
        A05();
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A07 = new byte[]{101, -118, -110, 125, -120, -123, -128, 60, -127, -120, -127, -119, -127, -118, -112, 60, -112, -107, -116, -127, 60, -73, -36, -28, -49, -38, -41, -46, -114, -44, -38, -35, -49, -30, -114, -31, -41, -24, -45, -88, -114, -95, -58, -50, -71, -60, -63, -68, 120, -63, -58, -52, -67, -65, -67, -54, 120, -53, -63, -46, -67, -110, 120, -64, -31, -33, -42, -37, -44, -115, -46, -39, -46, -38, -46, -37, -31, -115, -32, -42, -25, -46, -89, -115};
    }

    private double A00(CQ cq, int i) throws InterruptedException, IOException {
        long jA02 = A02(cq, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) jA02);
        }
        return Double.longBitsToDouble(jA02);
    }

    private long A01(CQ cq) throws InterruptedException, IOException {
        cq.ADr();
        while (true) {
            cq.ACp(this.A06, 0, 4);
            int iA00 = C0515Co.A00(this.A06[0]);
            if (iA00 != -1 && iA00 <= 4) {
                int iA01 = (int) C0515Co.A01(this.A06, iA00, false);
                if (this.A03.A8P(iA01)) {
                    cq.AEh(iA00);
                    return iA01;
                }
            }
            cq.AEh(1);
        }
    }

    private long A02(CQ cq, int i) throws InterruptedException, IOException {
        cq.readFully(this.A06, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.A06[i2] & 255));
        }
        return j;
    }

    private String A04(CQ cq, int trimmedLength) throws InterruptedException, IOException {
        if (trimmedLength == 0) {
            return A03(0, 0, 34);
        }
        byte[] bArr = new byte[trimmedLength];
        cq.readFully(bArr, 0, trimmedLength);
        while (trimmedLength > 0 && bArr[trimmedLength - 1] == 0) {
            trimmedLength--;
        }
        return new String(bArr, 0, trimmedLength);
    }

    @Override // com.facebook.ads.redexgen.X.Ch
    public final void A8B(InterfaceC0514Cj interfaceC0514Cj) {
        this.A03 = interfaceC0514Cj;
    }

    @Override // com.facebook.ads.redexgen.X.Ch
    public final boolean ADF(CQ cq) throws InterruptedException, IOException {
        I6.A04(this.A03 != null);
        while (true) {
            if (!this.A05.isEmpty() && cq.A79() >= this.A05.peek().A01) {
                this.A03.A59(this.A05.pop().A00);
                return true;
            }
            if (this.A01 == 0) {
                long jA05 = this.A04.A05(cq, true, false, 4);
                if (jA05 == -2) {
                    jA05 = A01(cq);
                }
                if (jA05 == -1) {
                    return false;
                }
                this.A00 = (int) jA05;
                this.A01 = 1;
            }
            if (this.A01 == 1) {
                this.A02 = this.A04.A05(cq, false, true, 8);
                this.A01 = 2;
            }
            int iA6P = this.A03.A6P(this.A00);
            if (iA6P != 0) {
                if (iA6P == 1) {
                    long jA79 = cq.A79();
                    this.A05.push(new C0513Cg(this.A00, jA79 + this.A02));
                    this.A03.AEm(this.A00, jA79, this.A02);
                    this.A01 = 0;
                    return true;
                }
                if (iA6P == 2) {
                    long j = this.A02;
                    if (j <= 8) {
                        this.A03.A8D(this.A00, A02(cq, (int) j));
                        this.A01 = 0;
                        return true;
                    }
                    throw new AS(A03(41, 22, 60) + this.A02);
                }
                if (iA6P == 3) {
                    long j2 = this.A02;
                    if (j2 <= 2147483647L) {
                        this.A03.AEu(this.A00, A04(cq, (int) j2));
                        this.A01 = 0;
                        return true;
                    }
                    throw new AS(A03(63, 21, 81) + this.A02);
                }
                if (iA6P == 4) {
                    this.A03.A3p(this.A00, (int) this.A02, cq);
                    this.A01 = 0;
                    return true;
                }
                if (iA6P == 5) {
                    long j3 = this.A02;
                    if (j3 == 4 || j3 == 8) {
                        this.A03.A5O(this.A00, A00(cq, (int) this.A02));
                        this.A01 = 0;
                        return true;
                    }
                    throw new AS(A03(21, 20, 82) + this.A02);
                }
                throw new AS(A03(0, 21, 0) + iA6P);
            }
            cq.AEh((int) this.A02);
            this.A01 = 0;
        }
    }

    @Override // com.facebook.ads.redexgen.X.Ch
    public final void reset() {
        this.A01 = 0;
        this.A05.clear();
        this.A04.A06();
    }
}
