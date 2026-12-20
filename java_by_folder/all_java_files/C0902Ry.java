package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ry, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0902Ry implements LR {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC0722Kv A01;
    public final /* synthetic */ AbstractC0899Rv A02;

    public C0902Ry(AbstractC0899Rv abstractC0899Rv, int i, AbstractRunnableC0722Kv abstractRunnableC0722Kv) {
        this.A02 = abstractC0899Rv;
        this.A00 = i;
        this.A01 = abstractRunnableC0722Kv;
    }

    @Override // com.facebook.ads.redexgen.X.LR
    public final void AAB() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.X.LR
    public final void ABj(float f) {
        this.A02.A07.setProgress(100.0f * (1.0f - (f / this.A00)));
    }
}
