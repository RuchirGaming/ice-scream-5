package com.yandex.metrica.impl.ob;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
@Deprecated
public class C1723ol {
    private final C1697nl a;
    private final C1775ql b;
    private final long c;
    private final boolean d;
    private final long e;

    public C1723ol(JSONObject jSONObject, long j) throws JSONException {
        this.a = new C1697nl(jSONObject.optString("device_id", null), jSONObject.optString("device_id_hash", null));
        if (jSONObject.has("device_snapshot_key")) {
            this.b = new C1775ql(jSONObject.optString("device_snapshot_key", null));
        } else {
            this.b = null;
        }
        this.c = jSONObject.optLong("last_elections_time", -1L);
        this.d = d();
        this.e = j;
    }

    private boolean d() {
        return this.c > -1 && System.currentTimeMillis() - this.c < 604800000;
    }

    public C1775ql a() {
        return this.b;
    }

    public C1697nl b() {
        return this.a;
    }

    public String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("device_id", this.a.a);
        jSONObject.put("device_id_hash", this.a.b);
        C1775ql c1775ql = this.b;
        if (c1775ql != null) {
            jSONObject.put("device_snapshot_key", c1775ql.b());
        }
        jSONObject.put("last_elections_time", this.c);
        return jSONObject.toString();
    }

    public String toString() {
        return "Credentials{mIdentifiers=" + this.a + ", mDeviceSnapshot=" + this.b + ", mLastElectionsTime=" + this.c + ", mFresh=" + this.d + ", mLastModified=" + this.e + '}';
    }

    public C1723ol(C1697nl c1697nl, C1775ql c1775ql, long j) {
        this.a = c1697nl;
        this.b = c1775ql;
        this.c = j;
        this.d = d();
        this.e = -1L;
    }
}
