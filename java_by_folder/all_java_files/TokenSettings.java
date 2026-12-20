package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TokenSettings {
    private ArrayList<String> tokenOptInKeyParams = new ArrayList<>();
    private JSONObject tokenGenericParams = null;

    TokenSettings() {
    }

    public ArrayList<String> getOptInKeyParamsTokenArray() {
        return this.tokenOptInKeyParams;
    }

    public void addOptInKeyParam(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.tokenOptInKeyParams.add(str);
    }

    public void setGenericParams(JSONObject jSONObject) {
        this.tokenGenericParams = jSONObject;
    }

    public JSONObject getGenericParams() {
        return this.tokenGenericParams;
    }
}
