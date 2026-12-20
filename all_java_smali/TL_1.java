package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class TL implements InterfaceC0738Ln {
    public final C0737Lm A00;
    public final InterfaceC0738Ln A01;

    public TL(InterfaceC0738Ln interfaceC0738Ln, int i, int i2) {
        this.A01 = interfaceC0738Ln;
        this.A00 = new C0737Lm(i, i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void AD2(String str) {
        this.A00.A04(str);
        if (this.A00.A02() != null && C0740Lp.A08(this.A00)) {
            this.A01.AD2(this.A00.A02());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0738Ln
    public final void flush() {
        this.A00.A03();
        while (this.A00.A02() != null) {
            if (C0740Lp.A08(this.A00)) {
                this.A01.AD2(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}
