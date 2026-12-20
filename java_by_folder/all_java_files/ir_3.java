package com.inmobi.media;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiUnifiedIdKeyStoreInterface.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ir {
    private static final Object a = new Object();
    private static final Object b = new Object();
    private static boolean c = false;
    private static boolean d = false;
    private static JSONObject e = null;
    private static JSONObject f = null;

    public static JSONObject a() {
        synchronized (a) {
            if (c) {
                return e;
            }
            c = true;
            String strB = gp.a(gu.c(), "unified_id_info_store").b("ufids");
            if (strB == null) {
                return null;
            }
            try {
                e = new JSONObject(strB);
            } catch (JSONException unused) {
            }
            return e;
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (a) {
            e = jSONObject;
            c = true;
            Context contextC = gu.c();
            if (contextC != null) {
                if (e == null) {
                    gp.a(contextC, "unified_id_info_store").e("ufids");
                } else {
                    gp.a(contextC, "unified_id_info_store").a("ufids", e.toString());
                }
            }
        }
    }

    public static synchronized void b(JSONObject jSONObject) {
        synchronized (b) {
            f = jSONObject;
            d = true;
            Context contextC = gu.c();
            if (contextC != null) {
                if (f == null) {
                    gp.a(contextC, "unified_id_info_store").e("publisher_provided_unified_id");
                } else {
                    gp.a(contextC, "unified_id_info_store").a("publisher_provided_unified_id", f.toString());
                }
            }
        }
    }

    public static JSONObject b() {
        synchronized (b) {
            if (d) {
                return f;
            }
            d = true;
            String strB = gp.a(gu.c(), "unified_id_info_store").b("publisher_provided_unified_id");
            if (strB == null) {
                return null;
            }
            try {
                f = new JSONObject(strB);
            } catch (JSONException unused) {
            }
            return f;
        }
    }

    public static void c() {
        a();
        b();
    }

    public static void d() {
        d = false;
        c = false;
        a(null);
        b(null);
    }
}
