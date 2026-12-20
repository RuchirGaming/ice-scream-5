package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class F8 extends AbstractC1252cS {

    @Nullable
    public View A00;
    public C0544Dr A01;

    public F8(C0544Dr c0544Dr, C02521o c02521o) {
        super(c0544Dr, c02521o);
        this.A01 = c0544Dr;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0J() {
        if (this.A00 != null) {
            this.A01.A0D().A3l();
            this.A06.A0E(this.A00);
        } else {
            this.A01.A0D().A3m();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0L(InterfaceC02250n interfaceC02250n, AnonymousClass94 anonymousClass94, AnonymousClass92 anonymousClass92, C02531p c02531p) {
        this.A01.A0D().A3f();
        C1287d1 c1287d1 = (C1287d1) interfaceC02250n;
        C1255cV c1255cV = new C1255cV(this, c02531p, c1287d1);
        A0C().postDelayed(c1255cV, anonymousClass94.A05().A05());
        c1287d1.A0C(this.A01, this.A08, this.A07.A06, new C1254cU(this, c1255cV), c02531p);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0O(String str) {
        this.A01.A0D().A3k(str != null);
        super.A0O(str);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1252cS
    public final void A0R(boolean z) {
        super.A0R(z);
        this.A00 = null;
    }
}
