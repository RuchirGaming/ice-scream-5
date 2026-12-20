package com.iab.omid.library.vungle.walking.a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class a extends b {
    protected final HashSet<String> a;
    protected final JSONObject b;
    protected final long c;

    public a(b.InterfaceC0150b interfaceC0150b, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(interfaceC0150b);
        this.a = new HashSet<>(hashSet);
        this.b = jSONObject;
        this.c = j;
    }
}
