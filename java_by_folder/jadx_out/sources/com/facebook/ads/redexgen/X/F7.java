package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F7 extends AbstractC1252cS {
    public F7(XT xt, C02521o c02521o) {
        super(xt, c02521o);
    }

    private InterfaceC02350x A00(Runnable runnable) {
        return new C1250cQ(this, runnable);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0J() {
        ((C1286d0) this.A01).A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0L(InterfaceC02250n interfaceC02250n, AnonymousClass94 anonymousClass94, AnonymousClass92 anonymousClass92, C02531p c02531p) {
        C1286d0 c1286d0 = (C1286d0) interfaceC02250n;
        C1251cR c1251cR = new C1251cR(this, c02531p, c1286d0);
        A0C().postDelayed(c1251cR, anonymousClass94.A05().A05());
        c1286d0.A0A(this.A0B, A00(c1251cR), c02531p, this.A07.A09, this.A07.A03, this.A07.A04, this.A07.A01);
    }

    public final AnonymousClass16 A0T() {
        return ((C1286d0) this.A01).A09();
    }
}
