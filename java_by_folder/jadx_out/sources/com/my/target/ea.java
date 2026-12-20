package com.my.target;

import com.ironsource.mediationsdk.AuctionDataUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ea {
    private ea() {
    }

    private void b(JSONObject jSONObject, cu cuVar) {
        cuVar.u(jSONObject.optBoolean("hasAdditionalAds", cuVar.cq()));
    }

    public static ea cT() {
        return new ea();
    }

    public void a(JSONObject jSONObject, cu cuVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS);
        if (jSONObjectOptJSONObject != null) {
            b(jSONObjectOptJSONObject, cuVar);
        }
    }
}
