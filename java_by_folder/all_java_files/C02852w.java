package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C02852w extends AbstractC0532Df implements Handler.Callback {
    public static String[] A0D = {"fagSsoac43UJSJG", "PL0Df5XObPsMjoFT3sU6Lp83XbviyP8R", "k75ap2fxOZvkqr2FjEQ9d3Y", "qEZm9kPptvCV49j1bDgJYwonF92a", "8QH8MqTnW7KMzd9bL", "CjrIcpNXno9M2QOeMZvTD2WdktHrPs5P", "AfT76Pf2kDJi2th", "sZbuEqgSWLt9Albo4x4yfDH"};
    public int A00;
    public int A01;
    public Format A02;
    public InterfaceC0981Uz A03;
    public C0486Ba A04;
    public BX A05;
    public BX A06;
    public boolean A07;
    public boolean A08;
    public final Handler A09;
    public final AM A0A;
    public final GN A0B;
    public final GO A0C;

    public C02852w(GO go, Looper looper) {
        this(go, looper, GN.A00);
    }

    public C02852w(GO go, Looper looper, GN gn) {
        super(3);
        this.A0C = (GO) I6.A01(go);
        this.A09 = looper == null ? null : new Handler(looper, this);
        this.A0B = gn;
        this.A0A = new AM();
    }

    private long A00() {
        int i = this.A01;
        if (i == -1 || i >= this.A06.A6Y()) {
            return Long.MAX_VALUE;
        }
        return this.A06.A6X(this.A01);
    }

    private void A01() {
        A06(Collections.emptyList());
    }

    private void A02() {
        this.A04 = null;
        this.A01 = -1;
        BX bx = this.A06;
        if (bx != null) {
            bx.A08();
            this.A06 = null;
        }
        BX bx2 = this.A05;
        if (bx2 != null) {
            bx2.A08();
            this.A05 = null;
        }
    }

    private void A03() {
        A02();
        this.A03.ADS();
        this.A03 = null;
        this.A00 = 0;
    }

    private void A04() {
        A03();
        this.A03 = this.A0B.A4E(this.A02);
    }

    private void A05(List<GK> list) {
        this.A0C.AAG(list);
    }

    private void A06(List<GK> list) {
        Handler handler = this.A09;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            A05(list);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A12() {
        this.A02 = null;
        A01();
        A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A15(long j, boolean z) {
        A01();
        this.A07 = false;
        this.A08 = false;
        if (this.A00 != 0) {
            A04();
            return;
        }
        A02();
        InterfaceC0981Uz interfaceC0981Uz = this.A03;
        String[] strArr = A0D;
        if (strArr[2].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0D[1] = "SIdEizz9oP1X0InrrFd2Zym6xF4ie8Hi";
        interfaceC0981Uz.flush();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Df
    public final void A17(Format[] formatArr, long j) throws A9 {
        this.A02 = formatArr[0];
        if (this.A03 != null) {
            this.A00 = 1;
        } else {
            this.A03 = this.A0B.A4E(this.A02);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final boolean A8J() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final boolean A8U() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1018Wn
    public final void ADf(long j, long j2) throws Exception {
        if (this.A08) {
            return;
        }
        if (this.A05 == null) {
            this.A03.AEU(j);
            try {
                this.A05 = this.A03.A4j();
            } catch (GM e) {
                throw A9.A01(e, A0y());
            }
        }
        if (A7Q() != 2) {
            return;
        }
        boolean z = false;
        if (this.A06 != null) {
            long jA00 = A00();
            while (jA00 <= j) {
                this.A01++;
                jA00 = A00();
                z = true;
            }
        }
        BX bx = this.A05;
        String[] strArr = A0D;
        if (strArr[4].length() != strArr[3].length()) {
            A0D[1] = "XY0BtpFryTh5vJ9OnDecIRSpslOi5uhK";
            if (bx != null) {
                if (bx.A04()) {
                    if (!z && A00() == Long.MAX_VALUE) {
                        int i = this.A00;
                        String[] strArr2 = A0D;
                        if (strArr2[6].length() != strArr2[0].length()) {
                            String[] strArr3 = A0D;
                            strArr3[4] = "mbnDFqY2K95bUayMi";
                            strArr3[3] = "jZB4HApNBiduyvnow8cew7gbgOu4";
                            if (i == 2) {
                                A04();
                            } else {
                                A02();
                                this.A08 = true;
                            }
                        } else {
                            String[] strArr4 = A0D;
                            strArr4[4] = "MeHVLRPd9fQTHEeBi";
                            strArr4[3] = "YXb6olWsbop2pyVFpyT7RkPVUyda";
                            if (i == 2) {
                                A04();
                            } else {
                                A02();
                                this.A08 = true;
                            }
                        }
                    }
                } else if (((WY) this.A05).A01 <= j) {
                    BX bx2 = this.A06;
                    if (bx2 != null) {
                        bx2.A08();
                    }
                    this.A06 = this.A05;
                    String[] strArr5 = A0D;
                    if (strArr5[4].length() != strArr5[3].length()) {
                        A0D[5] = "X2bpaAWybcYqy3FAGHkwIjlm6aPwbX20";
                        this.A05 = null;
                        this.A01 = this.A06.A6v(j);
                        z = true;
                    }
                }
            }
            if (z) {
                A06(this.A06.A67(j));
            }
            if (this.A00 == 2) {
                return;
            }
            while (!this.A07) {
                try {
                    if (this.A04 == null) {
                        this.A04 = this.A03.A4i();
                        if (this.A04 == null) {
                            return;
                        }
                    }
                    if (this.A00 == 1) {
                        this.A04.A02(4);
                        this.A03.ADC(this.A04);
                        this.A04 = null;
                        this.A00 = 2;
                        return;
                    }
                    int iA10 = A10(this.A0A, this.A04, false);
                    if (iA10 == -4) {
                        if (this.A04.A04()) {
                            this.A07 = true;
                        } else {
                            this.A04.A00 = this.A0A.A00.A0G;
                            this.A04.A08();
                        }
                        this.A03.ADC(this.A04);
                        this.A04 = null;
                    } else if (iA10 == -3) {
                        return;
                    }
                } catch (GM e2) {
                    throw A9.A01(e2, A0y());
                }
            }
            return;
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0468Ah
    public final int AEv(Format format) {
        if (this.A0B.AEw(format)) {
            return AbstractC0532Df.A0x(null, format.A0H) ? 4 : 2;
        }
        if (IO.A0A(format.A0O)) {
            return 1;
        }
        return 0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            A05((List) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }
}
