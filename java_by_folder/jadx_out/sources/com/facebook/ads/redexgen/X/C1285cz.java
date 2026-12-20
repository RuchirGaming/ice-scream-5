package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1285cz extends AbstractRunnableC0722Kv {
    public final /* synthetic */ C1284cy A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ Map A02;

    public C1285cz(C1284cy c1284cy, Map map, Map map2) {
        this.A00 = c1284cy;
        this.A02 = map;
        this.A01 = map2;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0722Kv
    public final void A06() {
        if (!TextUtils.isEmpty(this.A00.A0N)) {
            HashMap map = new HashMap();
            map.putAll(this.A02);
            map.putAll(this.A01);
            if (this.A00.A0F != null) {
                this.A00.A0F.A9B(this.A00.A0N, map);
            }
        }
    }
}
