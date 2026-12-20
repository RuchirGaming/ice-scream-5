package com.yodo1.sdk.kit;

import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes4.dex */
@Deprecated
public class JsonUtils {

    public static class WrapJSONObject extends JSONObject {
        public WrapJSONObject(String str) {
            super(str);
        }

        @Override // org.json.JSONObject
        public Object get(String str) {
            return opt(str);
        }

        @Override // org.json.JSONObject
        public Object opt(String str) {
            Object objOpt = super.opt(str);
            if (objOpt == null || objOpt == JSONObject.NULL) {
                return null;
            }
            return objOpt;
        }
    }

    public static WrapJSONObject toJSONObject(String str) {
        return new WrapJSONObject(str);
    }
}
