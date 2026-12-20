package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AH {
    public int A00;
    public int A01;
    public AT A02;
    public boolean A03;

    public AH() {
    }

    public /* synthetic */ AH(AE ae) {
        this();
    }

    public final void A03(int i) {
        this.A01 += i;
    }

    public final void A04(int i) {
        if (this.A03 && this.A00 != 4) {
            I6.A03(i == 4);
        } else {
            this.A03 = true;
            this.A00 = i;
        }
    }

    public final void A05(AT at) {
        this.A02 = at;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(AT at) {
        return at != this.A02 || this.A01 > 0 || this.A03;
    }
}
