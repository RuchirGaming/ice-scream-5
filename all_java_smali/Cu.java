package com.yandex.metrica.impl.ob;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cu {
    private final Bu a;
    private final C1758pu b;
    private final C1732ou c;
    private final C1913vu d;
    private final C2017zu e;
    private final C1991yu f;
    private final C1887uu g;
    private final Au h;
    private final C1784qu i;
    private final Eu j;
    private final C1835su k;
    private final C1861tu l;
    private final C1965xu m;
    private final Lk n;
    private final Gu o;
    private final Fu p;
    private final C1679mu q;
    private final C1706nu r;

    public Cu() {
        this(new Bu(), new C1758pu(), new C1732ou(), new C1913vu(), new C2017zu(), new C1991yu(), new C1887uu(), new Au(), new C1784qu(), new Eu(), new C1835su(), new C1861tu(), new C1965xu(), new Lk(), new Gu(), new Fu(), new C1679mu(), new C1706nu());
    }

    private void b(Du du, Lx.a aVar) throws JSONException {
        e(du, aVar);
        a(du, aVar);
        d(du, aVar);
        c(du, (JSONObject) aVar);
        f(du, aVar);
        b(du, (JSONObject) aVar);
        this.c.a(du, aVar);
        this.b.a(du, aVar);
        this.d.a(du, aVar);
        this.e.a(du, aVar);
        this.f.a(du, aVar);
        this.g.a(du, aVar);
        this.h.a(du, aVar);
        this.i.a(du, aVar);
        this.k.a(du, aVar);
        this.l.a(du, aVar);
        this.m.a(du, aVar);
        this.a.a(du, aVar);
        this.o.a(du, aVar);
        du.b(this.p.a(aVar, "ui_event_sending", C1552ia.b()));
        du.c(this.p.a(aVar, "ui_raw_event_sending", C1552ia.b()));
        du.a(this.p.a(aVar, "ui_collecting_for_bridge", C1552ia.a()));
        du.a(this.j.a(aVar, "throttling"));
        du.a(this.q.a(aVar));
        this.r.a(du, aVar);
    }

    private void c(Du du, Lx.a aVar) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("device_id");
        String strOptString2 = "";
        if (jSONObjectOptJSONObject != null) {
            strOptString2 = jSONObjectOptJSONObject.optString("hash");
            strOptString = jSONObjectOptJSONObject.optString("value");
        } else {
            strOptString = "";
        }
        du.c(strOptString);
        du.b(strOptString2);
    }

    private void d(Du du, Lx.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = aVar.optJSONObject("locale");
        String strOptString = "";
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("country")) != null && jSONObjectOptJSONObject.optBoolean("reliable", false)) {
            strOptString = jSONObjectOptJSONObject.optString("value", "");
        }
        du.a(strOptString);
    }

    private void e(Du du, Lx.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3 = aVar.optJSONObject("queries");
        if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("list")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sdk_list")) == null) {
            return;
        }
        du.g(jSONObjectOptJSONObject2.optString("url", null));
    }

    private void f(Du du, Lx.a aVar) {
        C1702nq.m mVar = new C1702nq.m();
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject != null) {
            mVar.b = C1549hy.a(Lx.e(jSONObjectOptJSONObject, "disabled_reporting_interval_seconds"), TimeUnit.SECONDS, mVar.b);
        }
        du.a(this.n.b(mVar));
    }

    public Du a(byte[] bArr) {
        Du du = new Du();
        try {
            Lx.a aVar = new Lx.a(new String(bArr, com.google.android.exoplayer2.C.UTF8_NAME));
            c(du, aVar);
            b(du, aVar);
            du.a(Du.a.OK);
            return du;
        } catch (Throwable unused) {
            Du du2 = new Du();
            du2.a(Du.a.BAD);
            return du2;
        }
    }

    public Cu(Bu bu, C1758pu c1758pu, C1732ou c1732ou, C1913vu c1913vu, C2017zu c2017zu, C1991yu c1991yu, C1887uu c1887uu, Au au, C1784qu c1784qu, Eu eu, C1835su c1835su, C1861tu c1861tu, C1965xu c1965xu, Lk lk, Gu gu, Fu fu, C1679mu c1679mu, C1706nu c1706nu) {
        this.a = bu;
        this.b = c1758pu;
        this.c = c1732ou;
        this.d = c1913vu;
        this.e = c2017zu;
        this.f = c1991yu;
        this.g = c1887uu;
        this.h = au;
        this.i = c1784qu;
        this.j = eu;
        this.k = c1835su;
        this.l = c1861tu;
        this.m = c1965xu;
        this.n = lk;
        this.o = gu;
        this.p = fu;
        this.q = c1679mu;
        this.r = c1706nu;
    }

    private void c(Du du, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("time");
        if (jSONObjectOptJSONObject != null) {
            try {
                du.a(Long.valueOf(jSONObjectOptJSONObject.getLong("max_valid_difference_seconds")));
            } catch (Throwable unused) {
            }
        }
    }

    private void a(Du du, Lx.a aVar) throws JSONException {
        JSONObject jSONObjectOptJSONObject = ((JSONObject) aVar.a("distribution_customization", new JSONObject())).optJSONObject("clids");
        if (jSONObjectOptJSONObject != null) {
            a(du, jSONObjectOptJSONObject);
        }
    }

    private void a(Du du, JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("value")) {
                map.put(next, jSONObjectOptJSONObject.getString("value"));
            }
        }
        du.d(C1388by.a(map));
    }

    public static Long a(Map<String, List<String>> map) {
        if (!C1818sd.c(map)) {
            List<String> list = map.get("Date");
            if (!C1818sd.b(list)) {
                try {
                    return Long.valueOf(new SimpleDateFormat("E, d MMM yyyy HH:mm:ss z", Locale.US).parse(list.get(0)).getTime());
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }

    private void b(Du du, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mediascope_api_keys");
        if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray.getString(i));
                } catch (Throwable unused) {
                }
            }
        }
        du.d(arrayList);
    }
}
