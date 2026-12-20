package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UM implements HQ {
    public final int A00;

    @Nullable
    public final HO A01;
    public final HQ A02;
    public final HQ A03;
    public final InterfaceC0643Hq A04;

    @Nullable
    public final InterfaceC0645Hs A05;

    public UM(InterfaceC0643Hq interfaceC0643Hq, HQ hq, HQ hq2, HO ho, int i, InterfaceC0645Hs interfaceC0645Hs) {
        this.A04 = interfaceC0643Hq;
        this.A03 = hq;
        this.A02 = hq2;
        this.A01 = ho;
        this.A00 = i;
        this.A05 = interfaceC0645Hs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.HQ
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final UN A4C() {
        InterfaceC0643Hq interfaceC0643Hq = this.A04;
        HR hrA4C = this.A03.A4C();
        HR hrA4C2 = this.A02.A4C();
        HO ho = this.A01;
        return new UN(interfaceC0643Hq, hrA4C, hrA4C2, ho != null ? ho.createDataSink() : null, this.A00, this.A05);
    }
}
