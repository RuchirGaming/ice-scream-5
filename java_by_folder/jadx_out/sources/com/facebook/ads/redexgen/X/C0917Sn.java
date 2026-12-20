package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0917Sn implements InterfaceC0781Nf {
    public final /* synthetic */ NW A00;

    public C0917Sn(NW nw) {
        this.A00 = nw;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0781Nf
    public final void A9y(boolean z) {
        if (this.A00.A07 && this.A00.A00 != null) {
            this.A00.A00.setEnabled(z);
            this.A00.A00.setAlpha(z ? 1.0f : 0.3f);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0781Nf
    public final void AAc(boolean z) {
        if (this.A00.A07 && this.A00.A02 != null) {
            this.A00.A02.setEnabled(z);
            this.A00.A02.setAlpha(z ? 1.0f : 0.3f);
        }
    }
}
