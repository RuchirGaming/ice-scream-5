package com.bytedance.sdk.openadsdk.e;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.preload.geckox.h.b;
import com.bytedance.sdk.openadsdk.preload.geckox.model.CheckRequestBodyModel;
import com.bytedance.sdk.openadsdk.utils.q;
import java.io.File;
import java.io.InputStream;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeckoHub.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static String[] a = {"gecko-pangle-sg.byteoversea.com"};
    private File b;
    private Map.Entry<String, JSONObject> c;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.e.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GeckoHub.java */
    private static class C0067a {
        private static a a = new a();
    }

    public static a a() {
        return C0067a.a;
    }

    private a() {
        this.b = new File(n.a().getCacheDir() + File.separator + "gecko");
        if (g.b().s()) {
            b.a();
        }
    }

    private String c() {
        String[] strArrX = n.h().x();
        StringBuilder sb = new StringBuilder();
        sb.append("GeckoLog:get gecko hosts from settings ");
        sb.append(strArrX == null ? 0 : strArrX.length);
        q.b("GeckoHub", sb.toString());
        if (strArrX == null) {
            strArrX = a;
        }
        String str = strArrX[new Random().nextInt(strArrX.length)];
        if (TextUtils.isEmpty(str)) {
            str = a[new Random().nextInt(a.length)];
        }
        q.b("GeckoHub", "GeckoLog:random host " + str);
        return str;
    }

    public void a(final Map<String, i> map) {
        String strA = com.bytedance.sdk.openadsdk.core.i.a(n.a());
        if (TextUtils.isEmpty(strA)) {
            q.b("GeckoHub", "no did so don't preload");
            return;
        }
        com.bytedance.sdk.openadsdk.preload.geckox.a aVarA = com.bytedance.sdk.openadsdk.preload.geckox.a.a(new com.bytedance.sdk.openadsdk.preload.geckox.b.a(n.a()).b("a1a15b782e3ee8a25247561a91a99835").a("a1a15b782e3ee8a25247561a91a99835").a(38L).b(strA).a("9999999.0.0").a(new com.bytedance.sdk.openadsdk.preload.geckox.a.a.a.C0081a().a(20).a(com.bytedance.sdk.openadsdk.preload.geckox.a.a.b.c).a()).a(this.b).a(false).c(c()).b(e.a()).a(e.a()).a(new com.bytedance.sdk.openadsdk.preload.geckox.statistic.a() { // from class: com.bytedance.sdk.openadsdk.e.a.1
            @Override // com.bytedance.sdk.openadsdk.preload.geckox.statistic.a
            public void a(String str, JSONObject jSONObject) {
                if ("geckosdk_update_stats".equals(str)) {
                    i iVar = (i) map.get(jSONObject.optString("channel"));
                    if (iVar != null) {
                        com.bytedance.sdk.openadsdk.d.e.a.a(str, jSONObject, iVar);
                    }
                }
            }
        }).a());
        HashMap map2 = new HashMap();
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            linkedList.add(new CheckRequestBodyModel.TargetChannel(it.next()));
        }
        map2.put("a1a15b782e3ee8a25247561a91a99835", linkedList);
        aVarA.a(map2);
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("?");
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    private JSONObject a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                if (this.c == null || !str.equals(this.c.getKey())) {
                    q.b("GeckoHub", "refresh cache manifest");
                    String strA = com.bytedance.sdk.openadsdk.k.g.a.a(new com.bytedance.sdk.openadsdk.preload.falconx.a.a(n.a(), "a1a15b782e3ee8a25247561a91a99835", this.b).a(str + "/manifest.json"));
                    if (TextUtils.isEmpty(strA)) {
                        q.e("GeckoHub", "getFileInfoInManifest error null");
                        return null;
                    }
                    this.c = new AbstractMap.SimpleEntry(str, new JSONObject(strA));
                }
                JSONObject value = this.c.getValue();
                String strA2 = com.bytedance.sdk.openadsdk.utils.i.a(str2);
                if (value.has(strA2)) {
                    return value.getJSONObject(strA2);
                }
                String strA3 = a(str2);
                if (strA3 == null) {
                    return null;
                }
                String strA4 = com.bytedance.sdk.openadsdk.utils.i.a(strA3);
                if (value.has(strA4)) {
                    return value.getJSONObject(strA4);
                }
                return null;
            } catch (Throwable th) {
                q.c("GeckoHub", "getFileInfoInManifest error", th);
            }
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.preload.falconx.a.a b() {
        try {
            return new com.bytedance.sdk.openadsdk.preload.falconx.a.a(n.a(), "a1a15b782e3ee8a25247561a91a99835", this.b);
        } catch (Throwable th) {
            q.c("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    public void a(com.bytedance.sdk.openadsdk.preload.falconx.a.a aVar) {
        if (aVar != null) {
            try {
                aVar.a();
            } catch (Throwable th) {
                q.c("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    private InputStream b(com.bytedance.sdk.openadsdk.preload.falconx.a.a aVar, String str, String str2) throws Exception {
        String str3 = str + File.separator + str2;
        if (aVar.b(str3)) {
            return aVar.a(str3);
        }
        return null;
    }

    public WebResourceResponse a(com.bytedance.sdk.openadsdk.preload.falconx.a.a aVar, String str, String str2) {
        String strOptString;
        InputStream inputStreamB;
        if (aVar == null) {
            return null;
        }
        try {
            JSONObject jSONObjectA = a(str, str2);
            if (jSONObjectA == null || (strOptString = jSONObjectA.optString("fileName", null)) == null) {
                return null;
            }
            JSONObject jSONObject = jSONObjectA.has("respHeader") ? jSONObjectA.getJSONObject("respHeader") : null;
            if (jSONObject == null || (inputStreamB = b(aVar, str, strOptString)) == null) {
                return null;
            }
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return com.bytedance.sdk.openadsdk.preload.falconx.b.a.a(inputStreamB, map);
        } catch (Throwable th) {
            q.c("GeckoHub", "findRes error", th);
            return null;
        }
    }
}
