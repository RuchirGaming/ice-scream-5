package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0896Rs extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C04248p A00;

    public C0896Rs(C04248p c04248p) {
        this.A00 = c04248p;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (this.A00.A00 != null) {
            this.A00.A00.A0Z();
        }
        this.A00.A07.setToolbarActionMode(this.A00.getCloseButtonStyle());
        this.A00.A05.set(true);
    }
}
