package com.bytedance.sdk.openadsdk.g.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AbstractBridge.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class a {
    protected Context a;
    protected m b;
    protected h c;
    protected String e;
    g g;
    protected Handler d = new Handler(Looper.getMainLooper());
    protected volatile boolean f = false;
    private final Map<String, g> h = new HashMap();

    protected abstract Context a(j jVar);

    protected abstract String a();

    protected abstract void a(String str);

    protected abstract void b(j jVar);

    protected a() {
    }

    protected void invokeMethod(final String str) {
        if (this.f) {
            return;
        }
        i.a("Received call: " + str);
        this.d.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.g.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f) {
                    return;
                }
                p pVarA = null;
                try {
                    pVarA = a.this.a(new JSONObject(str));
                } catch (JSONException e) {
                    i.b("Exception thrown while parsing function.", e);
                }
                if (p.a(pVarA)) {
                    i.a("By pass invalid call: " + pVarA);
                    if (pVarA != null) {
                        a.this.b(x.a(new r(pVarA.a, "Failed to parse invocation.")), pVarA);
                        return;
                    }
                    return;
                }
                a.this.a(pVarA);
            }
        });
    }

    protected void a(String str, p pVar) {
        a(str);
    }

    protected final void a(p pVar) {
        String strA;
        if (this.f || (strA = a()) == null) {
            return;
        }
        g gVarB = b(pVar.g);
        if (gVarB == null) {
            i.b("Received call with unknown namespace, " + pVar);
            m mVar = this.b;
            if (mVar != null) {
                mVar.a(a(), pVar.d, 2);
            }
            b(x.a(new r(-4, "Namespace " + pVar.g + " unknown.")), pVar);
            return;
        }
        f fVar = new f();
        fVar.b = strA;
        fVar.a = this.a;
        fVar.c = gVarB;
        try {
            g.a aVarA = gVarB.a(pVar, fVar);
            if (aVarA == null) {
                i.b("Received call but not registered, " + pVar);
                if (this.b != null) {
                    this.b.a(a(), pVar.d, 2);
                }
                b(x.a(new r(-2, "Function " + pVar.d + " is not registered.")), pVar);
                return;
            }
            if (aVarA.a) {
                b(aVarA.b, pVar);
            }
            if (this.b != null) {
                this.b.a(a(), pVar.d);
            }
        } catch (Exception e) {
            i.a("call finished with error, " + pVar, e);
            b(x.a(e), pVar);
        }
    }

    final void a(j jVar, u uVar) {
        this.a = a(jVar);
        this.c = jVar.d;
        this.b = jVar.i;
        this.g = new g(jVar, this, uVar);
        this.e = jVar.k;
        b(jVar);
    }

    final void b(String str, p pVar) {
        if (this.f) {
            return;
        }
        if (TextUtils.isEmpty(pVar.f)) {
            i.a("By passing js callback due to empty callback: " + str);
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            i.a(new IllegalArgumentException("Illegal callback data: " + str));
        }
        i.a("Invoking js callback: " + pVar.f);
        a("{\"__msg_type\":\"callback\",\"__callback_id\":\"" + pVar.f + "\",\"__params\":" + str + "}", pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p a(JSONObject jSONObject) {
        if (this.f) {
            return null;
        }
        String strOptString = jSONObject.optString("__callback_id");
        String strOptString2 = jSONObject.optString("func");
        String strA = a();
        if (strA == null) {
            m mVar = this.b;
            if (mVar != null) {
                mVar.a(null, null, 3);
            }
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String string2 = jSONObject.getString("params");
            String string3 = jSONObject.getString("JSSDK");
            String strOptString3 = jSONObject.optString("namespace");
            return p.a().a(string3).b(string).c(strOptString2).d(string2).e(strOptString).f(strOptString3).g(jSONObject.optString("__iframe_url")).a();
        } catch (JSONException e) {
            i.b("Failed to create call.", e);
            m mVar2 = this.b;
            if (mVar2 != null) {
                mVar2.a(strA, strOptString2, 1);
            }
            return p.a(strOptString, -1);
        }
    }

    private g b(String str) {
        if (TextUtils.equals(str, this.e) || TextUtils.isEmpty(str)) {
            return this.g;
        }
        return this.h.get(str);
    }
}
