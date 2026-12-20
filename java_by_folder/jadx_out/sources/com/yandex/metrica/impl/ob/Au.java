package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Au {
    void a(Du du, Lx.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        if (!du.I() || (jSONObjectOptJSONObject = aVar.optJSONObject("socket")) == null) {
            return;
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("seconds_to_live");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("first_delay_seconds", new C1702nq.l().e);
        int iOptInt = jSONObjectOptJSONObject.optInt("launch_delay_seconds", new C1702nq.l().f);
        String strOptString = jSONObjectOptJSONObject.optString(IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY);
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ports");
        if (jOptLong <= 0 || TextUtils.isEmpty(strOptString) || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            int iOptInt2 = jSONArrayOptJSONArray.optInt(i);
            if (iOptInt2 != 0) {
                arrayList.add(Integer.valueOf(iOptInt2));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        du.a(new Pt(jOptLong, strOptString, arrayList, jOptLong2, iOptInt));
    }
}
