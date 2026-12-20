package com.fyber.inneractive.sdk.f;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c {
    private static final c b = new c();
    final Map<String, f> a = new HashMap();
    private final f c = new e();

    private c() {
    }

    public static c a() {
        return b;
    }

    public final f a(String str) {
        try {
            if (str == null) {
                return this.c;
            }
            f fVar = this.a.get(str);
            if (fVar != null) {
                return fVar;
            }
            d dVar = new d();
            this.a.put(str, dVar);
            return dVar;
        } catch (Exception unused) {
            return this.c;
        }
    }
}
