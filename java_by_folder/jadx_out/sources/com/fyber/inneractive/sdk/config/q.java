package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.Track;
import com.fyber.inneractive.sdk.util.ae;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class q implements ae.a {
    public Set<Track> a = null;

    @Override // com.fyber.inneractive.sdk.util.ae.a
    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Set<Track> set = this.a;
        if (set != null) {
            Iterator<Track> it = set.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        ae.a(jSONObject, "track", jSONArray);
        return jSONObject;
    }
}
