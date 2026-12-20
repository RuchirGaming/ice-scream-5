package com.yandex.metrica.impl.ob;

import com.unity3d.ads.metadata.MediationMetaData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1483fm {
    private final String a;
    private final int b;
    private final boolean c;

    public C1483fm(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.getString("name");
        this.c = jSONObject.getBoolean("required");
        this.b = jSONObject.optInt(MediationMetaData.KEY_VERSION, -1);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", this.a).put("required", this.c);
        int i = this.b;
        if (i != -1) {
            jSONObjectPut.put(MediationMetaData.KEY_VERSION, i);
        }
        return jSONObjectPut;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1483fm.class != obj.getClass()) {
            return false;
        }
        C1483fm c1483fm = (C1483fm) obj;
        if (this.b != c1483fm.b || this.c != c1483fm.c) {
            return false;
        }
        String str = this.a;
        String str2 = c1483fm.a;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.b) * 31) + (this.c ? 1 : 0);
    }

    public C1483fm(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public C1483fm(String str, boolean z) {
        this(str, -1, z);
    }
}
