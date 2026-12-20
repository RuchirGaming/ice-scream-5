package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YC implements InterfaceC03766k {
    public final /* synthetic */ YA A00;
    public final /* synthetic */ List A01;

    public YC(YA ya, List list) {
        this.A00 = ya;
        this.A01 = list;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        HashMap map = new HashMap();
        for (C03756j c03756j : this.A01) {
            if (c03756j.A02()) {
                String str = (String) c03756j.A01();
                YB systemProperty = new YB(str);
                map.put(str, systemProperty);
            }
        }
        return this.A00.A02(map);
    }
}
