package com.my.target;

import android.content.Context;
import android.util.Pair;
import com.ironsource.mediationsdk.AuctionDataUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dx {
    private dx(bp bpVar, a aVar, Context context) {
    }

    private void b(JSONObject jSONObject, ct ctVar) {
        ctVar.setTitle(jSONObject.optString("title", ctVar.getTitle()));
        ctVar.B(jSONObject.optString("icon_hd", ctVar.ck()));
        ctVar.C(jSONObject.optString("bubble_icon_hd", ctVar.cl()));
        ctVar.D(jSONObject.optString("label_icon_hd", ctVar.cm()));
        ctVar.E(jSONObject.optString("goto_app_icon_hd", ctVar.cn()));
        ctVar.F(jSONObject.optString("item_highlight_icon", ctVar.co()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("icon_status");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    ctVar.cj().add(new Pair<>(jSONObjectOptJSONObject.optString("value"), jSONObjectOptJSONObject.optString("icon_hd")));
                }
            }
        }
    }

    public static dx g(bp bpVar, a aVar, Context context) {
        return new dx(bpVar, aVar, context);
    }

    public void a(JSONObject jSONObject, ct ctVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS);
        if (jSONObjectOptJSONObject != null) {
            b(jSONObjectOptJSONObject, ctVar);
        }
    }
}
