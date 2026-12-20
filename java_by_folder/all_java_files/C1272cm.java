package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1272cm implements InterfaceC0795Nt {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC1271cl A01;
    public final /* synthetic */ C0939Tj A02;

    public C1272cm(AbstractC1271cl abstractC1271cl, int i, C0939Tj c0939Tj) {
        this.A01 = abstractC1271cl;
        this.A00 = i;
        this.A02 = c0939Tj;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0795Nt
    public final void AAi(boolean z) {
        if (this.A00 == 0) {
            this.A02.A1X(this.A01.A04);
        }
        this.A02.A1a(z, true);
    }
}
