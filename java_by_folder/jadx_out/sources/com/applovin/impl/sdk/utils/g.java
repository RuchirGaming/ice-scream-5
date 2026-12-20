package com.applovin.impl.sdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import com.applovin.impl.sdk.r;
import com.google.android.exoplayer2.C;
import com.ironsource.mediationsdk.AuctionDataUtils;
import com.ironsource.network.ConnectivityService;
import com.tapjoy.TapjoyConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class g {
    private static final int[] a = {7, 4, 2, 1, 11};
    private static final int[] b = {5, 6, 10, 3, 9, 8, 14};
    private static final int[] c = {15, 12, 13};
    private static final int[] d = {20};

    public static String a(InputStream inputStream, com.applovin.impl.sdk.k kVar) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) kVar.a(com.applovin.impl.sdk.c.b.cY)).intValue()];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return byteArrayOutputStream.toString(C.UTF8_NAME);
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static String a(String str, com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aP), str, kVar);
    }

    public static String a(String str, String str2, com.applovin.impl.sdk.k kVar) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        return str + str2;
    }

    public static JSONObject a(JSONObject jSONObject) throws JSONException {
        return (JSONObject) jSONObject.getJSONArray("results").get(0);
    }

    public static void a(int i, com.applovin.impl.sdk.k kVar) {
        com.applovin.impl.sdk.c.c cVarI = kVar.I();
        if (i == 401) {
            cVarI.a(com.applovin.impl.sdk.c.b.V, "");
            cVarI.a(com.applovin.impl.sdk.c.b.X, "");
            cVarI.a();
            r.i("AppLovinSdk", "SDK key \"" + kVar.x() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            return;
        }
        if (i == 418) {
            cVarI.a((com.applovin.impl.sdk.c.b<?>) com.applovin.impl.sdk.c.b.U, (Object) true);
            cVarI.a();
            return;
        }
        if (i < 400 || i >= 500) {
            if (i != -1 || !((Boolean) kVar.a(com.applovin.impl.sdk.c.b.W)).booleanValue()) {
                return;
            }
        } else if (!((Boolean) kVar.a(com.applovin.impl.sdk.c.b.W)).booleanValue()) {
            return;
        }
        kVar.k();
    }

    public static void a(JSONObject jSONObject, boolean z, com.applovin.impl.sdk.k kVar) {
        kVar.af().a(jSONObject, z);
    }

    public static boolean a() {
        return a((String) null);
    }

    private static boolean a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo networkInfoB = b(context);
        if (networkInfoB != null) {
            return networkInfoB.isConnected();
        }
        return false;
    }

    public static boolean a(String str) {
        if (f.e()) {
            return (!f.f() || TextUtils.isEmpty(str)) ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() : NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        return true;
    }

    private static NetworkInfo b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    public static String b(String str, com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aQ), str, kVar);
    }

    public static void c(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string)) {
            kVar.a(com.applovin.impl.sdk.c.d.y, string);
            kVar.z().c("ConnectionUtils", "Updated persisted data");
        }
    }

    public static void d(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        try {
            if (jSONObject.has(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS)) {
                com.applovin.impl.sdk.c.c cVarI = kVar.I();
                if (jSONObject.isNull(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS)) {
                    return;
                }
                cVarI.a(jSONObject.getJSONObject(AuctionDataUtils.AUCTION_RESPONSE_KEY_SETTINGS));
                cVarI.a();
            }
        } catch (JSONException e) {
            kVar.z().b("ConnectionUtils", "Unable to parse settings out of API response", e);
        }
    }

    public static Map<String, String> e(com.applovin.impl.sdk.k kVar) {
        String str;
        HashMap map = new HashMap();
        String strX = (String) kVar.a(com.applovin.impl.sdk.c.b.X);
        if (!StringUtils.isValidString(strX)) {
            if (!((Boolean) kVar.a(com.applovin.impl.sdk.c.b.em)).booleanValue()) {
                strX = kVar.x();
                str = TapjoyConstants.TJC_API_KEY;
            }
            map.putAll(Utils.stringifyObjectMap(kVar.T().h()));
            return map;
        }
        str = "device_token";
        map.put(str, strX);
        map.putAll(Utils.stringifyObjectMap(kVar.T().h()));
        return map;
    }

    public static void e(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(kVar.J()).edit();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, null);
                if (object != null) {
                    com.applovin.impl.sdk.c.e.a(next, object, (SharedPreferences) null, editorEdit);
                }
            }
            editorEdit.apply();
        }
    }

    public static String f(com.applovin.impl.sdk.k kVar) {
        NetworkInfo networkInfoB = b(kVar.J());
        if (networkInfoB == null) {
            return "unknown";
        }
        int type = networkInfoB.getType();
        int subtype = networkInfoB.getSubtype();
        if (type == 1) {
            return "wifi";
        }
        if (type != 0) {
            return "unknown";
        }
        if (a(subtype, a)) {
            return "2g";
        }
        if (a(subtype, b)) {
            return ConnectivityService.NETWORK_TYPE_3G;
        }
        if (a(subtype, c)) {
            return "4g";
        }
        return a(subtype, d) ? "5g" : TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
    }

    public static void f(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "zones", null);
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        kVar.Z().a(jSONArray);
    }

    public static String g(com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aN), ((Boolean) kVar.a(com.applovin.impl.sdk.c.b.dg)).booleanValue() ? "5.0/ad" : "4.0/ad", kVar);
    }

    public static void g(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "zones", null);
        if (jSONArray != null) {
            kVar.Z().b(jSONArray);
        }
    }

    public static String h(com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aO), ((Boolean) kVar.a(com.applovin.impl.sdk.c.b.dg)).booleanValue() ? "5.0/ad" : "4.0/ad", kVar);
    }

    public static void h(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "variables", (JSONObject) null);
        if (jSONObject2 != null) {
            kVar.w().updateVariables(jSONObject2);
        }
    }

    public static String i(com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aT), "1.0/variable_config", kVar);
    }

    public static String j(com.applovin.impl.sdk.k kVar) {
        return a((String) kVar.a(com.applovin.impl.sdk.c.b.aU), "1.0/variable_config", kVar);
    }
}
