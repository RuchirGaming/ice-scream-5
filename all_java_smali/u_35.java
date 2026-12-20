package com.bytedance.sdk.openadsdk.g.a;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PermissionConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class u {
    private final LruCache<String, c> b;
    private final k.a c;
    private final String d;
    private final Map<String, List<b>> a = new ConcurrentHashMap();
    private volatile boolean e = false;

    /* JADX INFO: compiled from: PermissionConfig.java */
    static final class c {
        w a = w.PUBLIC;
        Set<String> b = new HashSet();
        Set<String> c = new HashSet();

        c() {
        }
    }

    u(String str, int i, k.a aVar, final Executor executor, JSONObject jSONObject) {
        this.d = str;
        if (i <= 0) {
            this.b = new LruCache<>(16);
        } else {
            this.b = new LruCache<>(i);
        }
        this.c = aVar;
        if (jSONObject == null) {
            aVar.a(d(str), new k.a.InterfaceC0068a() { // from class: com.bytedance.sdk.openadsdk.g.a.u.1
            });
        } else {
            a(jSONObject);
        }
    }

    void a(JSONObject jSONObject) {
        b(jSONObject);
        this.c.a(d(this.d), jSONObject.toString());
    }

    c a(String str, Set<String> set) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String string = new Uri.Builder().scheme(scheme).authority(authority).path(uri.getPath()).toString();
        c cVar = new c();
        if (authority == null || authority.isEmpty()) {
            cVar.a = w.PUBLIC;
            return cVar;
        }
        for (String str2 : set) {
            if (!authority.equals(str2)) {
                if (authority.endsWith("." + str2)) {
                }
            }
            cVar.a = w.PRIVATE;
            return cVar;
        }
        c cVar2 = this.b.get(string);
        return cVar2 != null ? cVar2 : a(string);
    }

    private void b(JSONObject jSONObject) {
        this.a.clear();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray = jSONObject2.getJSONArray(next);
                LinkedList linkedList = new LinkedList();
                this.a.put(next, linkedList);
                for (int i = 0; i < jSONArray.length(); i++) {
                    linkedList.add(c(jSONArray.getJSONObject(i)));
                }
            }
        } catch (JSONException e) {
            i.b("Parse configurations failed, response: " + jSONObject.toString(), e);
        }
        this.e = true;
    }

    private c a(String str) throws a {
        c cVar = new c();
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String authority = uri.getAuthority();
        String strB = b(authority);
        if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(authority) || strB == null) {
            cVar.a = w.PUBLIC;
            return cVar;
        }
        List<b> listC = c(strB);
        if (listC == null) {
            return cVar;
        }
        for (b bVar : listC) {
            if (bVar.a.matcher(str).find()) {
                if (bVar.b.compareTo(cVar.a) >= 0) {
                    cVar.a = bVar.b;
                }
                cVar.b.addAll(bVar.c);
                cVar.c.addAll(bVar.d);
            }
        }
        this.b.put(str, cVar);
        return cVar;
    }

    /* JADX INFO: compiled from: PermissionConfig.java */
    static class a extends IllegalStateException {
        a(String str) {
            super(str);
        }
    }

    private static String b(String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split("[.]")).length) < 2) {
            return null;
        }
        if (length == 2) {
            return str;
        }
        return strArrSplit[length - 2] + "." + strArrSplit[length - 1];
    }

    private List<b> c(String str) throws a {
        if (!this.e) {
            throw new a("Permission config is outdated!");
        }
        return this.a.get(str);
    }

    private static b c(JSONObject jSONObject) throws JSONException {
        b bVar = new b();
        bVar.a = Pattern.compile(jSONObject.getString("pattern"));
        bVar.b = w.a(jSONObject.getString("group"));
        bVar.c = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("included_methods");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                bVar.c.add(jSONArrayOptJSONArray.getString(i));
            }
        }
        bVar.d = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("excluded_methods");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                bVar.d.add(jSONArrayOptJSONArray2.getString(i2));
            }
        }
        return bVar;
    }

    private static String d(String str) {
        return "com.bytedance.ies.web.jsbridge2.PermissionConfig." + str;
    }

    /* JADX INFO: compiled from: PermissionConfig.java */
    private static final class b {
        Pattern a;
        w b;
        List<String> c;
        List<String> d;

        private b() {
        }
    }
}
