package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class T2 implements O7 {
    public final /* synthetic */ C0926Sw A00;

    public T2(C0926Sw c0926Sw) {
        this.A00 = c0926Sw;
    }

    @Override // com.facebook.ads.redexgen.X.O7
    public final void A9l() {
        if (this.A00.A0Y()) {
            this.A00.A0M();
            this.A00.A0V.setToolbarActionMessage("");
            this.A00.A0V.setToolbarActionMode(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.O7
    public final void ABA() {
        this.A00.A0A = false;
        this.A00.A0J.A07();
    }

    @Override // com.facebook.ads.redexgen.X.O7
    public final void ABB() {
        this.A00.A0A = true;
        this.A00.A0J.A06();
    }
}
