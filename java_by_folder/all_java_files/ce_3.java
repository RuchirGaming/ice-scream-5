package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExpandProperties.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ce {
    private static final String d = ce.class.getSimpleName();
    public boolean b;
    public String c;
    public boolean a = false;
    private boolean e = true;

    public ce() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", hj.a().a);
            jSONObject.put("height", hj.a().b);
            jSONObject.put("useCustomClose", this.a);
            jSONObject.put("isModal", this.e);
        } catch (JSONException unused) {
        }
        this.c = jSONObject.toString();
    }

    public static ce a(String str) {
        ce ceVar = new ce();
        ceVar.c = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            ceVar.e = true;
            if (jSONObject.has("useCustomClose")) {
                ceVar.b = true;
            }
            ceVar.a = jSONObject.optBoolean("useCustomClose", false);
        } catch (JSONException unused) {
        }
        return ceVar;
    }
}
