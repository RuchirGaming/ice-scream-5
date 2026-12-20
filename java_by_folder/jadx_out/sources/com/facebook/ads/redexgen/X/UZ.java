package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UZ implements HQ {
    public final InterfaceC0639Hm<? super C0956Ua> A00;

    public UZ() {
        this(null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.FileDataSource> */
    public UZ(InterfaceC0639Hm<? super C0956Ua> interfaceC0639Hm) {
        this.A00 = interfaceC0639Hm;
    }

    @Override // com.facebook.ads.redexgen.X.HQ
    public final HR A4C() {
        return new C0956Ua(this.A00);
    }
}
