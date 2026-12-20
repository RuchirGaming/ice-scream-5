package com.adcolony.sdk;

import java.io.IOException;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class x {
    x() {
    }

    static JSONObject a(String str, String str2) {
        String str3;
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2 + ": " + e.toString();
            }
            new z.a().a(str3).a(z.j);
            return new JSONObject();
        }
    }

    static JSONObject b() {
        return new JSONObject();
    }

    static Object c(JSONArray jSONArray, int i) {
        Object objOpt = jSONArray.opt(i);
        return objOpt == null ? Boolean.FALSE : objOpt;
    }

    static String d(JSONArray jSONArray, int i) {
        return jSONArray.optString(i);
    }

    static int e(JSONObject jSONObject, String str) {
        return jSONObject.optInt(str);
    }

    static long f(JSONObject jSONObject, String str) {
        return jSONObject.optLong(str);
    }

    static JSONObject g(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    static Object h(JSONObject jSONObject, String str) {
        Object objOpt = jSONObject.opt(str);
        return objOpt == null ? Boolean.FALSE : objOpt;
    }

    static String i(JSONObject jSONObject, String str) {
        return jSONObject.optString(str);
    }

    static boolean j(JSONObject jSONObject, String str) {
        try {
            a.c().m().a(str, jSONObject.toString(), false);
            return true;
        } catch (IOException e) {
            new z.a().a("IOException in ADCJSON's saveObject: ").a(e.toString()).a(z.j);
            return false;
        }
    }

    static JSONObject b(String str) {
        return a(str, (String) null);
    }

    static double d(JSONObject jSONObject, String str) {
        return jSONObject.optDouble(str, 0.0d);
    }

    static void e(JSONArray jSONArray, int i) {
        jSONArray.put(i);
    }

    static JSONObject b(JSONArray jSONArray, int i) {
        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    static boolean c(JSONObject jSONObject, String str) {
        return jSONObject.optBoolean(str);
    }

    static JSONArray b(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        return jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
    }

    static JSONObject c(String str) {
        try {
            return a(a.c().m().a(str, false).toString(), "loadObject from filepath " + str);
        } catch (IOException e) {
            new z.a().a("IOException in ADCJSON's loadObject: ").a(e.toString()).a(z.j);
            return b();
        }
    }

    static boolean b(JSONObject jSONObject, String str, int i) {
        try {
            jSONObject.put(str, i);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putInteger(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + i).a(z.j);
            return false;
        }
    }

    static JSONArray a() {
        return new JSONArray();
    }

    static JSONArray a(String str) {
        try {
            return new JSONArray(str);
        } catch (JSONException e) {
            new z.a().a(e.toString()).a(z.j);
            return new JSONArray();
        }
    }

    static boolean b(JSONObject jSONObject, String str, long j) {
        try {
            jSONObject.put(str, j);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putLong(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + j).a(z.j);
            return false;
        }
    }

    static JSONObject a(JSONArray jSONArray, int i) {
        try {
            return jSONArray.getJSONObject(i);
        } catch (JSONException e) {
            new z.a().a(e.toString()).a(z.j);
            return new JSONObject();
        }
    }

    static boolean b(JSONObject jSONObject, String str, boolean z) {
        try {
            jSONObject.put(str, z);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putBoolean(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + z).a(z.j);
            return false;
        }
    }

    static int a(JSONObject jSONObject, String str, int i) {
        return jSONObject.optInt(str, i);
    }

    static long a(JSONObject jSONObject, String str, long j) {
        return jSONObject.optLong(str, j);
    }

    static boolean a(JSONObject jSONObject, String str, boolean z) {
        return jSONObject.optBoolean(str, z);
    }

    static boolean a(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putString(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + str2).a(z.j);
            return false;
        }
    }

    static void b(JSONArray jSONArray, String str) {
        jSONArray.put(str);
    }

    static JSONObject[] b(JSONArray jSONArray) {
        JSONObject[] jSONObjectArr = new JSONObject[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            jSONObjectArr[i] = b(jSONArray, i);
        }
        return jSONObjectArr;
    }

    static boolean a(JSONObject jSONObject, String str, JSONArray jSONArray) {
        try {
            jSONObject.put(str, jSONArray);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putArray(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + jSONArray).a(z.j);
            return false;
        }
    }

    static boolean a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        try {
            jSONObject.put(str, jSONObject2);
            return true;
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCJSON putObject(): ").a(e.toString()).a(" with key: " + str).a(" and value: " + jSONObject2).a(z.j);
            return false;
        }
    }

    static boolean a(JSONObject jSONObject, String str, double d) {
        try {
            jSONObject.put(str, d);
            return true;
        } catch (JSONException unused) {
            new z.a().a("JSON error in ADCJSON putDouble(): ").a(" with key: " + str).a(" and value: " + d).a(z.j);
            return false;
        }
    }

    static void a(JSONArray jSONArray, boolean z) {
        jSONArray.put(z);
    }

    static void a(JSONArray jSONArray, Object obj) {
        jSONArray.put(obj);
    }

    static String[] a(JSONArray jSONArray) {
        String[] strArr = new String[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            strArr[i] = d(jSONArray, i);
        }
        return strArr;
    }

    static JSONArray a(String[] strArr) {
        JSONArray jSONArrayA = a();
        for (String str : strArr) {
            b(jSONArrayA, str);
        }
        return jSONArrayA;
    }

    static boolean a(JSONArray jSONArray, String str) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (d(jSONArray, i).equals(str)) {
                return true;
            }
        }
        return false;
    }

    static boolean a(JSONObject jSONObject, String str) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            if (str.equals(itKeys.next())) {
                return true;
            }
        }
        return false;
    }

    static JSONArray a(JSONArray jSONArray, String[] strArr, boolean z) {
        for (String str : strArr) {
            if (!z || !a(jSONArray, str)) {
                b(jSONArray, str);
            }
        }
        return jSONArray;
    }

    static JSONObject a(JSONObject... jSONObjectArr) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.get(next));
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return jSONObjectArr.length > 0 ? jSONObjectArr[0] : new JSONObject();
        }
    }
}
