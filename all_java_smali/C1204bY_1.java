package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1204bY implements InterfaceC02953g {
    public final /* synthetic */ C0569Eq A00;

    public C1204bY(C0569Eq c0569Eq) {
        this.A00 = c0569Eq;
    }

    private final void A00(C02963h c02963h) {
        int i = c02963h.A00;
        if (i == 1) {
            this.A00.A06.A1Q(this.A00, c02963h.A02, c02963h.A01);
            return;
        }
        if (i == 2) {
            this.A00.A06.A1R(this.A00, c02963h.A02, c02963h.A01);
        } else if (i == 4) {
            this.A00.A06.A1T(this.A00, c02963h.A02, c02963h.A01, c02963h.A03);
        } else {
            if (i != 8) {
                return;
            }
            this.A00.A06.A1S(this.A00, c02963h.A02, c02963h.A01, 1);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final AbstractC03194e A5N(int i) {
        AbstractC03194e abstractC03194eA1G = this.A00.A1G(i, true);
        if (abstractC03194eA1G == null || this.A00.A01.A0K(abstractC03194eA1G.A0H)) {
            return null;
        }
        return abstractC03194eA1G;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void A9K(int i, int i2, Object obj) {
        this.A00.A1f(i, i2, obj);
        this.A00.A0H = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void A9d(int i, int i2) {
        this.A00.A1c(i, i2);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void A9e(int i, int i2) {
        this.A00.A1d(i, i2);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void A9f(int i, int i2) {
        this.A00.A1g(i, i2, true);
        C0569Eq c0569Eq = this.A00;
        c0569Eq.A0G = true;
        c0569Eq.A0s.A00 += i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void A9g(int i, int i2) {
        this.A00.A1g(i, i2, false);
        this.A00.A0G = true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void AAJ(C02963h c02963h) {
        A00(c02963h);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC02953g
    public final void AAL(C02963h c02963h) {
        A00(c02963h);
    }
}
