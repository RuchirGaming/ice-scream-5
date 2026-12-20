package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class VS implements CP {
    public static byte[] A0C;
    public static String[] A0D = {"1wQJeguTcmzEzlcqQISF6uciTtBYCHEI", "1z5HoD8RnfRsH4NGqOJrgtDb3AvWKmRf", "OZb5z3fyn7DmUcX5PD2FSiUNDYO3SJGv", "xysXnf11fptxvGLEVlqKxNXP96VBbPb9", "B9gj7Y4phCIGiISa5KNqUW4wq7x20Uai", "0XWjmjuElj7dnGBGcTqheWJCaJtkSIxV", "xem2h", "3rpnxRNe64JCaC2IexlmS1y9p5GeiPOv"};
    public static final CS A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public int A00;
    public int A01;
    public CR A02;
    public InterfaceC0537Dk A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<InterfaceC0537Dk> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final InterfaceC0535Di A09;
    public final IV A0A;
    public final List<C0660Ih> A0B;

    public static String A0D(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0C = new byte[]{-90, -88, -110, -104, -12, Ascii.DC2, Ascii.US, Ascii.US, 32, 37, -47, Ascii.ETB, Ascii.SUB, Ascii.US, Ascii.NAK, -47, 36, 42, Ascii.US, Ascii.DC4, -47, 19, 42, 37, Ascii.SYN, -33, -47, -2, 32, 36, 37, -47, Ascii.GS, Ascii.SUB, Ascii.FS, Ascii.SYN, Ascii.GS, 42, -47, Ascii.US, 32, 37, -47, Ascii.DC2, -47, 5, 35, Ascii.DC2, Ascii.US, 36, 33, 32, 35, 37, -47, 4, 37, 35, Ascii.SYN, Ascii.DC2, Ascii.RS, -33, -98, -102, -100, -116, -61, -64, -47, -66};
    }

    static {
        A0G();
        A0E = new VV();
        A0F = C0664Il.A08(A0D(0, 4, 26));
        A0G = C0664Il.A08(A0D(62, 4, 14));
        A0H = C0664Il.A08(A0D(66, 4, 48));
    }

    public VS() {
        this(0);
    }

    public VS(int i) {
        this(1, i);
    }

    public VS(int i, int i2) {
        this(i, new C0660Ih(0L), new C0989Vj(i2));
    }

    public VS(int i, C0660Ih c0660Ih, InterfaceC0535Di interfaceC0535Di) {
        this.A09 = (InterfaceC0535Di) I6.A01(interfaceC0535Di);
        this.A05 = i;
        if (i == 1 || i == 2) {
            this.A0B = Collections.singletonList(c0660Ih);
        } else {
            this.A0B = new ArrayList();
            this.A0B.add(c0660Ih);
        }
        this.A0A = new IV(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray<>();
        this.A08 = new SparseIntArray();
        A0F();
    }

    public static /* synthetic */ int A01(VS vs) {
        int i = vs.A01;
        vs.A01 = i + 1;
        return i;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<InterfaceC0537Dk> sparseArrayA4I = this.A09.A4I();
        int size = sparseArrayA4I.size();
        for (int i = 0; i < size; i++) {
            this.A06.put(sparseArrayA4I.keyAt(i), sparseArrayA4I.valueAt(i));
        }
        this.A06.put(0, new VX(new VU(this)));
        this.A03 = null;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void A8A(CR cr) {
        this.A02 = cr;
        cr.AEA(new WN(C.TIME_UNSET));
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x010d, code lost:
    
        if (r8 == r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010f, code lost:
    
        r13.A0A.A0Y(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0115, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011b, code lost:
    
        if (r8 == r9) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011e, code lost:
    
        r0 = r8 + 1;
        r8 = r0 & 15;
        r1 = com.facebook.ads.redexgen.X.VS.A0D[1].charAt(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012e, code lost:
    
        if (r1 == 72) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0135, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0136, code lost:
    
        com.facebook.ads.redexgen.X.VS.A0D[3] = "dSZ0cSzoMmmORQANAKDw4NsHeD3mI6Jb";
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        if (r9 == r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013f, code lost:
    
        r3.AE8();
     */
    @Override // com.facebook.ads.redexgen.X.CP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int ADD(com.facebook.ads.redexgen.X.CQ r14, com.facebook.ads.redexgen.X.CW r15) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.VS.ADD(com.facebook.ads.redexgen.X.CQ, com.facebook.ads.redexgen.X.CW):int");
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final void AE9(long j, long j2) {
        int size = this.A0B.size();
        for (int i = 0; i < size; i++) {
            this.A0B.get(i).A08();
        }
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.CP
    public final boolean AEj(CQ cq) throws InterruptedException, IOException {
        byte[] bArr = this.A0A.A00;
        cq.ACp(bArr, 0, 940);
        int i = 0;
        while (A0D[1].charAt(3) == 'H') {
            A0D[1] = "vUfHgSsJvwNFwwToyev4j8iiTP0xmLzC";
            if (i >= 188) {
                return false;
            }
            int i2 = 0;
            while (true) {
                if (i2 == 5) {
                    cq.AEh(i);
                    return true;
                }
                int j = i2 * TsExtractor.TS_PACKET_SIZE;
                if (bArr[j + i] != 71) {
                    break;
                }
                i2++;
            }
            i++;
        }
        throw new RuntimeException();
    }
}
