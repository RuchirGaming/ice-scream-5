package com.my.target;

import com.ironsource.mediationsdk.AuctionDataUtils;
import com.my.target.common.models.AudioData;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dq {
    private dq() {
    }

    private void a(JSONObject jSONObject, cr crVar) {
        crVar.s(jSONObject.optInt("connectionTimeout", crVar.bY()));
        int iOptInt = jSONObject.optInt("maxBannersShow", crVar.bZ());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        crVar.t(iOptInt);
    }

    public static dq cS() {
        return new dq();
    }

    public void a(JSONObject jSONObject, cp cpVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS);
        if (jSONObjectOptJSONObject != null) {
            for (cr<AudioData> crVar : cpVar.bV()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(crVar.getName());
                if (jSONObjectOptJSONObject2 != null) {
                    a(jSONObjectOptJSONObject2, crVar);
                }
            }
        }
    }
}
