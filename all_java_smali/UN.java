package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UN implements HR {
    public static byte[] A0L;
    public static String[] A0M = {"xvXnimfZlroovEtMoHYEYdvHQmTptcRb", "VShQwZMBIZykoEi", "P7iiojcQSdjMkPZizdNAiKDH8422CMpJ", "OxKv", "P8zJvNho1beYtiBqU3s9pOljEd8sbOL5", "Bz35mpVTEU3xTv8hVu6cT493QseTsu6A", "YnRJs9xpv2Ig79N4M2dWIXRLqnd73xG0", "iIjgXD4YmMEy6XOGrZ4fgbIBHD"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public HR A07;
    public C0647Hu A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final HR A0D;
    public final HR A0E;
    public final HR A0F;
    public final InterfaceC0643Hq A0G;

    @Nullable
    public final InterfaceC0645Hs A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0M[1].length() != 15) {
                throw new RuntimeException();
            }
            A0M[1] = "0DeGlGnSrcDo9YH";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 36);
            i4++;
        }
    }

    public static void A06() {
        A0L = new byte[]{Ascii.FS, Ascii.GS, 48, Ascii.DC2, Ascii.DLE, Ascii.ESC, Ascii.SYN, Ascii.ETB, 49, 10, 7, Ascii.SYN, 0, 33, Ascii.SYN, Ascii.DC2, Ascii.ETB};
    }

    static {
        A06();
    }

    public UN(InterfaceC0643Hq interfaceC0643Hq, HR hr, HR hr2, @Nullable HP hp, int i, @Nullable InterfaceC0645Hs interfaceC0645Hs) {
        this.A0G = interfaceC0643Hq;
        this.A0D = hr2;
        this.A0I = (i & 1) != 0;
        this.A0K = (i & 2) != 0;
        this.A0J = (i & 4) != 0;
        this.A0F = hr;
        if (hp != null) {
            this.A0E = new UQ(hr, hp);
        } else {
            this.A0E = null;
        }
        this.A0H = interfaceC0645Hs;
    }

    private int A00(HV hv) {
        if (this.A0K && this.A0C) {
            return 0;
        }
        if (this.A0J && hv.A02 == -1) {
            return 1;
        }
        return -1;
    }

    public static Uri A01(InterfaceC0643Hq interfaceC0643Hq, String str, Uri uri) {
        I0 contentMetadata = interfaceC0643Hq.A65(str);
        Uri uriA01 = I1.A01(contentMetadata);
        return uriA01 == null ? uri : uriA01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A03() throws IOException {
        HR hr = this.A07;
        if (hr == null) {
            return;
        }
        try {
            hr.close();
        } finally {
            this.A07 = null;
            this.A0A = false;
            C0647Hu c0647Hu = this.A08;
            if (c0647Hu != null) {
                this.A0G.ADW(c0647Hu);
                this.A08 = null;
            }
        }
    }

    private void A04() {
        if (this.A0H != null && this.A04 > 0) {
            this.A0G.A5r();
            throw new NullPointerException(A02(0, 17, 87));
        }
    }

    private void A05() throws IOException {
        this.A01 = 0L;
        if (A0C()) {
            this.A0G.AEK(this.A09, this.A03);
        }
    }

    private void A07(IOException iOException) {
        if (A0A() || (iOException instanceof C0641Ho)) {
            this.A0C = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01bb A[PHI: r4
      0x01bb: PHI (r4v9 long) = (r4v8 long), (r4v10 long) binds: [B:76:0x01d0, B:73:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    private void A08(boolean z) throws IOException {
        C0647Hu c0647HuAEn;
        long jMin;
        long j;
        HV hv;
        HR nextDataSource;
        long j2;
        if (this.A0B) {
            c0647HuAEn = null;
        } else if (this.A0I) {
            try {
                InterfaceC0643Hq interfaceC0643Hq = this.A0G;
                String str = this.A09;
                long length = this.A03;
                c0647HuAEn = interfaceC0643Hq.AEn(str, length);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            InterfaceC0643Hq interfaceC0643Hq2 = this.A0G;
            String str2 = this.A09;
            long length2 = this.A03;
            c0647HuAEn = interfaceC0643Hq2.AEo(str2, length2);
        }
        if (c0647HuAEn == null) {
            nextDataSource = this.A0F;
            hv = new HV(this.A06, this.A03, this.A01, this.A09, this.A00);
        } else {
            boolean z2 = c0647HuAEn.A05;
            if (A0M[1].length() != 15) {
                throw new RuntimeException();
            }
            A0M[1] = "1UJmYg9w0Ah8MKa";
            if (z2) {
                Uri uriFromFile = Uri.fromFile(c0647HuAEn.A03);
                long j3 = this.A03 - c0647HuAEn.A02;
                long filePosition = c0647HuAEn.A01 - j3;
                long j4 = this.A01;
                if (j4 != -1) {
                    filePosition = Math.min(filePosition, j4);
                }
                hv = new HV(uriFromFile, this.A03, j3, filePosition, this.A09, this.A00);
                nextDataSource = this.A0D;
            } else {
                if (c0647HuAEn.A02()) {
                    jMin = this.A01;
                } else {
                    jMin = c0647HuAEn.A01;
                    if (A0M[5].charAt(13) != 'v') {
                        j = this.A01;
                        if (j != -1) {
                            jMin = Math.min(jMin, j);
                        }
                    } else {
                        String[] strArr = A0M;
                        strArr[4] = "PC7XIFFDC47aQsnqIkxNyje9RJvaJdFU";
                        strArr[2] = "PcakhZiXuGMneXp1j61qedRiaoGK74TH";
                        j = this.A01;
                        if (j != -1) {
                            jMin = Math.min(jMin, j);
                        }
                    }
                }
                hv = new HV(this.A06, this.A03, jMin, this.A09, this.A00);
                if (this.A0E != null) {
                    nextDataSource = this.A0E;
                } else {
                    nextDataSource = this.A0F;
                    this.A0G.ADW(c0647HuAEn);
                    c0647HuAEn = null;
                }
            }
        }
        boolean z3 = this.A0B;
        if (A0M[5].charAt(13) == 'v') {
            String[] strArr2 = A0M;
            strArr2[0] = "KvwFMKvPDdyoDof7jewHEr1dZonPaeal";
            strArr2[6] = "fxC7lv0XmsujX3kF6ChIFpCKa92dKX8Z";
            if (!z3 && nextDataSource == this.A0F) {
                j2 = this.A03 + 102400;
            } else {
                j2 = Long.MAX_VALUE;
            }
            this.A02 = j2;
            if (z) {
                I6.A04(A09());
                if (nextDataSource == this.A0F) {
                    return;
                }
                try {
                    A03();
                } catch (Throwable th) {
                    if (c0647HuAEn.A01()) {
                        this.A0G.ADW(c0647HuAEn);
                    }
                    throw th;
                }
            }
            if (c0647HuAEn != null && c0647HuAEn.A01()) {
                this.A08 = c0647HuAEn;
            }
            this.A07 = nextDataSource;
            this.A0A = hv.A02 == -1;
            long jACf = nextDataSource.ACf(hv);
            I2 i2 = new I2();
            if (this.A0A) {
                String[] strArr3 = A0M;
                if (strArr3[0].charAt(29) != strArr3[6].charAt(29)) {
                    String[] strArr4 = A0M;
                    strArr4[0] = "rfibpnYYT7oq3SE3U0OfIBxRp9qsAWQT";
                    strArr4[6] = "JzsYqi5M8NJiAfZVcvXbGjq2yK7Lit7o";
                    if (jACf != -1) {
                        this.A01 = jACf;
                        I1.A05(i2, this.A03 + this.A01);
                    }
                }
            }
            if (A0B()) {
                HR nextDataSource2 = this.A07;
                this.A05 = nextDataSource2.A7d();
                if (true ^ this.A06.equals(this.A05)) {
                    Uri uri = this.A05;
                    String[] strArr5 = A0M;
                    if (strArr5[0].charAt(29) != strArr5[6].charAt(29)) {
                        A0M[1] = "ZUbplsDkGQ2eIUx";
                        I1.A06(i2, uri);
                    } else {
                        String[] strArr6 = A0M;
                        strArr6[0] = "maM98InkYobA9Ucv5ADUn4EtGMwEmyQA";
                        strArr6[6] = "AIUrjRExFhVdShuhpMN8pAFUNrsIDDQG";
                        I1.A06(i2, uri);
                    }
                } else {
                    I1.A04(i2);
                }
            }
            boolean zA0C = A0C();
            String[] strArr7 = A0M;
            if (strArr7[0].charAt(29) == strArr7[6].charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr8 = A0M;
            strArr8[7] = "TYUadxfFh4EA22dSKzJNDq7wo1";
            strArr8[3] = "qycP";
            if (zA0C) {
                this.A0G.A3N(this.A09, i2);
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    private boolean A09() {
        return this.A07 == this.A0F;
    }

    private boolean A0A() {
        return this.A07 == this.A0D;
    }

    private boolean A0B() {
        return !A0A();
    }

    private boolean A0C() {
        return this.A07 == this.A0E;
    }

    public static boolean A0D(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof HS) && ((HS) cause).A00 == 0) {
                return true;
            }
        }
        if (A0M[5].charAt(13) != 'v') {
            throw new RuntimeException();
        }
        A0M[1] = "Fi50x9pU4R4a4ch";
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final Uri A7d() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final long ACf(HV hv) throws IOException {
        try {
            this.A09 = C0649Hw.A02(hv);
            this.A06 = hv.A04;
            this.A05 = A01(this.A0G, this.A09, this.A06);
            this.A00 = hv.A00;
            this.A03 = hv.A03;
            this.A0B = A00(hv) != -1;
            boolean z = this.A0B;
            if (hv.A02 != -1 || this.A0B) {
                this.A01 = hv.A02;
            } else {
                this.A01 = this.A0G.A64(this.A09);
                if (this.A01 != -1) {
                    this.A01 -= hv.A03;
                    if (this.A01 <= 0) {
                        throw new HS(0);
                    }
                }
            }
            A08(false);
            return this.A01;
        } catch (IOException e) {
            A07(e);
            throw e;
        }
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final void close() throws IOException {
        this.A06 = null;
        this.A05 = null;
        A04();
        try {
            A03();
        } catch (IOException e) {
            A07(e);
            throw e;
        }
    }

    @Override // com.facebook.ads.redexgen.X.HR
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.A01 == 0) {
            return -1;
        }
        try {
            long j = this.A03;
            long j2 = this.A02;
            String[] strArr = A0M;
            if (strArr[4].charAt(0) != strArr[2].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[7] = "DFL6VfCjI9oAtZuqjooU4v3Ar2";
            strArr2[3] = "hOjd";
            if (j >= j2) {
                A08(true);
            }
            int i3 = this.A07.read(bArr, i, i2);
            if (i3 != -1) {
                if (A0A()) {
                    this.A04 += (long) i3;
                }
                this.A03 += (long) i3;
                if (this.A01 != -1) {
                    this.A01 -= (long) i3;
                }
            } else if (this.A0A) {
                A05();
            } else if (this.A01 > 0 || this.A01 == -1) {
                A03();
                A08(false);
                return read(bArr, i, i2);
            }
            return i3;
        } catch (IOException e) {
            if (this.A0A && A0D(e)) {
                A05();
                return -1;
            }
            A07(e);
            throw e;
        }
    }
}
