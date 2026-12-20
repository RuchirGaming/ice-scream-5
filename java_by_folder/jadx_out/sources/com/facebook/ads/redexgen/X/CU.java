package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class CU {
    public final IV A00 = new IV(10);

    @Nullable
    public final Metadata A00(CQ cq, @Nullable EF ef) throws InterruptedException, IOException {
        int i = 0;
        Metadata metadataA0O = null;
        while (true) {
            try {
                cq.ACp(this.A00.A00, 0, 10);
                this.A00.A0Y(0);
                if (this.A00.A0G() != VH.A03) {
                    break;
                }
                this.A00.A0Z(3);
                int iA0D = this.A00.A0D();
                int i2 = iA0D + 10;
                if (metadataA0O == null) {
                    byte[] bArr = new byte[i2];
                    byte[] id3Data = this.A00.A00;
                    System.arraycopy(id3Data, 0, bArr, 0, 10);
                    cq.ACp(bArr, 10, iA0D);
                    metadataA0O = new VH(ef).A0O(bArr, i2);
                } else {
                    cq.A3J(iA0D);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        cq.ADr();
        cq.A3J(i);
        return metadataA0O;
    }
}
