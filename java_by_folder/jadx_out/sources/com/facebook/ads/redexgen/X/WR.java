package com.facebook.ads.redexgen.X;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class WR implements CQ {
    public int A00;
    public int A01;
    public long A02;
    public final long A04;
    public final HR A05;
    public byte[] A03 = new byte[65536];
    public final byte[] A06 = new byte[4096];

    public WR(HR hr, long j, long j2) {
        this.A05 = hr;
        this.A02 = j;
        this.A04 = j2;
    }

    private int A00(int i) {
        int iMin = Math.min(this.A00, i);
        A05(iMin);
        return iMin;
    }

    private int A01(byte[] bArr, int i, int i2) {
        int i3 = this.A00;
        if (i3 == 0) {
            return 0;
        }
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.A03, 0, bArr, i, iMin);
        A05(iMin);
        return iMin;
    }

    private int A02(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int i4 = this.A05.read(bArr, i + i3, i2 - i3);
            if (i4 == -1) {
                if (i3 == 0 && z) {
                    return -1;
                }
                throw new EOFException();
            }
            return i3 + i4;
        }
        throw new InterruptedException();
    }

    private void A03(int i) {
        if (i != -1) {
            this.A02 += (long) i;
        }
    }

    private void A04(int i) {
        int i2 = this.A01 + i;
        byte[] bArr = this.A03;
        if (i2 > bArr.length) {
            this.A03 = Arrays.copyOf(this.A03, C0664Il.A06(bArr.length * 2, 65536 + i2, 524288 + i2));
        }
    }

    private void A05(int i) {
        this.A00 -= i;
        this.A01 = 0;
        byte[] bArr = this.A03;
        int i2 = this.A00;
        if (i2 < this.A03.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.A03, i, bArr, 0, this.A00);
        this.A03 = bArr;
    }

    public final boolean A06(int i, boolean z) throws InterruptedException, IOException {
        A04(i);
        int iMin = Math.min(this.A00 - this.A01, i);
        while (iMin < i) {
            iMin = A02(this.A03, this.A01, i, iMin, z);
            if (iMin == -1) {
                return false;
            }
        }
        this.A01 += i;
        this.A00 = Math.max(this.A00, this.A01);
        return true;
    }

    public final boolean A07(int i, boolean z) throws InterruptedException, IOException {
        int iA00 = A00(i);
        while (iA00 < i && iA00 != -1) {
            iA00 = A02(this.A06, -iA00, Math.min(i, this.A06.length + iA00), iA00, z);
        }
        A03(iA00);
        return iA00 != -1;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final void A3J(int i) throws InterruptedException, IOException {
        A06(i, false);
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final long A6p() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final long A74() {
        return this.A02 + ((long) this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final long A79() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final void ACp(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        ACq(bArr, i, i2, false);
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final boolean ACq(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        if (!A06(i2, z)) {
            return false;
        }
        System.arraycopy(this.A03, this.A01 - i2, bArr, i, i2);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final boolean ADI(byte[] bArr, int i, int i2, boolean z) throws InterruptedException, IOException {
        int iA01 = A01(bArr, i, i2);
        while (iA01 < i2 && iA01 != -1) {
            iA01 = A02(bArr, i, i2, iA01, z);
        }
        A03(iA01);
        return iA01 != -1;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final void ADr() {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final int AEe(int i) throws InterruptedException, IOException {
        int iA00 = A00(i);
        if (iA00 == 0) {
            byte[] bArr = this.A06;
            iA00 = A02(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        A03(iA00);
        return iA00;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final void AEh(int i) throws InterruptedException, IOException {
        A07(i, false);
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final int read(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        int iA01 = A01(bArr, i, i2);
        if (iA01 == 0) {
            iA01 = A02(bArr, i, i2, 0, true);
        }
        A03(iA01);
        return iA01;
    }

    @Override // com.facebook.ads.redexgen.X.CQ
    public final void readFully(byte[] bArr, int i, int i2) throws InterruptedException, IOException {
        ADI(bArr, i, i2, false);
    }
}
