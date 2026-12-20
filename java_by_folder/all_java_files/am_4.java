package com.inmobi.media;

import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdFactory.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class am {
    private static final String a = ai.class.getSimpleName();

    private static void a(ai aiVar, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("pubContent");
            if (jSONObject2.isNull("rootContainer")) {
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("rootContainer");
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = e(jSONObject3).iterator();
            while (it.hasNext()) {
                a(jSONArray, it.next(), (byte) 2);
            }
            Iterator<String> it2 = f(jSONObject3).iterator();
            while (it2.hasNext()) {
                a(jSONArray, it2.next(), (byte) 1);
            }
            boolean zD = d(jSONObject3);
            aiVar.assetUrls = jSONArray;
            aiVar.mIsPreloadWebView = zD;
        } catch (Exception e) {
            fq.a().a(new gq(e));
        }
    }

    public static ai a(ai aiVar, ez ezVar) throws Throwable {
        if (!"inmobiJson".equals(aiVar.i())) {
            return aiVar;
        }
        JSONObject jSONObject = new JSONObject(aiVar.k());
        String strC = c(jSONObject.getJSONObject("rootContainer"));
        if (strC.trim().length() == 0) {
            return aiVar;
        }
        cz czVarA = new cw(ezVar.vastVideo).a(strC);
        JSONArray jSONArray = aiVar.assetUrls;
        if (czVarA.f != 0) {
            throw new bf(czVarA.f);
        }
        String strB = czVarA.b();
        if (strB == null || strB.isEmpty()) {
            throw new bf(401);
        }
        a(jSONArray, strB, (byte) 0);
        List<String> listA = a(jSONObject, ezVar.vastVideo);
        listA.size();
        Iterator<String> it = listA.iterator();
        while (it.hasNext()) {
            a(jSONArray, it.next(), (byte) 0);
        }
        Iterator<String> it2 = a(jSONObject).iterator();
        while (it2.hasNext()) {
            a(jSONArray, it2.next(), (byte) 2);
        }
        Iterator<String> it3 = b(jSONObject).iterator();
        while (it3.hasNext()) {
            a(jSONArray, it3.next(), (byte) 1);
        }
        return new az(aiVar, jSONArray, czVarA.b(), czVarA.b, czVarA.c, czVarA.d, czVarA.e);
    }

    private static void a(JSONArray jSONArray, String str, byte b) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", (int) b);
        jSONObject.put("url", str);
        jSONArray.put(jSONObject);
    }

    private static List<String> a(JSONObject jSONObject, ez.i iVar) {
        cz czVarA;
        String strB;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("pages");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                    String strC = c(jSONArray.getJSONObject(i).getJSONObject("rootContainer"));
                    if (strC.trim().length() != 0 && (czVarA = new cw(iVar).a(strC)) != null && czVarA.f == 0 && (strB = czVarA.b()) != null && !strB.isEmpty()) {
                        arrayList.add(strB);
                    }
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    private static List<String> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("pages");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                    arrayList.addAll(e(jSONArray.getJSONObject(i).getJSONObject("rootContainer")));
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    private static List<String> b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("pages");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (!jSONArray.getJSONObject(i).isNull("rootContainer")) {
                    arrayList.addAll(f(jSONArray.getJSONObject(i).getJSONObject("rootContainer")));
                }
            }
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    private static String c(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            if (jSONArray.length() == 0) {
                return "";
            }
            String string = jSONObject.getString("assetType");
            if ("video".equalsIgnoreCase(string)) {
                return jSONArray.getString(0);
            }
            if (!TtmlNode.RUBY_CONTAINER.equalsIgnoreCase(string)) {
                return "";
            }
            String strC = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                strC = c(jSONArray.getJSONObject(i));
                if (strC.trim().length() != 0) {
                    break;
                }
            }
            return strC;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return "";
        }
    }

    private static boolean d(JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            if (jSONArray.length() == 0) {
                return false;
            }
            String string = jSONObject.getString("assetType");
            if (Constants.ParametersKeys.WEB_VIEW.equalsIgnoreCase(string)) {
                return !jSONObject.isNull("preload") && jSONObject.getBoolean("preload");
            }
            if (!TtmlNode.RUBY_CONTAINER.equalsIgnoreCase(string)) {
                return false;
            }
            boolean zD = false;
            for (int i = 0; i < jSONArray.length() && !(zD = d(jSONArray.getJSONObject(i))); i++) {
            }
            return zD;
        } catch (JSONException e) {
            fq.a().a(new gq(e));
            return false;
        }
    }

    private static List<String> e(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            if (jSONArray.length() == 0) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if ("image".equalsIgnoreCase(string)) {
                if (!jSONObject.isNull("preload") && jSONObject.getBoolean("preload")) {
                    arrayList.add(jSONArray.getString(0));
                }
                return arrayList;
            }
            if (TtmlNode.RUBY_CONTAINER.equalsIgnoreCase(string)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.addAll(e(jSONArray.getJSONObject(i)));
                }
            }
            return arrayList;
        } catch (JSONException unused) {
        }
    }

    private static List<String> f(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("assetValue");
            if (jSONArray.length() == 0) {
                return arrayList;
            }
            String string = jSONObject.getString("assetType");
            if ("gif".equalsIgnoreCase(string)) {
                arrayList.add(jSONArray.getString(0));
                return arrayList;
            }
            if (TtmlNode.RUBY_CONTAINER.equalsIgnoreCase(string)) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.addAll(f(jSONArray.getJSONObject(i)));
                }
            }
            return arrayList;
        } catch (JSONException unused) {
        }
    }

    public static void a(ai aiVar, JSONObject jSONObject, String str, co coVar, long j) throws IllegalStateException, JSONException {
        if ("unknown".equals(aiVar.markupType) || TextUtils.isEmpty(aiVar.impressionId)) {
            throw new IllegalStateException("Invalid Ad");
        }
        long jOptLong = jSONObject.optLong("expiry", TimeUnit.MILLISECONDS.toSeconds(j));
        long millis = jOptLong <= 0 ? -1L : TimeUnit.SECONDS.toMillis(jOptLong);
        float f = 0.0f;
        if (jSONObject.has("bid") && coVar != null) {
            f = Float.parseFloat(gi.a(hg.a(Base64.decode(jSONObject.getString("bid"), 0), coVar.b, coVar.a)));
        }
        aiVar.mAdContent = jSONObject;
        aiVar.mAdType = str;
        aiVar.mInsertionTimestampInMillis = System.currentTimeMillis();
        aiVar.mExpiryDurationInMillis = millis;
        aiVar.mBid = f;
        if ("inmobiJson".equals(aiVar.i())) {
            a(aiVar, jSONObject);
        }
    }
}
