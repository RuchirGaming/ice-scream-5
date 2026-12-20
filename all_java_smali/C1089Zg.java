package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1089Zg implements InterfaceC03766k {
    public final /* synthetic */ C1086Zd A00;

    public C1089Zg(C1086Zd c1086Zd) {
        this.A00 = c1086Zd;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A00 != null) {
            C1086Zd c1086Zd = this.A00;
            return c1086Zd.A08(c1086Zd.A00.getName());
        }
        return this.A00.A07(EnumC03876v.A06);
    }
}
