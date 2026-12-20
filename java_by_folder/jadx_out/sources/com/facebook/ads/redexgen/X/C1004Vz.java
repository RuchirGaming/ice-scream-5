package com.facebook.ads.redexgen.X;

import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.ads.internal.exoplayer2.Format;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C1004Vz implements CP, CY {
    public static byte[] A0J;
    public static String[] A0K = {"0jSfxoXEMfCjtmnyDugkNcQJRjSOySMa", "bnCyjA5DcUmWUqivzOXdDI", "awYt8cnKxKdhDKIItvFTiUYUED9yM0q1", "Luabopmg5NHaS5SoCXeHIbwAQFsLRvJ0", "odfzLqPoxtdmNhQ8QVXSS2", "Wo8IxRBaFRXe4oQbEdt7BomqryNllMGC", "1wQy", "sEQm6Nsu4XqoPKwwi3EdYrJfunZcOKFC"};
    public static final CS A0L;
    public static final int A0M;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public CR A09;
    public IV A0A;
    public boolean A0B;
    public D5[] A0C;
    public long[][] A0D;
    public final int A0E;
    public final IV A0F;
    public final IV A0G;
    public final IV A0H;
    public final ArrayDeque<W7> A0I;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A0J = new byte[]{57, Ascii.FF, Ascii.ETB, Ascii.NAK, 88, Ascii.VT, 17, 2, Ascii.GS, 88, Ascii.DC4, Ascii.GS, Ascii.VT, Ascii.VT, 88, Ascii.FF, Ascii.DLE, Ascii.EM, Ascii.SYN, 88, Ascii.DLE, Ascii.GS, Ascii.EM, Ascii.FS, Ascii.GS, 10, 88, Ascii.DC4, Ascii.GS, Ascii.SYN, Ascii.US, Ascii.FF, Ascii.DLE, 88, 80, Ascii.CR, Ascii.SYN, Ascii.VT, Ascii.CR, 8, 8, Ascii.ETB, 10, Ascii.FF, Ascii.GS, Ascii.FS, 81, 86, 4, 1, 85, 85};
    }

    static {
        A07();
        A0L = new W0();
        A0M = C0664Il.A08(A04(48, 4, 105));
    }

    public C1004Vz() {
        this(0);
    }

    public C1004Vz(int i) {
        this.A0E = i;
        this.A0F = new IV(16);
        this.A0I = new ArrayDeque<>();
        this.A0H = new IV(IR.A03);
        this.A0G = new IV(4);
        this.A06 = -1;
    }

    private int A00(long preferredSkipAmount) {
        long j = Long.MAX_VALUE;
        int i = 1;
        int i2 = -1;
        long j2 = Long.MAX_VALUE;
        long j3 = Long.MAX_VALUE;
        int trackIndex = 1;
        int sampleIndex = -1;
        int i3 = 0;
        while (true) {
            D5[] d5Arr = this.A0C;
            if (i3 >= d5Arr.length) {
                break;
            }
            D5 d5 = d5Arr[i3];
            int i4 = d5.A00;
            if (i4 != d5.A03.A01) {
                long j4 = d5.A03.A06[i4];
                long j5 = this.A0D[i3][i4];
                long j6 = j4 - preferredSkipAmount;
                int i5 = (j6 < 0 || j6 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) ? 1 : 0;
                if ((i5 == 0 && i != 0) || (i5 == i && j6 < j)) {
                    i = i5;
                    j = j6;
                    i2 = i3;
                    j2 = j5;
                }
                if (j5 < j3) {
                    j3 = j5;
                    trackIndex = i5;
                    sampleIndex = i3;
                }
            }
            i3++;
        }
        if (A0K[5].charAt(28) != 'l') {
            throw new RuntimeException();
        }
        String[] strArr = A0K;
        strArr[7] = "2rf3IkD44HipF2iEZWYVpECLVHr0uALb";
        strArr[0] = "2zlrhAiZVnIklu1FhIrlCsqVaSaq97eM";
        if (j3 == Long.MAX_VALUE || trackIndex == 0) {
            return i2;
        }
        long sampleOffset = 10485760 + j3;
        if (j2 < sampleOffset) {
            return i2;
        }
        return sampleIndex;
    }

    private int A01(CQ cq, CW cw) throws InterruptedException, IOException {
        int i;
        long jA79 = cq.A79();
        if (this.A06 == -1) {
            this.A06 = A00(jA79);
            if (this.A06 == -1) {
                return -1;
            }
        }
        D5 d5 = this.A0C[this.A06];
        InterfaceC0512Cb interfaceC0512Cb = d5.A01;
        int i2 = d5.A00;
        long j = d5.A03.A06[i2];
        int i3 = d5.A03.A05[i2];
        long inputPosition = j - jA79;
        long position = inputPosition + ((long) this.A04);
        if (position < 0 || position >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            cw.A00 = j;
            return 1;
        }
        if (d5.A02.A02 == 1) {
            position += 8;
            i3 -= 8;
        }
        cq.AEh((int) position);
        if (d5.A02.A01 != 0) {
            byte[] bArr = this.A0G.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i4 = d5.A02.A01;
            int i5 = 4 - d5.A02.A01;
            while (this.A04 < i3) {
                int i6 = this.A05;
                if (i6 == 0) {
                    byte[] nalLengthData = this.A0G.A00;
                    cq.readFully(nalLengthData, i5, i4);
                    this.A0G.A0Y(0);
                    this.A05 = this.A0G.A0H();
                    this.A0H.A0Y(0);
                    interfaceC0512Cb.AE4(this.A0H, 4);
                    this.A04 += 4;
                    i3 += i5;
                } else {
                    int writtenBytes = interfaceC0512Cb.AE3(cq, i6, false);
                    this.A04 += writtenBytes;
                    this.A05 -= writtenBytes;
                }
            }
            i = 0;
        } else {
            while (true) {
                int i7 = this.A04;
                if (i7 >= i3) {
                    break;
                }
                int iAE3 = interfaceC0512Cb.AE3(cq, i3 - i7, false);
                int writtenBytes2 = this.A04;
                this.A04 = writtenBytes2 + iAE3;
                int writtenBytes3 = this.A05;
                this.A05 = writtenBytes3 - iAE3;
            }
            i = 0;
        }
        interfaceC0512Cb.AE5(d5.A03.A07[i2], d5.A03.A04[i2], i3, 0, null);
        d5.A00++;
        this.A06 = -1;
        this.A04 = i;
        this.A05 = i;
        return i;
    }

    public static int A02(DE de, long j) {
        int iA00 = de.A00(j);
        if (iA00 == -1) {
            return de.A01(j);
        }
        return iA00;
    }

    public static long A03(DE de, long j, long j2) {
        int iA02 = A02(de, j);
        if (iA02 == -1) {
            return j2;
        }
        return Math.min(de.A06[iA02], j2);
    }

    private ArrayList<DE> A05(W7 w7, CT ct, boolean z) throws AS {
        DB dbA0C;
        ArrayList<DE> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            int size = w7.A01.size();
            String[] strArr = A0K;
            if (strArr[2].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[7] = "cCqXKTxpaVHnB5xhxhubewm2proDizNi";
            strArr2[0] = "XNMFZPcuybbaYtAFLaJvO7GLnY5oO3YZ";
            if (i < size) {
                W7 w8 = w7.A01.get(i);
                if (((AbstractC0517Cq) w8).A00 == AbstractC0517Cq.A1L && (dbA0C = C0522Cv.A0C(w8, w7.A07(AbstractC0517Cq.A0n), C.TIME_UNSET, null, z, this.A0B)) != null) {
                    DE deA0E = C0522Cv.A0E(dbA0C, w8.A06(AbstractC0517Cq.A0d).A06(AbstractC0517Cq.A0h).A06(AbstractC0517Cq.A16), ct);
                    if (deA0E.A01 != 0) {
                        arrayList.add(deA0E);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    private void A06() {
        this.A03 = 0;
        this.A00 = 0;
    }

    private void A08(long j) throws AS {
        while (!this.A0I.isEmpty() && this.A0I.peek().A00 == j) {
            W7 w7Pop = this.A0I.pop();
            if (((AbstractC0517Cq) w7Pop).A00 == AbstractC0517Cq.A0j) {
                A0A(w7Pop);
                this.A0I.clear();
                this.A03 = 2;
            } else if (!this.A0I.isEmpty()) {
                this.A0I.peek().A08(w7Pop);
            }
        }
        if (this.A03 != 2) {
            A06();
        }
    }

    private void A09(long j) {
        for (D5 d5 : this.A0C) {
            DE de = d5.A03;
            int iA00 = de.A00(j);
            if (iA00 == -1) {
                iA00 = de.A01(j);
            }
            d5.A00 = iA00;
        }
    }

    private void A0A(W7 w7) throws AS {
        ArrayList<DE> arrayListA05;
        int size = -1;
        long jMax = C.TIME_UNSET;
        ArrayList arrayList = new ArrayList();
        Metadata metadata = null;
        CT ct = new CT();
        W6 w6A07 = w7.A07(AbstractC0517Cq.A1P);
        if (w6A07 != null && (metadata = C0522Cv.A0F(w6A07, this.A0B)) != null) {
            ct.A05(metadata);
        }
        boolean ignoreEditLists = (this.A0E & 1) != 0;
        try {
            arrayListA05 = A05(w7, ct, ignoreEditLists);
        } catch (W3 unused) {
            ct = new CT();
            arrayListA05 = A05(w7, ct, true);
        }
        int size2 = arrayListA05.size();
        for (int i = 0; i < size2; i++) {
            DE de = arrayListA05.get(i);
            DB db = de.A03;
            D5 d5 = new D5(db, de, this.A09.AF1(i, db.A03));
            int trackCount = de.A00 + 30;
            Format formatA0F = db.A07.A0F(trackCount);
            if (db.A03 == 1) {
                if (ct.A03()) {
                    formatA0F = formatA0F.A0G(ct.A00, ct.A01);
                }
                if (metadata != null) {
                    formatA0F = formatA0F.A0J(metadata);
                }
            }
            d5.A01.A5S(formatA0F);
            jMax = Math.max(jMax, db.A04 != C.TIME_UNSET ? db.A04 : de.A02);
            int maxInputSize = db.A03;
            if (maxInputSize == 2 && size == -1) {
                size = arrayList.size();
            }
            arrayList.add(d5);
        }
        this.A02 = size;
        this.A08 = jMax;
        this.A0C = (D5[]) arrayList.toArray(new D5[arrayList.size()]);
        this.A0D = A0G(this.A0C);
        this.A09.A5A();
        this.A09.AEA(this);
    }

    public static boolean A0B(int i) {
        if (i != AbstractC0517Cq.A0j) {
            int i2 = AbstractC0517Cq.A1L;
            String[] strArr = A0K;
            if (strArr[4].length() == strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[2] = "xHWkCkmm9lwx55Xb6ilKRbCBaMi3tx91";
            strArr2[3] = "ufwmFaOIh4ETn2yFiF4b2v05oMaexVS8";
            if (i != i2 && i != AbstractC0517Cq.A0d && i != AbstractC0517Cq.A0h && i != AbstractC0517Cq.A16 && i != AbstractC0517Cq.A0N) {
                return false;
            }
        }
        return true;
    }

    public static boolean A0C(int i) {
        if (i != AbstractC0517Cq.A0c && i != AbstractC0517Cq.A0n && i != AbstractC0517Cq.A0V && i != AbstractC0517Cq.A1A && i != AbstractC0517Cq.A1D && i != AbstractC0517Cq.A1B) {
            int i2 = AbstractC0517Cq.A0C;
            if (A0K[1].length() != 22) {
                throw new RuntimeException();
            }
            A0K[1] = "WjfYMB7jPbcUwDvfNOpuH1";
            if (i != i2 && i != AbstractC0517Cq.A0O && i != AbstractC0517Cq.A19 && i != AbstractC0517Cq.A1C && i != AbstractC0517Cq.A1E && i != AbstractC0517Cq.A17 && i != AbstractC0517Cq.A0B && i != AbstractC0517Cq.A1J && i != AbstractC0517Cq.A0U && i != AbstractC0517Cq.A1P) {
                return false;
            }
        }
        return true;
    }

    private boolean A0D(CQ cq) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            if (!cq.ADI(this.A0F.A00, 0, 8, true)) {
                return false;
            }
            this.A00 = 8;
            this.A0F.A0Y(0);
            this.A07 = this.A0F.A0M();
            this.A01 = this.A0F.A08();
        }
        long j = this.A07;
        if (j == 1) {
            cq.readFully(this.A0F.A00, 8, 8);
            this.A00 += 8;
            this.A07 = this.A0F.A0N();
        } else if (j == 0) {
            long jA6p = cq.A6p();
            if (jA6p == -1 && !this.A0I.isEmpty()) {
                jA6p = this.A0I.peek().A00;
            }
            if (jA6p != -1) {
                this.A07 = (jA6p - cq.A79()) + ((long) this.A00);
            }
        }
        if (this.A07 >= this.A00) {
            if (A0B(this.A01)) {
                long jA79 = (cq.A79() + this.A07) - ((long) this.A00);
                this.A0I.push(new W7(this.A01, jA79));
                if (this.A07 == this.A00) {
                    A08(jA79);
                } else {
                    A06();
                }
            } else if (A0C(this.A01)) {
                I6.A04(this.A00 == 8);
                I6.A04(this.A07 <= 2147483647L);
                this.A0A = new IV((int) this.A07);
                System.arraycopy(this.A0F.A00, 0, this.A0A.A00, 0, 8);
                this.A03 = 1;
            } else {
                this.A0A = null;
                this.A03 = 1;
            }
            return true;
        }
        throw new AS(A04(0, 48, 100));
    }

    private boolean A0E(CQ cq, CW cw) throws InterruptedException, IOException {
        long j = this.A07 - ((long) this.A00);
        long jA79 = cq.A79() + j;
        boolean z = false;
        IV iv = this.A0A;
        if (iv != null) {
            cq.readFully(iv.A00, this.A00, (int) j);
            if (this.A01 == AbstractC0517Cq.A0U) {
                this.A0B = A0F(this.A0A);
            } else if (!this.A0I.isEmpty()) {
                this.A0I.peek().A09(new W6(this.A01, this.A0A));
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            cq.AEh((int) j);
        } else {
            cw.A00 = cq.A79() + j;
            z = true;
        }
        A08(jA79);
        return z && this.A03 != 2;
    }

    public static boolean A0F(IV iv) {
        iv.A0Y(8);
        if (iv.A08() == A0M) {
            return true;
        }
        iv.A0Z(4);
        while (iv.A04() > 0) {
            if (iv.A08() == A0M) {
                return true;
            }
        }
        return false;
    }

    public static long[][] A0G(D5[] d5Arr) {
        long[][] jArr = new long[d5Arr.length][];
        int[] iArr = new int[d5Arr.length];
        long[] jArr2 = new long[d5Arr.length];
        boolean[] zArr = new boolean[d5Arr.length];
        for (int i = 0; i < d5Arr.length; i++) {
            jArr[i] = new long[d5Arr[i].A03.A01];
            jArr2[i] = d5Arr[i].A03.A07[0];
        }
        long j = 0;
        int minTimeTrackIndex = 0;
        while (minTimeTrackIndex < d5Arr.length) {
            long j2 = Long.MAX_VALUE;
            int i2 = -1;
            for (int i3 = 0; i3 < i; i3++) {
                if (!zArr[i3] && jArr2[i3] <= j2) {
                    i2 = i3;
                    j2 = jArr2[i3];
                }
            }
            int i4 = iArr[i2];
            jArr[i2][i4] = j;
            int trackSampleIndex = d5Arr[i2].A03.A05[i4];
            j += (long) trackSampleIndex;
            int i5 = i4 + 1;
            iArr[i2] = i5;
            int trackSampleIndex2 = jArr[i2].length;
            if (i5 < trackSampleIndex2) {
                jArr2[i2] = d5Arr[i2].A03.A07[i5];
            } else {
                zArr[i2] = true;
                minTimeTrackIndex++;
            }
        }
        return jArr;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final long A6O() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final CX A7I(long secondTimeUs) {
        long j;
        long jA03;
        int iA01;
        D5[] d5Arr = this.A0C;
        if (d5Arr.length == 0) {
            return new CX(CZ.A04);
        }
        long j2 = C.TIME_UNSET;
        long jA04 = -1;
        int i = this.A02;
        if (i != -1) {
            DE de = d5Arr[i].A03;
            int iA02 = A02(de, secondTimeUs);
            if (iA02 == -1) {
                return new CX(CZ.A04);
            }
            j = de.A07[iA02];
            jA03 = de.A06[iA02];
            if (j < secondTimeUs) {
                int i2 = de.A01 - 1;
                if (A0K[5].charAt(28) == 'l') {
                    String[] strArr = A0K;
                    strArr[4] = "wZC6PUUkwbL39FGS7qgHi4";
                    strArr[6] = "ISWp";
                    if (iA02 < i2 && (iA01 = de.A01(secondTimeUs)) != -1 && iA01 != iA02) {
                        j2 = de.A07[iA01];
                        jA04 = de.A06[iA01];
                    }
                }
            }
            throw new RuntimeException();
        }
        j = secondTimeUs;
        jA03 = Long.MAX_VALUE;
        int i3 = 0;
        while (true) {
            D5[] d5Arr2 = this.A0C;
            if (A0K[5].charAt(28) != 'l') {
                break;
            }
            String[] strArr2 = A0K;
            strArr2[2] = "HuKpkwhwNffVsg1qOYm34WvQGcpzf7CA";
            strArr2[3] = "OpSxQ7AB5KpfVVm82hohcPrOWAs1xSas";
            if (i3 < d5Arr2.length) {
                if (i3 != this.A02) {
                    DE de2 = d5Arr2[i3].A03;
                    jA03 = A03(de2, j, jA03);
                    if (j2 != C.TIME_UNSET) {
                        jA04 = A03(de2, j2, jA04);
                    }
                }
                i3++;
            } else {
                CZ cz = new CZ(j, jA03);
                if (j2 == C.TIME_UNSET) {
                    return new CX(cz);
                }
                return new CX(cz, new CZ(j2, jA04));
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A09 = cr;
    }

    @Override // com.facebook.ads.redexgen.X.CY
    public final boolean A8Y() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        while (true) {
            int i = this.A03;
            String[] strArr = A0K;
            if (strArr[2].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0K;
            strArr2[7] = "qJxbwGisfZf9YKIw0pjhTsx78598m8MK";
            strArr2[0] = "kX2rligkfJBBB9teOSCW5LaSmFhGBJWo";
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return A01(cq, cw);
                    }
                    throw new IllegalStateException();
                }
                if (A0E(cq, cw)) {
                    return 1;
                }
            } else if (!A0D(cq)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        this.A0I.clear();
        this.A00 = 0;
        this.A06 = -1;
        this.A04 = 0;
        this.A05 = 0;
        if (j == 0) {
            A06();
        } else {
            if (this.A0C == null) {
                return;
            }
            A09(j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        return D9.A04(cq);
    }
}
