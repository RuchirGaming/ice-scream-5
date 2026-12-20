package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ps, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0844Ps extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C0840Po A00;

    public C0844Ps(C0840Po c0840Po) {
        this.A00 = c0840Po;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (!this.A00.A03) {
            C9O c9o = this.A00.A0A;
            final int currentPositionInMillis = this.A00.getCurrentPositionInMillis();
            c9o.A02(new AbstractC0760Mj(currentPositionInMillis) { // from class: com.facebook.ads.redexgen.X.7t
            });
            this.A00.A06.postDelayed(this, this.A00.A00);
        }
    }
}
