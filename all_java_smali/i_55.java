package com.fyber.inneractive.sdk.config.b;

import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i {
    public Boolean a;
    public Integer b;
    public Integer c;
    public Skip d;
    public Boolean e;
    public TapAction f;
    public Orientation g;
    public Integer h;
    public Integer i;
    public UnitDisplayType j;
    public List<Integer> k = new ArrayList();

    public static i a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        i iVar = new i();
        Integer numValueOf = Integer.valueOf(jSONObject.optInt("maxBitrate", Integer.MIN_VALUE));
        Integer numValueOf2 = Integer.valueOf(jSONObject.optInt("minBitrate", Integer.MIN_VALUE));
        Integer numValueOf3 = Integer.valueOf(jSONObject.optInt("pivotBitrate", Integer.MIN_VALUE));
        Integer numValueOf4 = Integer.valueOf(jSONObject.optInt("padding", Integer.MIN_VALUE));
        if (numValueOf.intValue() == Integer.MIN_VALUE) {
            numValueOf = null;
        }
        iVar.b = numValueOf;
        if (numValueOf2.intValue() == Integer.MIN_VALUE) {
            numValueOf2 = null;
        }
        iVar.c = numValueOf2;
        iVar.d = Skip.fromValue(Integer.valueOf(jSONObject.optInt(Tracker.Events.CREATIVE_SKIP, Integer.MIN_VALUE)));
        iVar.e = jSONObject.has("muted") ? Boolean.valueOf(jSONObject.optBoolean("muted", true)) : null;
        iVar.a = jSONObject.has("autoPlay") ? Boolean.valueOf(jSONObject.optBoolean("autoPlay", true)) : null;
        iVar.g = Orientation.fromValue(jSONObject.optString("orientation"));
        iVar.f = TapAction.fromValue(jSONObject.optString("tap"));
        if (numValueOf3.intValue() == Integer.MIN_VALUE) {
            numValueOf3 = null;
        }
        iVar.h = numValueOf3;
        iVar.i = numValueOf4.intValue() != Integer.MIN_VALUE ? numValueOf4 : null;
        iVar.j = UnitDisplayType.fromValue(jSONObject.optString("unitDisplayType"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filterApi");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                int iOptInt = jSONArrayOptJSONArray.optInt(i, Integer.MIN_VALUE);
                if (iOptInt != Integer.MIN_VALUE) {
                    iVar.k.add(Integer.valueOf(iOptInt));
                }
            }
        }
        return iVar;
    }
}
