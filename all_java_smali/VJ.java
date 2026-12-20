package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class VJ implements E3 {
    @Override // com.facebook.ads.redexgen.X.E3
    public final Metadata A4f(C0516Cp c0516Cp) {
        ByteBuffer buffer = c0516Cp.A01;
        byte[] bArrArray = buffer.array();
        int size = buffer.limit();
        IV iv = new IV(bArrArray, size);
        String strA0Q = iv.A0Q();
        String strA0Q2 = iv.A0Q();
        long jA0M = iv.A0M();
        long timescale = C0664Il.A0F(iv.A0M(), 1000000L, jA0M);
        long presentationTimeUs = iv.A0M();
        long id = C0664Il.A0F(presentationTimeUs, 1000L, jA0M);
        return new Metadata(new EventMessage(strA0Q, strA0Q2, id, iv.A0M(), Arrays.copyOfRange(bArrArray, iv.A06(), size), timescale));
    }
}
