package com.yandex.metrica.impl.ob;

import android.util.Base64;
import com.tapjoy.TapjoyConstants;
import com.yandex.metrica.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ei implements Kx {
    private final byte[] a;
    private final String b;
    private final int c;
    private final HashMap<E.a, Integer> d;
    private final String e;
    private final Integer f;
    private final String g;
    private final String h;
    private final CounterConfiguration.a i;
    private final String j;

    public Ei(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject("event");
        this.a = Base64.decode(jSONObject2.getString("jvm_crash"), 0);
        this.b = jSONObject2.getString("name");
        this.c = jSONObject2.getInt("bytes_truncated");
        this.j = Lx.f(jSONObject2, "environment");
        String strOptString = jSONObject2.optString("trimmed_fields");
        this.d = new HashMap<>();
        if (strOptString != null) {
            try {
                HashMap<String, String> mapC = Lx.c(strOptString);
                if (mapC != null) {
                    for (Map.Entry<String, String> entry : mapC.entrySet()) {
                        this.d.put(E.a.valueOf(entry.getKey()), Integer.valueOf(Integer.parseInt(entry.getValue())));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("process_configuration");
        this.e = jSONObject3.getString("package_name");
        this.f = Integer.valueOf(jSONObject3.getInt("pid"));
        this.g = jSONObject3.getString("psid");
        JSONObject jSONObject4 = jSONObject.getJSONObject("reporter_configuration");
        this.h = jSONObject4.getString(TapjoyConstants.TJC_API_KEY);
        this.i = a(jSONObject4);
    }

    public String a() {
        return this.h;
    }

    public int b() {
        return this.c;
    }

    public byte[] c() {
        return this.a;
    }

    public String d() {
        return this.j;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.e;
    }

    public Integer g() {
        return this.f;
    }

    public String h() {
        return this.g;
    }

    public CounterConfiguration.a i() {
        return this.i;
    }

    public HashMap<E.a, Integer> j() {
        return this.d;
    }

    public String k() throws JSONException {
        HashMap map = new HashMap();
        for (Map.Entry<E.a, Integer> entry : this.d.entrySet()) {
            map.put(entry.getKey().name(), entry.getValue());
        }
        return new JSONObject().put("process_configuration", new JSONObject().put("pid", this.f).put("psid", this.g).put("package_name", this.e)).put("reporter_configuration", new JSONObject().put(TapjoyConstants.TJC_API_KEY, this.h).put("reporter_type", this.i.a())).put("event", new JSONObject().put("jvm_crash", Base64.encodeToString(this.a, 0)).put("name", this.b).put("bytes_truncated", this.c).put("trimmed_fields", Lx.b(map)).putOpt("environment", this.j)).toString();
    }

    @Deprecated
    private CounterConfiguration.a a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("reporter_type")) {
            return CounterConfiguration.a.a(jSONObject.getString("reporter_type"));
        }
        return jSONObject.getBoolean("is_commutation") ? CounterConfiguration.a.COMMUTATION : CounterConfiguration.a.MAIN;
    }

    public Ei(W w, Ce ce, HashMap<E.a, Integer> map) {
        this.a = w.o();
        this.b = w.g();
        this.c = w.c();
        if (map != null) {
            this.d = map;
        } else {
            this.d = new HashMap<>();
        }
        Ee eeA = ce.a();
        this.e = eeA.f();
        this.f = eeA.g();
        this.g = eeA.h();
        CounterConfiguration counterConfigurationB = ce.b();
        this.h = counterConfigurationB.a();
        this.i = counterConfigurationB.l();
        this.j = w.h();
    }
}
