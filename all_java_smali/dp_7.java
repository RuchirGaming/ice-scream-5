package com.my.target;

import com.ironsource.mediationsdk.AuctionDataUtils;
import com.my.target.common.models.VideoData;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dp {
    private dp() {
    }

    private void a(JSONObject jSONObject, cr crVar) {
        crVar.s(jSONObject.optInt("connectionTimeout", crVar.bY()));
        int iOptInt = jSONObject.optInt("maxBannersShow", crVar.bZ());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        crVar.t(iOptInt);
    }

    public static dp cR() {
        return new dp();
    }

    public void a(JSONObject jSONObject, co coVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS);
        if (jSONObjectOptJSONObject != null) {
            for (cr<VideoData> crVar : coVar.bS()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(crVar.getName());
                if (jSONObjectOptJSONObject2 != null) {
                    a(jSONObjectOptJSONObject2, crVar);
                }
            }
        }
    }
}
