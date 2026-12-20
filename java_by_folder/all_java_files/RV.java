package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RV extends QY {
    public final /* synthetic */ JT A00;
    public final /* synthetic */ C0750Lz A01;
    public final /* synthetic */ PE A02;
    public final /* synthetic */ RT A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public RV(RT rt, String str, PE pe, JT jt, Map map, C0750Lz c0750Lz) {
        this.A03 = rt;
        this.A04 = str;
        this.A02 = pe;
        this.A00 = jt;
        this.A05 = map;
        this.A01 = c0750Lz;
    }

    @Override // com.facebook.ads.redexgen.X.QY
    public final void A03() {
        if (!this.A03.A01.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A07.get(this.A02.A02())) {
            this.A00.A8v(this.A04, new C0796Nu(this.A05).A03(this.A03.A02).A02(this.A01).A05());
            this.A03.A07.put(this.A02.A02(), true);
        }
    }
}
