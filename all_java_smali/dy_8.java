package com.tapjoy.internal;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class dy extends dz {
    protected final HashSet<String> a;
    protected final JSONObject b;
    protected final long c;

    public dy(dz.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.a = new HashSet<>(hashSet);
        this.b = jSONObject;
        this.c = j;
    }
}
