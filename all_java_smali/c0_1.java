package com.adcolony.sdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class c0 {
    private String a;
    private JSONObject b;

    c0(JSONObject jSONObject) {
        try {
            this.b = jSONObject;
            this.a = jSONObject.getString("m_type");
        } catch (JSONException e) {
            new z.a().a("JSON Error in ADCMessage constructor: ").a(e.toString()).a(z.j);
        }
    }

    c0 a() {
        return a((JSONObject) null);
    }

    JSONObject b() {
        return this.b;
    }

    String c() {
        return this.a;
    }

    void d() {
        a.a(this.a, this.b);
    }

    c0 a(String str) {
        return a(x.b(str));
    }

    void b(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    c0 a(JSONObject jSONObject) {
        try {
            c0 c0Var = new c0("reply", this.b.getInt("m_origin"), jSONObject);
            c0Var.b.put("m_id", this.b.getInt("m_id"));
            return c0Var;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCMessage's createReply(): ").a(e.toString()).a(z.j);
            return new c0("JSONException", 0);
        }
    }

    void b(String str) {
        this.a = str;
    }

    c0(String str, int i) {
        try {
            this.a = str;
            JSONObject jSONObject = new JSONObject();
            this.b = jSONObject;
            jSONObject.put("m_target", i);
        } catch (JSONException e) {
            new z.a().a("JSON Error in ADCMessage constructor: ").a(e.toString()).a(z.j);
        }
    }

    c0(String str, int i, String str2) {
        try {
            this.a = str;
            JSONObject jSONObjectB = x.b(str2);
            this.b = jSONObjectB;
            jSONObjectB.put("m_target", i);
        } catch (JSONException e) {
            new z.a().a("JSON Error in ADCMessage constructor: ").a(e.toString()).a(z.j);
        }
    }

    c0(String str, int i, JSONObject jSONObject) {
        try {
            this.a = str;
            jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
            this.b = jSONObject;
            jSONObject.put("m_target", i);
        } catch (JSONException e) {
            new z.a().a("JSON Error in ADCMessage constructor: ").a(e.toString()).a(z.j);
        }
    }
}
