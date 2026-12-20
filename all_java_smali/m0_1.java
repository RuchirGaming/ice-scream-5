package com.adcolony.sdk;

import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.ironsource.environment.TokenConstants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.metadata.MediationMetaData;
import com.yodo1.mas.mediation.adcolony.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class m0 {
    static final String h = "adcolony_android";
    static final String i = "adcolony_fatal_reports";
    y a;
    ScheduledExecutorService b;
    HashMap<String, Object> e;
    List<a0> c = new ArrayList();
    List<a0> d = new ArrayList();
    private w f = new w(h, BuildConfig.SDK_VERSION_NAME, "Production");
    private w g = new w(i, BuildConfig.SDK_VERSION_NAME, "Production");

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.this.a();
        }
    }

    class b implements Runnable {
        final /* synthetic */ a0 a;

        b(a0 a0Var) {
            this.a = a0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.this.c.add(this.a);
        }
    }

    m0(y yVar, ScheduledExecutorService scheduledExecutorService, HashMap<String, Object> map) {
        this.a = yVar;
        this.b = scheduledExecutorService;
        this.e = map;
    }

    synchronized void a(long j, TimeUnit timeUnit) {
        try {
            if (!this.b.isShutdown() && !this.b.isTerminated()) {
                this.b.scheduleAtFixedRate(new a(), j, j, timeUnit);
            }
        } catch (RuntimeException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    synchronized void b() {
        this.b.shutdown();
        try {
            ScheduledExecutorService scheduledExecutorService = this.b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            if (!scheduledExecutorService.awaitTermination(1L, timeUnit)) {
                this.b.shutdownNow();
                if (!this.b.awaitTermination(1L, timeUnit)) {
                    System.err.println(getClass().getSimpleName() + ": ScheduledExecutorService did not terminate");
                }
            }
        } catch (InterruptedException unused) {
            this.b.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    synchronized void c(String str) {
        b(new a0.a().a(2).a(this.f).a(str).a());
    }

    synchronized void d(String str) {
        b(new a0.a().a(1).a(this.f).a(str).a());
    }

    synchronized void e(String str) {
        this.e.put("controllerVersion", str);
    }

    synchronized void f(String str) {
        this.e.put(TokenConstants.SESSION_ID, str);
    }

    private synchronized JSONObject c(a0 a0Var) throws JSONException {
        JSONObject jSONObject;
        jSONObject = new JSONObject(this.e);
        jSONObject.put("environment", a0Var.a().a());
        jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, a0Var.c());
        jSONObject.put(TJAdUnitConstants.String.MESSAGE, a0Var.d());
        jSONObject.put(TokenConstants.CLIENT_TIMESTAMP, a0Var.e());
        JSONObject mediationInfo = com.adcolony.sdk.a.c().t().getMediationInfo();
        JSONObject pluginInfo = com.adcolony.sdk.a.c().t().getPluginInfo();
        double dG = com.adcolony.sdk.a.c().j().g();
        jSONObject.put("mediation_network", x.i(mediationInfo, "name"));
        jSONObject.put("mediation_network_version", x.i(mediationInfo, MediationMetaData.KEY_VERSION));
        jSONObject.put(TapjoyConstants.TJC_PLUGIN, x.i(pluginInfo, "name"));
        jSONObject.put("plugin_version", x.i(pluginInfo, MediationMetaData.KEY_VERSION));
        jSONObject.put("batteryInfo", dG);
        if (a0Var instanceof t) {
            jSONObject = x.a(jSONObject, ((t) a0Var).f());
            jSONObject.put(TapjoyConstants.TJC_PLATFORM, TapjoyConstants.TJC_DEVICE_PLATFORM_TYPE);
        }
        return jSONObject;
    }

    synchronized void a() {
        synchronized (this) {
            try {
                try {
                    if (this.c.size() > 0) {
                        this.a.a(a(this.f, this.c));
                        this.c.clear();
                    }
                    if (this.d.size() > 0) {
                        this.a.a(a(this.g, this.d));
                        this.d.clear();
                    }
                } catch (JSONException unused) {
                    this.c.clear();
                }
            } catch (IOException unused2) {
                this.c.clear();
            }
        }
    }

    synchronized void b(String str) {
        b(new a0.a().a(0).a(this.f).a(str).a());
    }

    synchronized void b(a0 a0Var) {
        try {
            if (!this.b.isShutdown() && !this.b.isTerminated()) {
                this.b.submit(new b(a0Var));
            }
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting remote log to executor service");
        }
    }

    synchronized void a(String str) {
        b(new a0.a().a(3).a(this.f).a(str).a());
    }

    void a(t tVar) {
        tVar.a(this.g);
        tVar.a(-1);
        a((a0) tVar);
    }

    synchronized void a(a0 a0Var) {
        this.d.add(a0Var);
    }

    String a(w wVar, List<a0> list) throws JSONException, IOException {
        String strB = com.adcolony.sdk.a.c().j().b();
        String str = this.e.get("advertiserId") != null ? (String) this.e.get("advertiserId") : "unknown";
        if (strB != null && strB.length() > 0 && !strB.equals(str)) {
            this.e.put("advertiserId", strB);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("index", wVar.c());
        jSONObject.put("environment", wVar.a());
        jSONObject.put(MediationMetaData.KEY_VERSION, wVar.d());
        JSONArray jSONArray = new JSONArray();
        Iterator<a0> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(c(it.next()));
        }
        jSONObject.put("logs", jSONArray);
        return jSONObject.toString();
    }
}
