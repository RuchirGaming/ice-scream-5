package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class V6 implements InterfaceC0585Fi {
    public final int A00;
    public final /* synthetic */ C0496Bk A01;

    public V6(C0496Bk c0496Bk, int i) {
        this.A01 = c0496Bk;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0585Fi
    public final boolean A8U() {
        return this.A01.A0S(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0585Fi
    public final void A9N() throws IOException {
        this.A01.A0Q();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0585Fi
    public final int ADG(AM am, WZ wz, boolean z) {
        return this.A01.A0P(this.A00, am, wz, z);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0585Fi
    public final int AEg(long j) {
        return this.A01.A0O(this.A00, j);
    }
}
