package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TM implements InterfaceC0738Ln {
    public int A00;
    public final InterfaceC0738Ln A01;

    public TM(InterfaceC0738Ln interfaceC0738Ln, int i) {
        this.A01 = interfaceC0738Ln;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void AD2(String str) {
        if (this.A00 > 0) {
            this.A01.AD2(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void flush() {
        this.A01.flush();
    }
}
