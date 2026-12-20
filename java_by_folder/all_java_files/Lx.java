package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.tapjoy.TapjoyConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lx {

    public static class a extends JSONObject {
        public a() {
        }

        public Object a(String str, Object obj) {
            try {
                return super.get(str);
            } catch (Throwable unused) {
                return obj;
            }
        }

        public Long b(String str) {
            try {
                return Long.valueOf(getLong(str));
            } catch (Throwable unused) {
                return null;
            }
        }

        public String c(String str) {
            return super.has(str) ? d(str) : "";
        }

        public String d(String str) {
            if (super.has(str)) {
                try {
                    return super.getString(str);
                } catch (Throwable unused) {
                }
            }
            return "";
        }

        public boolean e(String str) {
            try {
                return JSONObject.NULL != super.get(str);
            } catch (Throwable unused) {
                return false;
            }
        }

        public a(String str) throws JSONException {
            super(str);
        }

        public Boolean a(String str) {
            try {
                return Boolean.valueOf(getBoolean(str));
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public static Object a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (obj.getClass().isArray()) {
                int length = Array.getLength(obj);
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    arrayList.add(a(Array.get(obj, i)));
                }
                return new JSONArray((Collection) arrayList);
            }
            if (obj instanceof Collection) {
                Collection collection = (Collection) obj;
                ArrayList arrayList2 = new ArrayList(collection.size());
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList2.add(a(it.next()));
                }
                return new JSONArray((Collection) arrayList2);
            }
            if (!(obj instanceof Map)) {
                return obj;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                String string = entry.getKey().toString();
                if (string != null) {
                    linkedHashMap.put(string, a(entry.getValue()));
                }
            }
            return new JSONObject(linkedHashMap);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String b(Map map) {
        if (C1818sd.c(map)) {
            return null;
        }
        return C1818sd.a(19) ? new JSONObject(map).toString() : a((Object) map).toString();
    }

    public static HashMap<String, String> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return b(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static HashMap<String, String> d(String str) throws JSONException {
        return b(new JSONObject(str));
    }

    public static Long e(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Long.valueOf(jSONObject.getLong(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String f(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return jSONObject.getString(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static JSONObject d(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return jSONObject.getJSONObject(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Integer c(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Integer.valueOf(jSONObject.getInt(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static C1812rx d(JSONObject jSONObject) throws JSONException {
        C1702nq.q qVar = new C1702nq.q();
        return new C1812rx(jSONObject.optInt("tltb", qVar.b), jSONObject.optInt("ttb", qVar.c), jSONObject.optInt("mvcl", qVar.d), jSONObject.optLong("act", qVar.e), jSONObject.optBoolean("rtsc", qVar.f), jSONObject.optBoolean("er", qVar.g), jSONObject.optBoolean("pabd", qVar.h), b(jSONObject.optJSONArray(InneractiveMediationDefs.GENDER_FEMALE)));
    }

    public static List<String> b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        arrayList.add(jSONArray.getString(i));
                    } catch (Throwable unused) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static Xw c(JSONObject jSONObject) throws JSONException {
        C1702nq.e eVar = new C1702nq.e();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("upc");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("uecc");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ucfbc");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ruecc");
        return new Xw(jSONObject.optBoolean("upe", eVar.v), jSONObject.optBoolean("uece", eVar.w), jSONObject.optBoolean("ucfbe", eVar.x), jSONObject.optBoolean("ruece", eVar.B), jSONObjectOptJSONObject == null ? null : d(jSONObjectOptJSONObject), jSONObjectOptJSONObject2 == null ? null : a(jSONObjectOptJSONObject2, C1552ia.b()), jSONObjectOptJSONObject3 == null ? null : a(jSONObjectOptJSONObject3, C1552ia.a()), jSONObjectOptJSONObject4 != null ? a(jSONObjectOptJSONObject4, C1552ia.b()) : null);
    }

    public static HashMap<String, String> b(JSONObject jSONObject) {
        if (JSONObject.NULL.equals(jSONObject)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static Float b(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Float.valueOf((float) jSONObject.getDouble(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        return map.isEmpty() ? "" : b(map);
    }

    private static JSONArray b(List<C1916vx> list) {
        JSONArray jSONArray = new JSONArray();
        for (C1916vx c1916vx : list) {
            try {
                jSONArray.put(new JSONObject().put("ft", c1916vx.a.f).put("fv", c1916vx.b));
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }

    public static Map<String, String> a(String str) {
        if (str == null) {
            return null;
        }
        if (str.isEmpty()) {
            return new HashMap();
        }
        return c(str);
    }

    public static String a(List<String> list) {
        if (C1818sd.b(list)) {
            return null;
        }
        if (C1818sd.a(19)) {
            return new JSONArray((Collection) list).toString();
        }
        return a((Object) list).toString();
    }

    private static List<C1916vx> b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new C1916vx(C1916vx.a.a(jSONObject.getInt("ft")), jSONObject.optString("fv")));
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    public static JSONObject a(JSONObject jSONObject, Ed ed) throws JSONException {
        jSONObject.put("lat", ed.getLatitude());
        jSONObject.put("lon", ed.getLongitude());
        jSONObject.putOpt("timestamp", Long.valueOf(ed.getTime()));
        jSONObject.putOpt("precision", ed.hasAccuracy() ? Float.valueOf(ed.getAccuracy()) : null);
        jSONObject.putOpt("direction", ed.hasBearing() ? Float.valueOf(ed.getBearing()) : null);
        jSONObject.putOpt("speed", ed.hasSpeed() ? Float.valueOf(ed.getSpeed()) : null);
        jSONObject.putOpt("altitude", ed.hasAltitude() ? Double.valueOf(ed.getAltitude()) : null);
        jSONObject.putOpt(IronSourceConstants.EVENTS_PROVIDER, C1662md.c(ed.getProvider(), null));
        jSONObject.putOpt("original_provider", ed.a());
        return jSONObject;
    }

    public static Boolean a(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Boolean.valueOf(jSONObject.getBoolean(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static JSONObject a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        JSONObject jSONObjectD = d(jSONObject, str);
        return jSONObjectD == null ? jSONObject2 : jSONObjectD;
    }

    public static boolean a(JSONObject jSONObject, String str, boolean z) {
        Boolean boolA = a(jSONObject, str);
        return boolA == null ? z : boolA.booleanValue();
    }

    public static byte[] a(JSONObject jSONObject, String str, byte[] bArr) {
        String strF = f(jSONObject, str);
        if (strF == null) {
            return bArr;
        }
        try {
            return C1662md.e(strF);
        } catch (Throwable unused) {
            return bArr;
        }
    }

    public static List<String> a(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    public static JSONArray a(Collection<Vu> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            Iterator<Vu> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(a(it.next()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject a(Vu vu) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cell_id", vu.b());
        jSONObject.put("signal_strength", vu.p());
        jSONObject.put("lac", vu.e());
        jSONObject.put(TapjoyConstants.TJC_DEVICE_COUNTRY_CODE, vu.k());
        jSONObject.put("operator_id", vu.l());
        jSONObject.put("operator_name", vu.n());
        jSONObject.put("is_connected", vu.q());
        jSONObject.put("cell_type", vu.c());
        jSONObject.put("pci", vu.o());
        jSONObject.put("last_visible_time_offset", vu.d());
        jSONObject.put("lte_rsrq", vu.h());
        jSONObject.put("lte_rssnr", vu.j());
        jSONObject.put("arfcn", vu.a());
        jSONObject.put("lte_rssi", vu.i());
        jSONObject.put("lte_bandwidth", vu.f());
        jSONObject.put("lte_cqi", vu.g());
        return jSONObject;
    }

    public static JSONObject a() throws JSONException {
        return new JSONObject().put("stat_sending", new JSONObject().put("disabled", true));
    }

    public static JSONObject a(Xw xw) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("upe", xw.a).put("uece", xw.b).put("ruece", xw.d).put("ucfbe", xw.c);
        C1812rx c1812rx = xw.e;
        JSONObject jSONObjectPutOpt = jSONObjectPut.putOpt("upc", c1812rx == null ? null : a(c1812rx));
        Zw zw = xw.f;
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("uecc", zw == null ? null : a(zw));
        Zw zw2 = xw.h;
        JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("ruecc", zw2 == null ? null : a(zw2));
        Zw zw3 = xw.g;
        return jSONObjectPutOpt3.putOpt("ucfbc", zw3 != null ? a(zw3) : null);
    }

    private static JSONObject a(C1812rx c1812rx) throws JSONException {
        return new JSONObject().put("tltb", c1812rx.a).put("ttb", c1812rx.b).put("mvcl", c1812rx.c).put("act", c1812rx.d).put("rtsc", c1812rx.e).put("er", c1812rx.f).put("pabd", c1812rx.g).put(InneractiveMediationDefs.GENDER_FEMALE, b(c1812rx.h));
    }

    private static JSONObject a(Zw zw) throws JSONException {
        return new JSONObject().put("tsc", zw.a).put("rtsc1", zw.b).put("tvc", zw.c).put("tsc1", zw.d).put("ic", zw.e).put("ncvc", zw.f).put("tlc", zw.g).put("vh", zw.h).put("if", zw.i).put("tltb", zw.j).put("ttb", zw.k).put("mec", zw.l).put("mfcl", zw.m).put(InneractiveMediationDefs.GENDER_FEMALE, b(zw.n));
    }

    private static Zw a(JSONObject jSONObject, C1702nq.p pVar) {
        return new Zw(jSONObject.optBoolean("tsc", pVar.b), jSONObject.optBoolean("rtsc1", pVar.c), jSONObject.optBoolean("tvc", pVar.d), jSONObject.optBoolean("tsc1", pVar.e), jSONObject.optBoolean("ic", pVar.j), jSONObject.optBoolean("ncvc", pVar.k), jSONObject.optBoolean("tlc", pVar.l), jSONObject.optBoolean("vh", pVar.m), jSONObject.optBoolean("if", pVar.o), jSONObject.optInt("tltb", pVar.f), jSONObject.optInt("ttb", pVar.g), jSONObject.optInt("mec", pVar.h), jSONObject.optInt("mfcl", pVar.i), b(jSONObject.optJSONArray(InneractiveMediationDefs.GENDER_FEMALE)));
    }

    public static JSONObject a(Ra ra) {
        JSONObject jSONObject = new JSONObject();
        if (ra != null) {
            try {
                jSONObject.put("ID", ra.a).put("STATUS", ra.b.a()).put("ERROR_EXPLANATION", ra.c);
            } catch (Throwable unused) {
            }
        }
        return jSONObject;
    }

    public static Ra a(JSONObject jSONObject) {
        return new Ra(f(jSONObject, "ID"), Na.a(f(jSONObject, "STATUS")), f(jSONObject, "ERROR_EXPLANATION"));
    }
}
