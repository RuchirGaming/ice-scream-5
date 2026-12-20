package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class XU implements QM {
    public final /* synthetic */ C7E A00;

    public XU(C7E c7e) {
        this.A00 = c7e;
    }

    @Override // com.facebook.ads.redexgen.X.QM
    public final void AAM() {
        try {
            this.A00.A00.put(true);
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.facebook.ads.redexgen.X.QM
    public final void AAV() {
        try {
            this.A00.A00.put(false);
        } catch (InterruptedException unused) {
        }
    }
}
