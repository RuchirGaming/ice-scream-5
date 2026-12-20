package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2G, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C2G extends B3 {
    public final int A00;
    public final int A01;
    public final InterfaceC0639Hm<? super HR> A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.DataSource> */
    public C2G(String str, InterfaceC0639Hm<? super HR> interfaceC0639Hm) {
        this(str, interfaceC0639Hm, 8000, 8000, false);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.DataSource> */
    public C2G(String str, InterfaceC0639Hm<? super HR> interfaceC0639Hm, int i, int i2, boolean z) {
        this.A03 = str;
        this.A02 = interfaceC0639Hm;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.B3
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final B4 A01(C0628Hb c0628Hb) {
        return new B4(this.A03, null, this.A02, this.A00, this.A01, this.A04, c0628Hb);
    }
}
