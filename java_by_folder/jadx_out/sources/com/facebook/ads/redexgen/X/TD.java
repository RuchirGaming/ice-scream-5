package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TD implements InterfaceC0780Ne {
    public final /* synthetic */ MU A00;
    public final /* synthetic */ TB A01;

    public TD(TB tb, MU mu) {
        this.A01 = tb;
        this.A00 = mu;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABR(String str) {
        this.A01.A0A.setProgress(100);
        this.A01.A05 = false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABT(String str) {
        this.A01.A05 = true;
        this.A01.A09.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABk(int i) {
        if (this.A01.A05) {
            this.A01.A0A.setProgress(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABp(String str) {
        this.A01.A09.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABr() {
        this.A00.AA3(14);
    }
}
