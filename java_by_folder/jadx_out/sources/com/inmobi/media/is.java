package com.inmobi.media;

import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UnifiedIDUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class is {
    public static boolean a(JSONObject jSONObject) {
        boolean z;
        JSONArray jSONArray;
        try {
            if (!jSONObject.has("ufids") || (jSONArray = jSONObject.getJSONArray("ufids")) == null || jSONArray.length() == 0) {
                z = true;
            } else {
                z = true;
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        z &= System.currentTimeMillis() <= jSONArray.getJSONObject(i).getLong("expiry");
                    } catch (JSONException unused) {
                    }
                }
            }
        } catch (JSONException unused2) {
        }
        return !z;
    }

    public static boolean b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        try {
            JSONArray jSONArray = jSONObject.has("ufids") ? jSONObject.getJSONArray("ufids") : null;
            return jSONObject == null || jSONArray == null || jSONArray.length() == 0;
        } catch (JSONException unused) {
        }
    }

    public static String a() {
        if (c() || b()) {
            return null;
        }
        HashMap map = new HashMap();
        JSONObject jSONObjectB = ir.b();
        if (jSONObjectB != null) {
            Iterator<String> itKeys = jSONObjectB.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (jSONObjectB.get(next) != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("src", next);
                        jSONObject.put("envelope", jSONObjectB.get(next));
                        map.put(next, jSONObject);
                    }
                } catch (JSONException unused) {
                }
            }
        }
        JSONObject jSONObjectA = ir.a();
        if (jSONObjectA != null) {
            try {
                if (jSONObjectA.has("ufids")) {
                    JSONArray jSONArray = jSONObjectA.getJSONArray("ufids");
                    boolean z = false;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getJSONObject(i).getString("src");
                        String string2 = jSONArray.getJSONObject(i).getString("envelope");
                        if (System.currentTimeMillis() > jSONArray.getJSONObject(i).getLong("expiry")) {
                            z = true;
                        } else if (string != null && string2 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("src", string);
                            jSONObject2.put("envelope", string2);
                            map.put(string, jSONObject2);
                        }
                    }
                    if (z) {
                        InMobiUnifiedIdService.a((InMobiUnifiedIdInterface) null);
                    }
                }
            } catch (JSONException unused2) {
            }
        }
        if (map.size() <= 0) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            jSONArray2.put((JSONObject) it.next());
        }
        return jSONArray2.toString();
    }

    public static boolean b() {
        Boolean boolF = hx.a().f();
        boolean z = boolF == null || boolF.booleanValue();
        if (z) {
            InMobiUnifiedIdService.reset();
        }
        return z;
    }

    public static boolean c() {
        id.a();
        boolean z = !id.f().enabled;
        if (z) {
            InMobiUnifiedIdService.reset();
        }
        return z;
    }

    public static void a(final InMobiUnifiedIdInterface inMobiUnifiedIdInterface, final JSONObject jSONObject, final Error error) {
        byte bA = a(error);
        if (bA >= 0) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.EVENTS_ERROR_CODE, Byte.valueOf(bA));
            gr.a().a("FetchCallbackFailure ", map);
        }
        if (inMobiUnifiedIdInterface != null) {
            ip.a().a(new Runnable() { // from class: com.inmobi.media.is.1
                @Override // java.lang.Runnable
                public final void run() {
                    inMobiUnifiedIdInterface.onFetchCompleted(jSONObject, error);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    private static byte a(Error error) {
        byte b;
        if (error != null) {
            String message = error.getMessage();
            int iHashCode = message.hashCode();
            if (iHashCode != -783021760) {
                if (iHashCode == 2016561529 && message.equals(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT)) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (message.equals(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT)) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0) {
                return (byte) 93;
            }
            if (b == 1) {
                return (byte) 94;
            }
        }
        return (byte) -1;
    }

    public static JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObjectA = ir.a();
        if (jSONObjectA != null && jSONObjectA.has("ufids")) {
            try {
                JSONArray jSONArray2 = jSONObjectA.getJSONArray("ufids");
                if (jSONArray2 != null) {
                    for (int i = 0; i < jSONArray2.length(); i++) {
                        String string = jSONArray2.getJSONObject(i).getString("src");
                        String string2 = jSONArray2.getJSONObject(i).getString(InAppPurchaseMetaData.KEY_SIGNATURE);
                        boolean z = System.currentTimeMillis() > jSONArray2.getJSONObject(i).getLong("expiry");
                        if (string != null && string2 != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("src", string);
                            jSONObject.put(InAppPurchaseMetaData.KEY_SIGNATURE, string2);
                            jSONObject.put("expired", z);
                            jSONArray.put(jSONObject);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    public static JSONObject c(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            try {
                if (jSONObject.has("ufids")) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("ufids");
                    int i = 0;
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i2);
                        if (System.currentTimeMillis() < jSONObject3.getLong("expiry")) {
                            jSONArray.put(i, jSONObject3);
                            i++;
                        }
                    }
                }
            } catch (JSONException unused) {
                return null;
            }
        }
        if (jSONArray.length() <= 0) {
            return null;
        }
        jSONObject2.put("ufids", jSONArray);
        return jSONObject;
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        HashMap map = new HashMap();
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray3 = new JSONArray();
        if (jSONObject2 != null) {
            try {
                if (jSONObject2.has("ufids") && (jSONArray = jSONObject2.getJSONArray("ufids")) != null) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        map.put(jSONArray.getJSONObject(i).getString("src"), jSONArray.getJSONObject(i));
                    }
                }
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null && jSONObject.has("ufids") && (jSONArray2 = jSONObject.getJSONArray("ufids")) != null) {
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                map.put(jSONArray2.getJSONObject(i2).getString("src"), jSONArray2.getJSONObject(i2));
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            jSONArray3.put((JSONObject) it.next());
        }
        jSONObject3.put("ufids", jSONArray3);
        return jSONObject3;
    }
}
