package com.facebook.ads.redexgen.X;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0927Sx implements PN {
    public final /* synthetic */ C0926Sw A00;

    public C0927Sx(C0926Sw c0926Sw) {
        this.A00 = c0926Sw;
    }

    public /* synthetic */ C0927Sx(C0926Sw c0926Sw, T3 t3) {
        this(c0926Sw);
    }

    @Override // com.facebook.ads.redexgen.X.PN
    public final void AAE() {
        this.A00.A0X(true);
    }

    @Override // com.facebook.ads.redexgen.X.PN
    public final void AAk() {
        if (!TextUtils.isEmpty(this.A00.A0D.A0Q())) {
            this.A00.A0H.A8v(this.A00.A0D.A0Q(), new C0796Nu().A03(this.A00.A06.getViewabilityChecker()).A02(this.A00.A06.getTouchDataRecorder()).A05());
            AnonymousClass26.A00(this.A00.A0D.A0S());
            this.A00.A0G.A0D().A2Y();
        }
        this.A00.A0L.A3q(this.A00.A0M.A6i());
    }

    @Override // com.facebook.ads.redexgen.X.PN
    public final void AB5() {
        this.A00.A0L.A3q(this.A00.A0M.A6V());
    }

    @Override // com.facebook.ads.redexgen.X.PN
    public final void ACd() {
        this.A00.A0L.AA3(15);
    }
}
