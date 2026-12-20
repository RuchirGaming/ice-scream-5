package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class OT extends C9P<C04077t> {
    public final /* synthetic */ C7x A00;

    public OT(C7x c7x) {
        this.A00 = c7x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C9P
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final void A03(C04077t c04077t) {
        int iA00 = c04077t.A00();
        if (this.A00.A00 > 0 && iA00 == this.A00.A0B.getDuration() && this.A00.A0B.getDuration() > this.A00.A00) {
            return;
        }
        this.A00.A0c(iA00);
    }

    @Override // com.facebook.ads.redexgen.X.C9P
    public final Class<C04077t> A01() {
        return C04077t.class;
    }
}
