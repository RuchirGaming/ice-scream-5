package com.bytedance.sdk.adnet.b;

import com.bytedance.sdk.adnet.core.m;
import com.ironsource.sdk.constants.Events;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonObjectRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class f extends g<JSONObject> {
    public f(int i, String str, JSONObject jSONObject, m.a<JSONObject> aVar) {
        this(i, str, jSONObject == null ? null : jSONObject.toString(), aVar);
    }

    public f(int i, String str, String str2, m.a<JSONObject> aVar) {
        super(i, str, str2, aVar);
    }

    @Override // com.bytedance.sdk.adnet.b.g, com.bytedance.sdk.adnet.core.Request
    protected m<JSONObject> a(com.bytedance.sdk.adnet.core.i iVar) {
        try {
            return m.a(new JSONObject(new String(iVar.b, com.bytedance.sdk.adnet.d.c.a(iVar.c, Events.CHARSET_FORMAT))), com.bytedance.sdk.adnet.d.c.a(iVar));
        } catch (UnsupportedEncodingException e) {
            return m.a(new com.bytedance.sdk.adnet.err.e(e, 604));
        } catch (JSONException e2) {
            return m.a(new com.bytedance.sdk.adnet.err.e(e2, 605));
        }
    }
}
