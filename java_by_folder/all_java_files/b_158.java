package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.aj;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class b {
    public String a;
    protected Map<String, String> b;
    protected com.fyber.inneractive.sdk.m.d c;
    protected aj d;

    public abstract boolean b();

    public abstract void d();

    b(Map<String, String> map, com.fyber.inneractive.sdk.m.d dVar, aj ajVar) {
        this.b = map;
        this.d = ajVar;
        this.c = dVar;
    }

    protected final int a(String str) {
        String str2 = this.b.get(str);
        if (str2 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(str2, 10);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final String b(String str) {
        return this.b.get(str);
    }

    protected final boolean c(String str) {
        return "true".equals(this.b.get(str));
    }
}
