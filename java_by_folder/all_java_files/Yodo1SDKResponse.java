package com.yodo1.android.ops.net;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Yodo1SDKResponse {
    private int a;
    private boolean b;
    private JSONObject c;
    private String d;
    private int e;
    private String f;

    public Yodo1SDKResponse(int i, boolean z) {
        this.a = i;
        this.b = z;
        this.e = 0;
    }

    public Yodo1SDKResponse(int i, boolean z, int i2) {
        this.a = i;
        this.b = z;
        this.e = i2;
    }

    public int getErrorCode() {
        return this.e;
    }

    public String getMessage() {
        return this.f;
    }

    public String getRawData() {
        return this.d;
    }

    public int getRequestType() {
        return this.a;
    }

    public JSONObject getResponse() {
        return this.c;
    }

    public String getResponseString() {
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        return this.d;
    }

    public boolean isSuccess() {
        return this.b;
    }

    public void setErrorCode(int i) {
        this.e = i;
    }

    public void setMessage(String str) {
        this.f = str;
    }

    public void setRawData(String str) {
        this.d = str;
    }

    public void setResponse(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public void setSuccess(boolean z) {
        this.b = z;
    }
}
