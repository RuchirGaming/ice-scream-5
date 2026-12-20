package com.iab.omid.library.ironsrc.walking.a;

import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class a extends b {
    protected final HashSet<String> a;
    protected final JSONObject b;
    protected final long c;

    public a(b.InterfaceC0147b interfaceC0147b, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(interfaceC0147b);
        this.a = new HashSet<>(hashSet);
        this.b = jSONObject;
        this.c = j;
    }
}
