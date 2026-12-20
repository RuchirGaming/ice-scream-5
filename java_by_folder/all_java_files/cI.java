package com.facebook.ads.redexgen.X;

import android.os.Message;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class cI extends AbstractRunnableC0710Ki {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC1241cG A01;

    public cI(AbstractC1241cG abstractC1241cG, Message message) {
        this.A01 = abstractC1241cG;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0710Ki
    public final void A01() {
        this.A01.A04.A7r(this.A00);
    }
}
