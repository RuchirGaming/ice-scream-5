package com.facebook.ads.redexgen.X;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class ZA implements InterfaceC03836r<String> {
    public final String A00;
    public final boolean A01;

    public ZA(String str) {
        this.A00 = str;
        this.A01 = Z9.A01().hasSystemFeature(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.InterfaceC03836r
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final JSONObject AEz(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put(this.A00, this.A01);
        return jSONObject;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03836r
    public final boolean A8K(Object obj) {
        ZA za = (ZA) obj;
        return this.A00.equals(za.A00) && this.A01 == za.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03836r
    public final int AEd() {
        return this.A00.getBytes().length + 8;
    }
}
