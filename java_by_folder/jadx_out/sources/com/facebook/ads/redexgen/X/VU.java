package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class VU implements InterfaceC0530Dd {
    public final IU A00 = new IU(new byte[4]);
    public final /* synthetic */ VS A01;

    public VU(VS vs) {
        this.A01 = vs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A46(IV iv) {
        if (iv.A0E() != 0) {
            return;
        }
        iv.A0Z(7);
        int iA04 = iv.A04() / 4;
        for (int i = 0; i < iA04; i++) {
            iv.A0a(this.A00, 4);
            int iA05 = this.A00.A04(16);
            this.A00.A08(3);
            if (iA05 == 0) {
                this.A00.A08(13);
            } else {
                int iA06 = this.A00.A04(13);
                this.A01.A06.put(iA06, new VX(new VT(this.A01, iA06)));
                VS.A01(this.A01);
            }
        }
        if (this.A01.A05 != 2) {
            this.A01.A06.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0530Dd
    public final void A8C(C0660Ih c0660Ih, CR cr, C0536Dj c0536Dj) {
    }
}
