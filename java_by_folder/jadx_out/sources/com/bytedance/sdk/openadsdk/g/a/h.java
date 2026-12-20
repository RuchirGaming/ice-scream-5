package com.bytedance.sdk.openadsdk.g.a;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DataConverterActual.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class h {
    private l a;

    static h a(l lVar) {
        return new h(lVar);
    }

    private h(l lVar) {
        this.a = lVar;
    }

    <T> T a(String str, Type type) throws JSONException {
        a(str);
        if (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) new JSONObject(str);
        }
        return (T) this.a.a(str, type);
    }

    <T> String a(T t) {
        String string;
        if (t == null) {
            return JsonUtils.EMPTY_JSON;
        }
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            string = t.toString();
        } else {
            string = this.a.a(t);
        }
        a(string);
        return string;
    }

    private static void a(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        i.a(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n " + str));
    }
}
