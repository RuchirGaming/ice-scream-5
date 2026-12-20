package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class YI implements InterfaceC03766k {
    public final /* synthetic */ EnumC03726g A00;
    public final /* synthetic */ YG A01;
    public final /* synthetic */ List A02;

    public YI(YG yg, List list, EnumC03726g enumC03726g) {
        this.A01 = yg;
        this.A02 = list;
        this.A00 = enumC03726g;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03766k
    public final AbstractC03916z A5G() {
        HashMap map = new HashMap();
        for (C03756j c03756j : this.A02) {
            if (c03756j.A02()) {
                String str = (String) c03756j.A01();
                YH systemSettings = new YH(this.A01.A00, str, this.A00);
                map.put(str, systemSettings);
            }
        }
        return this.A01.A03((HashMap<String, YH>) map);
    }
}
