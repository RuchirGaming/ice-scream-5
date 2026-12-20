package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class WP implements InterfaceC0512Cb {
    @Override // com.facebook.ads.redexgen.X.InterfaceC0512Cb
    public final void A5S(Format format) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0512Cb
    public final int AE3(CQ cq, int i, boolean z) throws InterruptedException, IOException {
        int iAEe = cq.AEe(i);
        if (iAEe == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        return iAEe;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0512Cb
    public final void AE4(IV iv, int i) {
        iv.A0Z(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0512Cb
    public final void AE5(long j, int i, int i2, int i3, C0511Ca c0511Ca) {
    }
}
