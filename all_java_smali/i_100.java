package com.fyber.inneractive.sdk.config.a;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class i implements d {
    boolean a;
    private Set<Long> b = new HashSet();

    public i(JSONArray jSONArray, boolean z) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                long jOptLong = jSONArray.optLong(i);
                if (jOptLong != 0) {
                    this.b.add(Long.valueOf(jOptLong));
                }
            }
        }
        this.a = z;
    }

    @Override // com.fyber.inneractive.sdk.config.a.d
    public final boolean a(e eVar) {
        if (this.b.isEmpty() || eVar == null || eVar.b == null) {
            return false;
        }
        Iterator<Long> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().equals(eVar.b)) {
                return !this.a;
            }
        }
        return this.a;
    }

    public final String toString() {
        return String.format("%s - %s include: %b", "pub_id", this.b, Boolean.valueOf(this.a));
    }
}
