package com.adcolony.sdk;

import android.content.Context;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class d0 {
    private ArrayList<f0> a = new ArrayList<>();
    private HashMap<Integer, f0> b = new HashMap<>();
    private int c = 2;
    private JSONArray e = x.a();
    private int f = 1;
    private HashMap<String, ArrayList<e0>> d = new HashMap<>();

    class a implements Runnable {
        final /* synthetic */ Context a;

        a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObjectB = com.adcolony.sdk.a.c().t().b();
            JSONObject jSONObjectB2 = x.b();
            x.a(jSONObjectB, "os_name", TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
            x.a(jSONObjectB2, "filepath", com.adcolony.sdk.a.c().y().a() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5");
            x.a(jSONObjectB2, TJAdUnitConstants.String.VIDEO_INFO, jSONObjectB);
            x.b(jSONObjectB2, "m_origin", 0);
            x.b(jSONObjectB2, "m_id", d0.a(d0.this));
            x.a(jSONObjectB2, "m_type", "Controller.create");
            try {
                new u0(this.a, 1, false).a(true, new c0(jSONObjectB2));
            } catch (RuntimeException e) {
                new z.a().a(e.toString() + ": during WebView initialization.").a(" Disabling AdColony.").a(z.i);
                AdColony.disable();
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ JSONObject b;

        b(String str, JSONObject jSONObject) {
            this.a = str;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            d0.this.a(this.a, this.b);
        }
    }

    d0() {
    }

    static /* synthetic */ int a(d0 d0Var) {
        int i = d0Var.f;
        d0Var.f = i + 1;
        return i;
    }

    void b(String str, e0 e0Var) {
        synchronized (this.d) {
            ArrayList<e0> arrayList = this.d.get(str);
            if (arrayList != null) {
                arrayList.remove(e0Var);
            }
        }
    }

    HashMap<Integer, f0> c() {
        return this.b;
    }

    int d() {
        int i = this.c;
        this.c = i + 1;
        return i;
    }

    synchronized void e() {
        synchronized (this.a) {
            for (int size = this.a.size() - 1; size >= 0; size--) {
                this.a.get(size).a();
            }
        }
        JSONArray jSONArray = null;
        if (this.e.length() > 0) {
            jSONArray = this.e;
            this.e = x.a();
        }
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("m_type");
                    if (jSONObject.getInt("m_origin") >= 2) {
                        s0.a(new b(string, jSONObject));
                    } else {
                        a(string, jSONObject);
                    }
                } catch (JSONException e) {
                    new z.a().a("JSON error from message dispatcher's updateModules(): ").a(e.toString()).a(z.j);
                }
            }
        }
    }

    void a(String str, e0 e0Var) {
        ArrayList<e0> arrayList = this.d.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.d.put(str, arrayList);
        }
        arrayList.add(e0Var);
    }

    ArrayList<f0> b() {
        return this.a;
    }

    void a() {
        Context contextB;
        i iVarC = com.adcolony.sdk.a.c();
        if (iVarC.D() || iVarC.E() || (contextB = com.adcolony.sdk.a.b()) == null) {
            return;
        }
        s0.a(new a(contextB));
    }

    f0 a(f0 f0Var) {
        synchronized (this.a) {
            int iC = f0Var.c();
            if (iC <= 0) {
                iC = f0Var.d();
            }
            this.a.add(f0Var);
            this.b.put(Integer.valueOf(iC), f0Var);
        }
        return f0Var;
    }

    f0 a(int i) {
        synchronized (this.a) {
            f0 f0Var = this.b.get(Integer.valueOf(i));
            if (f0Var == null) {
                return null;
            }
            this.a.remove(f0Var);
            this.b.remove(Integer.valueOf(i));
            f0Var.b();
            return f0Var;
        }
    }

    void a(String str, JSONObject jSONObject) {
        synchronized (this.d) {
            ArrayList<e0> arrayList = this.d.get(str);
            if (arrayList != null) {
                c0 c0Var = new c0(jSONObject);
                Iterator<e0> it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().a(c0Var);
                    } catch (RuntimeException e) {
                        new z.a().a(e).a(z.j);
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    void a(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("m_id")) {
                int i = this.f;
                this.f = i + 1;
                jSONObject.put("m_id", i);
            }
            if (!jSONObject.has("m_origin")) {
                jSONObject.put("m_origin", 0);
            }
            int i2 = jSONObject.getInt("m_target");
            if (i2 == 0) {
                synchronized (this) {
                    this.e.put(jSONObject);
                }
            } else {
                f0 f0Var = this.b.get(Integer.valueOf(i2));
                if (f0Var != null) {
                    f0Var.a(jSONObject);
                }
            }
        } catch (JSONException e) {
            new z.a().a("JSON error in ADCMessageDispatcher's sendMessage(): ").a(e.toString()).a(z.j);
        }
    }
}
