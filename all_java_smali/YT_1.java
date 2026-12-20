package com.facebook.ads.redexgen.X;

import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YT implements InterfaceC03766k {
    public final /* synthetic */ YQ A00;

    public YT(YQ yq) {
        this.A00 = yq;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        if (this.A00.A04 != null) {
            ArrayList arrayList = new ArrayList();
            int iMin = Math.min(this.A00.A04.length, this.A00.A03.A0U());
            for (int i = 0; i < iMin; i++) {
                arrayList.add(this.A00.A04[i].name);
            }
            return this.A00.A0E(arrayList);
        }
        return this.A00.A07(EnumC03876v.A07);
    }
}
