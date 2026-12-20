package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TP implements InterfaceC0738Ln {
    public int A00;
    public final InterfaceC0738Ln A01;
    public final InterfaceC0738Ln A02;

    public TP(InterfaceC0738Ln interfaceC0738Ln, int i, InterfaceC0738Ln interfaceC0738Ln2) {
        this.A01 = interfaceC0738Ln;
        this.A00 = i;
        this.A02 = interfaceC0738Ln2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void AD2(String str) {
        if (this.A00 > 0) {
            this.A01.AD2(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AD2(str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void flush() {
        this.A02.flush();
    }
}
