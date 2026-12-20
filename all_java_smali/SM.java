package com.facebook.ads.redexgen.X;

import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class SM implements InterfaceC0780Ne {
    public final /* synthetic */ SK A00;

    public SM(SK sk) {
        this.A00 = sk;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABR(String str) {
        this.A00.A0I = false;
        this.A00.A0C.setProgress(100);
        M5.A0N(this.A00.A0C, 8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABT(String str) {
        this.A00.A0I = true;
        M5.A0N(this.A00.A0C, 0);
        this.A00.A0B.setUrl(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABk(int i) {
        if (this.A00.A0I) {
            this.A00.A0C.setProgress(i);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    public final void ABp(String str) {
        this.A00.A0B.setTitle(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0780Ne
    @RequiresApi(api = 26)
    public final void ABr() {
        this.A00.A0E.A09().AA3(14);
    }
}
