package com.yodo1.nohttp.rest;

import com.yodo1.nohttp.Headers;
import com.yodo1.nohttp.RequestMethod;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
public class JsonObjectRequest extends Request<JSONObject> {
    public JsonObjectRequest(String str) {
        this(str, RequestMethod.GET);
    }

    public JsonObjectRequest(String str, RequestMethod requestMethod) {
        super(str, requestMethod);
        setAccept("application/json");
    }

    @Override // com.yodo1.nohttp.rest.Request
    public JSONObject parseResponse(Headers headers, byte[] bArr) {
        return new JSONObject(StringRequest.parseResponseString(headers, bArr));
    }
}
