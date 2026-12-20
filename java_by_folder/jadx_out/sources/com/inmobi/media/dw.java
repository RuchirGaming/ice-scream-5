package com.inmobi.media;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmidNativeTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dw extends bt {
    private static final String i = dw.class.getSimpleName();
    public final String g;
    public final String h;

    public dw(String str, String str2, String str3, String str4, Map<String, String> map) {
        super(str3, 0, str4, map);
        this.h = str;
        this.g = str2;
    }

    @Override // com.inmobi.media.bt
    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.a);
            jSONObject.put("url", this.b);
            jSONObject.put("eventType", this.d);
            jSONObject.put("eventId", this.c);
            if (!TextUtils.isEmpty(this.h)) {
                jSONObject.put("vendorKey", this.h);
            }
            if (!TextUtils.isEmpty(this.g)) {
                jSONObject.put("verificationParams", this.g);
            }
            Map map = this.e;
            if (map == null) {
                map = new HashMap();
            }
            jSONObject.put("extras", hb.a((Map<String, String>) map, ","));
            return jSONObject.toString();
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }
}
