package com.tapjoy.internal;

import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyURLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class fz {
    String a;
    String b;
    String c;
    TapjoyURLConnection d;
    private Map<String, String> e = new HashMap();
    private boolean f;

    public fz(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.a = str;
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.e.put(next, jSONObject.optString(next));
        }
        this.b = jSONObject2.optString(TJAdUnitConstants.String.BEACON_SHOW_PATH);
        this.c = jSONObject2.optString("error");
        this.d = new TapjoyURLConnection();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tapjoy.internal.fz$1] */
    public final void a() {
        if (js.c(this.b) || this.f) {
            return;
        }
        this.f = true;
        final HashMap map = new HashMap(this.e);
        new Thread() { // from class: com.tapjoy.internal.fz.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                super.run();
                fz.this.d.getResponseFromURL(fz.this.a + fz.this.b, (Map<String, String>) null, (Map<String, String>) null, map);
            }
        }.start();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.tapjoy.internal.fz$2] */
    public final void a(String str) {
        if (js.c(this.c)) {
            return;
        }
        final HashMap map = new HashMap(this.e);
        map.put("error", str);
        new Thread() { // from class: com.tapjoy.internal.fz.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                fz.this.d.getResponseFromURL(fz.this.a + fz.this.c, (Map<String, String>) null, (Map<String, String>) null, map);
            }
        }.start();
    }
}
