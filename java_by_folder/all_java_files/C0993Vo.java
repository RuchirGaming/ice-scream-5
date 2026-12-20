package com.facebook.ads.redexgen.X;

import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0993Vo implements CP {
    public static byte[] A04;
    public static String[] A05 = {"P5w0t5YmbfCx1ojda5KKDsEMO6jqUmnr", "UdOatSKcJailVD", "", "xAiF", "epl8GGi5jyNsT2QZHjLNLopZqyhNzplR", "TY8pRi4pa4JcG30Kuv61m", "fOMFGQDuqjq2usuY2YJ2oGF", "ObZwfJQfEiVxl"};
    public static final CS A06;
    public static final int A07;
    public boolean A00;
    public final long A01;
    public final C0992Vn A02;
    public final IV A03;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 57);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{Ascii.SI, 2, 117};
    }

    static {
        A01();
        A06 = new C0994Vp();
        A07 = C0664Il.A08(A00(0, 3, 127));
    }

    public C0993Vo() {
        this(0L);
    }

    public C0993Vo(long j) {
        this.A01 = j;
        this.A02 = new C0992Vn();
        this.A03 = new IV(2786);
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A02.A4T(cr, new C0536Dj(0, 1));
        cr.A5A();
        cr.AEA(new WN(C.TIME_UNSET));
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final int ADD(CQ cq, CW cw) throws InterruptedException, IOException {
        int i = cq.read(this.A03.A00, 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.A03.A0Y(0);
        this.A03.A0X(i);
        if (!this.A00) {
            this.A02.ACm(this.A01, true);
            this.A00 = true;
        }
        this.A02.A46(this.A03);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        this.A00 = false;
        this.A02.AE8();
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        IV iv = new IV(10);
        int i = 0;
        while (true) {
            cq.ACp(iv.A00, 0, 10);
            if (A05[7].length() != 13) {
                throw new RuntimeException();
            }
            A05[5] = "IuOldmz1qGC5b";
            iv.A0Y(0);
            if (iv.A0G() != A07) {
                cq.ADr();
                cq.A3J(i);
                int startPosition = i;
                int i2 = 0;
                while (true) {
                    cq.ACp(iv.A00, 0, 5);
                    iv.A0Y(0);
                    if (iv.A0I() != 2935) {
                        i2 = 0;
                        cq.ADr();
                        startPosition++;
                        if (startPosition - i >= 8192) {
                            return false;
                        }
                        cq.A3J(startPosition);
                    } else {
                        i2++;
                        if (A05[5].length() != 29) {
                            String[] strArr = A05;
                            strArr[3] = "a4rI";
                            strArr[6] = "EnE3h5gngskpWhoTVRGnZEO";
                            if (i2 >= 4) {
                                return true;
                            }
                        } else if (i2 >= 4) {
                            return true;
                        }
                        int iA05 = C0483Ax.A05(iv.A00);
                        if (iA05 == -1) {
                            return false;
                        }
                        int syncBytes = iA05 - 5;
                        cq.A3J(syncBytes);
                    }
                }
            } else {
                iv.A0Z(3);
                int iA0D = iv.A0D();
                int syncBytes2 = iA0D + 10;
                i += syncBytes2;
                cq.A3J(iA0D);
            }
        }
    }
}
