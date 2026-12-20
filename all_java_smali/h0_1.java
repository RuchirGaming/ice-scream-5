package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class h0 {
    private static final String c = "version";
    private static final String d = "streams";
    private final int a;
    private final List<a> b = new ArrayList();

    static class a {
        private static final String j = "stream";
        private static final String k = "table_name";
        private static final String l = "max_rows";
        private static final String m = "event_types";
        private static final String n = "request_types";
        private static final String o = "columns";
        private static final String p = "indexes";
        private static final String q = "ttl";
        private static final String r = "queries";
        private static final int s = 10000;
        private final String a;
        private final String b;
        private final int c;
        private final String[] d;
        private final String[] e;
        private final d h;
        private final List<b> f = new ArrayList();
        private final List<c> g = new ArrayList();
        private final Map<String, String> i = new HashMap();

        a(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.getString(j);
            this.b = jSONObject.getString(k);
            this.c = jSONObject.optInt(l, 10000);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(m);
            this.d = jSONArrayOptJSONArray != null ? x.a(jSONArrayOptJSONArray) : new String[0];
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(n);
            this.e = jSONArrayOptJSONArray2 != null ? x.a(jSONArrayOptJSONArray2) : new String[0];
            for (JSONObject jSONObject2 : x.b(jSONObject.getJSONArray(o))) {
                this.f.add(new b(jSONObject2));
            }
            for (JSONObject jSONObject3 : x.b(jSONObject.getJSONArray(p))) {
                this.g.add(new c(jSONObject3, this.b));
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(q);
            this.h = jSONObjectOptJSONObject != null ? new d(jSONObjectOptJSONObject) : null;
            JSONObject jSONObject4 = jSONObject.getJSONObject(r);
            Iterator<String> itKeys = jSONObject4.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.i.put(next, jSONObject4.getString(next));
            }
        }

        int d() {
            return this.c;
        }

        String e() {
            return this.a;
        }

        Map<String, String> f() {
            return this.i;
        }

        String[] g() {
            return this.e;
        }

        String h() {
            return this.b;
        }

        d i() {
            return this.h;
        }

        List<b> a() {
            return this.f;
        }

        String[] b() {
            return this.d;
        }

        List<c> c() {
            return this.g;
        }
    }

    static class b {
        private static final String d = "name";
        private static final String e = "type";
        private static final String f = "default";
        private final String a;
        private final String b;
        private final Object c;

        static class a {
            static final String a = "TEXT";
            static final String b = "INTEGER";
            static final String c = "REAL";

            a() {
            }
        }

        b(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.getString("name");
            this.b = jSONObject.getString("type");
            this.c = !jSONObject.isNull("default") ? jSONObject.get("default") : null;
        }

        Object a() {
            return this.c;
        }

        String b() {
            return this.a;
        }

        String c() {
            return this.b;
        }
    }

    static class c {
        private static final String c = "name";
        private static final String d = "columns";
        private final String a;
        private final String[] b;

        c(JSONObject jSONObject, String str) throws JSONException {
            this.a = str + "_" + jSONObject.getString("name");
            this.b = x.a(jSONObject.getJSONArray(d));
        }

        String[] a() {
            return this.b;
        }

        String b() {
            return this.a;
        }
    }

    static class d {
        private static final String c = "seconds";
        private static final String d = "column";
        private final long a;
        private final String b;

        d(JSONObject jSONObject) throws JSONException {
            this.a = jSONObject.getLong(c);
            this.b = jSONObject.getString(d);
        }

        String a() {
            return this.b;
        }

        long b() {
            return this.a;
        }
    }

    h0(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.getInt("version");
        for (JSONObject jSONObject2 : x.b(jSONObject.getJSONArray(d))) {
            this.b.add(new a(jSONObject2));
        }
    }

    static h0 a(JSONObject jSONObject) {
        try {
            return new h0(jSONObject);
        } catch (JSONException unused) {
            return null;
        }
    }

    int b() {
        return this.a;
    }

    List<a> a() {
        return this.b;
    }

    a b(String str) {
        if (str.isEmpty()) {
            return null;
        }
        for (a aVar : this.b) {
            for (String str2 : aVar.d) {
                if (Objects.equals(str, str2)) {
                    return aVar;
                }
            }
            for (String str3 : aVar.e) {
                if (Objects.equals(str, str3)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    a a(String str) {
        if (str.isEmpty()) {
            return null;
        }
        for (a aVar : this.b) {
            if (Objects.equals(str, aVar.a)) {
                return aVar;
            }
        }
        return null;
    }
}
