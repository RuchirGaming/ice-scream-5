package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ls {
    private static final Map<C1831sq.a.b.EnumC0199a, String> a = Collections.unmodifiableMap(new Js());
    private static final Map<C1843tc.a, String> b = Collections.unmodifiableMap(new Ks());

    public String a(C1831sq.a.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("id", bVar.d().a);
            jSONObject.putOpt("url", bVar.d().b);
            jSONObject.putOpt("status", a.get(bVar.h()));
            jSONObject.putOpt("code", bVar.f());
            if (!C1818sd.a(bVar.e())) {
                jSONObject.putOpt(TtmlNode.TAG_BODY, a(bVar.e()));
            } else if (!C1818sd.a(bVar.b())) {
                jSONObject.putOpt(TtmlNode.TAG_BODY, a(bVar.b()));
            }
            jSONObject.putOpt("headers", a(bVar.g()));
            jSONObject.putOpt("error", a(bVar.c()));
            jSONObject.putOpt("network_type", b.get(bVar.a()));
            return jSONObject.toString();
        } catch (Throwable th) {
            return th.toString();
        }
    }

    public String a(C1831sq.a.C0198a c0198a) {
        try {
            return new JSONObject().put("id", c0198a.a).toString();
        } catch (Throwable th) {
            return th.toString();
        }
    }

    private JSONObject a(Map<String, List<String>> map) throws JSONException {
        if (C1818sd.c(map)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!C1818sd.b(entry.getValue())) {
                List<String> listA = C1818sd.a(entry.getValue(), 10);
                ArrayList arrayList = new ArrayList();
                for (String str : listA) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(C1818sd.a(str, 100));
                    }
                }
                jSONObject.putOpt(key, TextUtils.join(",", arrayList));
            }
        }
        return jSONObject;
    }

    private String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    private String a(Throwable th) {
        if (th == null) {
            return null;
        }
        return th.toString() + "\n" + Log.getStackTraceString(th);
    }
}
