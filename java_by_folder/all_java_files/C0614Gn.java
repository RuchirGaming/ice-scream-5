package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0614Gn implements RF {
    @Override // com.facebook.ads.redexgen.X.RF
    public final long A4d() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.X.RF
    public final void AEi(Object obj, long j) throws InterruptedException {
        obj.wait(j);
    }
}
