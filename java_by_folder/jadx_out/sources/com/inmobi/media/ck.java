package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OrientationProperties.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ck {
    private static String e = ck.class.getSimpleName();
    public String b = "none";
    public String c = "right";
    public boolean a = true;
    public String d = null;

    public static ck a(String str, ck ckVar) {
        ck ckVar2 = new ck();
        ckVar2.d = str;
        try {
            JSONObject jSONObject = new JSONObject(str);
            ckVar2.b = jSONObject.optString("forceOrientation", ckVar.b);
            ckVar2.a = jSONObject.optBoolean("allowOrientationChange", ckVar.a);
            ckVar2.c = jSONObject.optString("direction", ckVar.c);
            if (!ckVar2.b.equals("portrait") && !ckVar2.b.equals("landscape")) {
                ckVar2.b = "none";
            }
            if (ckVar2.c.equals("left") || ckVar2.c.equals("right")) {
                return ckVar2;
            }
            ckVar2.c = "right";
            return ckVar2;
        } catch (JSONException unused) {
            return null;
        }
    }
}
