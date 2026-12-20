package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cp implements cq<bu> {
    private final cc a = new cc();

    @Override // com.yandex.mobile.ads.impl.cq
    public final /* synthetic */ bu b(arl arlVar) {
        return a(arlVar);
    }

    public static bu a(arl arlVar) {
        String strA = cc.a(arlVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return a(strA);
    }

    private static bu a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Map<String, String> mapA = a(jSONObject);
            if (mapA.isEmpty()) {
                return null;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("networks");
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                bv bvVarB = b(jSONArray.getJSONObject(i));
                if (bvVarB != null) {
                    arrayList.add(bvVarB);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new bu(arrayList, mapA);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static Map<String, String> a(JSONObject jSONObject) throws JSONException {
        try {
            return fh.a(jSONObject, "passback_parameters");
        } catch (JSONException e) {
            throw new JSONException(e.getMessage());
        }
    }

    private static bv b(JSONObject jSONObject) {
        try {
            String strC = fh.c(jSONObject, "adapter");
            Map<String, String> mapA = fh.a(jSONObject, "network_data");
            if (mapA.isEmpty()) {
                return null;
            }
            List<String> listB = fh.b(jSONObject, "click_tracking_urls");
            List<String> listB2 = fh.b(jSONObject, "impression_tracking_urls");
            return new bv.a(strC, mapA).a(listB2).b(listB).c(fh.b(jSONObject, "ad_response_tracking_urls")).a();
        } catch (JSONException unused) {
            return null;
        }
    }
}
