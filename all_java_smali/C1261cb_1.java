package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1261cb implements C7B {
    public static String[] A03 = {"SGxBKOT0PnlxeQ2jGccieZy3bFeI", "1PQaT", "uVEahNbfwTxCxKVGO7p", "rVPhbhRBlKfAg8fviAhE", "2ov", "KrP87Bn8e271VzBAE5Wi", "4No2VIB7eIWgh7ub8hExBeYUcY", "mEjh"};
    public final /* synthetic */ C02391b A00;
    public final /* synthetic */ XT A01;
    public final /* synthetic */ boolean A02;

    public C1261cb(C02391b c02391b, XT xt, boolean z) {
        this.A00 = c02391b;
        this.A01 = xt;
        this.A02 = z;
    }

    private void A00(boolean z) {
        if (!z) {
            InterfaceC02381a interfaceC02381a = this.A00.A04;
            String[] strArr = A03;
            if (strArr[7].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[5] = "3TR1ccuSepVqqTAhPt5x";
            strArr2[3] = "2nf30Z9fIqCCPDXuu277";
            interfaceC02381a.A9i(AdError.CACHE_ERROR);
            return;
        }
        if (JD.A18(this.A01)) {
            boolean z2 = this.A02;
            String[] strArr3 = A03;
            if (strArr3[7].length() == strArr3[0].length()) {
                throw new RuntimeException();
            }
            A03[4] = "td5rO8fwqS2g7pt7eIgv7CCFkrrD";
            if (z2) {
                C02391b c02391b = this.A00;
                c02391b.A02 = C0814Oo.A01(this.A01, c02391b.A03, 1, new C1262cc(this));
                return;
            }
        }
        this.A00.A04.A9j();
    }

    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AA5() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.X.C7B
    public final void AAC() {
        A00(true);
    }
}
