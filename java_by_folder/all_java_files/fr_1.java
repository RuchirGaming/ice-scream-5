package com.tapjoy.internal;

import com.tapjoy.TapjoyLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class fr {
    private static final String b = fr.class.getSimpleName();
    public final Map<String, Object> a = new HashMap();
    private final Map<String, gh.a> c = new HashMap();

    protected fr(String str, String str2, String str3) {
        this.a.put("placement", str);
        this.a.put("placement_type", str2);
        this.a.put("content_type", str3);
    }

    protected final gh.a a(String str, Map<String, Object> map, Map<String, Long> map2) {
        gh.a aVarB = gh.e(str).a().a(this.a).a(map).b(map2);
        this.c.put(str, aVarB);
        return aVarB;
    }

    protected final gh.a b(String str, Map<String, Object> map, Map<String, Long> map2) {
        gh.a aVarA = a(str);
        if (aVarA == null) {
            TapjoyLog.e(b, "Error when calling endTrackingEvent -- " + str + " tracking has not been started.");
        } else {
            aVarA.a(this.a).a(map).b(map2).b().c();
        }
        return aVarA;
    }

    private gh.a a(String str) {
        if (ag.a(str)) {
            return null;
        }
        return this.c.remove(str);
    }

    public final void a(String str, Object obj) {
        this.a.put(str, obj);
    }

    public final void c() {
        this.c.clear();
    }

    public final gh.a a() {
        return a("Content.rendered", null, null);
    }

    public final gh.a b() {
        return b("Content.rendered", null, null);
    }
}
