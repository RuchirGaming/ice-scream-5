package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0906Sc extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C0794Ns A00;

    public C0906Sc(C0794Ns c0794Ns) {
        this.A00 = c0794Ns;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        this.A00.A03();
        if (this.A00.A08) {
            this.A00.A0D.postDelayed(this.A00.A0F, 250L);
        }
    }
}
