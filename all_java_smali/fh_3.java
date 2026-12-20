package com.inmobi.media;

import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigNetworkResponse.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class fh {
    private static final String b = fh.class.getSimpleName();
    Map<String, a> a = new HashMap();
    private TreeMap<String, fa> c;
    private gi d;
    private fd e;
    private long f;

    private static boolean a(int i) {
        return 500 <= i && i < 600;
    }

    fh(fg fgVar, gi giVar, long j) {
        this.c = new TreeMap<>(fgVar.c);
        this.d = giVar;
        this.f = j;
        c();
    }

    private void c() {
        if (!this.d.a()) {
            try {
                JSONObject jSONObject = new JSONObject(this.d.b());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (this.c.get(next) != null) {
                        this.a.put(next, new a(jSONObject2, this.c.get(next)));
                    }
                }
                HashMap map = new HashMap();
                map.put("name", a(this.c));
                map.put("lts", b(this.c));
                gr.a().a("ConfigFetched", map);
                return;
            } catch (JSONException e) {
                this.e = new fd((byte) 2, e.getLocalizedMessage());
                HashMap map2 = new HashMap();
                map2.put(IronSourceConstants.EVENTS_ERROR_CODE, (byte) 1);
                map2.put("name", a(this.c));
                map2.put("lts", b(this.c));
                map2.put("networkType", hi.b());
                gr.a().a("InvalidConfig", map2);
                return;
            }
        }
        for (Map.Entry<String, fa> entry : this.c.entrySet()) {
            a aVar = new a(null, entry.getValue());
            aVar.c = new fd((byte) 0, "Network error in fetching config.");
            this.a.put(entry.getKey(), aVar);
        }
        this.e = new fd((byte) 0, this.d.a.b);
        HashMap map3 = new HashMap();
        map3.put(IronSourceConstants.EVENTS_ERROR_CODE, String.valueOf(this.d.a.a));
        map3.put("name", a(this.c));
        map3.put("lts", b(this.c));
        map3.put("networkType", hi.b());
        gr.a().a("InvalidConfig", map3);
    }

    final boolean a() {
        gi giVar = this.d;
        if (giVar == null || giVar.a == null) {
            return false;
        }
        return this.d.a.a == -7 || a(this.d.a.a);
    }

    /* JADX INFO: compiled from: ConfigNetworkResponse.java */
    public static class a {
        int a;
        fa b;
        fd c;

        a(JSONObject jSONObject, fa faVar) {
            this.b = faVar;
            if (jSONObject != null) {
                try {
                    int i = jSONObject.getInt("status");
                    int i2 = TJAdUnitConstants.DEFAULT_VOLUME_CHECK_INTERVAL;
                    if (i == 200) {
                        i2 = 200;
                    } else if (i == 304) {
                        i2 = 304;
                    } else if (i == 404) {
                        i2 = 404;
                    } else if (i != 500) {
                        i2 = -1;
                    }
                    this.a = i2;
                    if (i2 != 200) {
                        if (i2 == 304) {
                            String unused = fh.b;
                            this.b.b();
                            return;
                        } else {
                            this.c = new fd((byte) 1, "Internal error");
                            String unused2 = fh.b;
                            this.b.b();
                            return;
                        }
                    }
                    fa faVarA = fa.a(this.b.b(), jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT), this.b.g());
                    if (faVarA != null) {
                        this.b = faVarA;
                    }
                    if (this.b == null || !this.b.d()) {
                        this.c = new fd((byte) 2, "The received config has failed validation.");
                        String unused3 = fh.b;
                        this.b.b();
                    }
                } catch (JSONException e) {
                    this.c = new fd((byte) 2, e.getLocalizedMessage());
                    String unused4 = fh.b;
                    this.b.b();
                }
            }
        }

        public final boolean a() {
            return this.c != null;
        }
    }

    private static String a(Map<String, fa> map) {
        if (map.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(",");
        }
        return Constants.RequestParameters.LEFT_BRACKETS + sb.substring(0, sb.length() - 1) + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    private static String b(Map<String, fa> map) {
        if (map.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        new fc();
        for (Map.Entry<String, fa> entry : map.entrySet()) {
            sb.append(fc.c(entry.getKey(), entry.getValue().g()));
            sb.append(",");
        }
        return Constants.RequestParameters.LEFT_BRACKETS + sb.substring(0, sb.length() - 1) + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
