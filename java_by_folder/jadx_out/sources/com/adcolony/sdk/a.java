package com.adcolony.sdk;

import android.content.Context;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class a {
    private static Context a;
    private static i b;
    static boolean c;
    static boolean d;

    /* JADX INFO: renamed from: com.adcolony.sdk.a$a, reason: collision with other inner class name */
    static class RunnableC0008a implements Runnable {
        final /* synthetic */ Context a;

        RunnableC0008a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.b.a(this.a, (c0) null);
        }
    }

    a() {
    }

    static Context b() {
        return a;
    }

    static i c() {
        if (!e()) {
            Context contextB = b();
            if (contextB == null) {
                return new i();
            }
            b = new i();
            JSONObject jSONObjectC = x.c(contextB.getFilesDir().getAbsolutePath() + "/adc3/AppInfo");
            b.a(new AdColonyAppOptions().a(x.i(jSONObjectC, "appId")).a(x.a(x.b(jSONObjectC, "zoneIds"))), false);
        }
        return b;
    }

    static boolean d() {
        return a != null;
    }

    static boolean e() {
        return b != null;
    }

    static boolean f() {
        return c;
    }

    static void g() {
        c().p().e();
    }

    static void a(Context context, AdColonyAppOptions adColonyAppOptions, boolean z) {
        a(context);
        d = true;
        if (b == null) {
            b = new i();
            adColonyAppOptions.b(context);
            b.a(adColonyAppOptions, z);
        } else {
            adColonyAppOptions.b(context);
            b.a(adColonyAppOptions);
        }
        try {
            s0.b.execute(new RunnableC0008a(context));
        } catch (RejectedExecutionException e) {
            new z.a().a("ADC.configure queryAdvertisingId failed with error: " + e.toString()).a(z.j);
        }
        new z.a().a("Configuring AdColony").a(z.e);
        b.c(false);
        b.w().d(true);
        b.w().e(true);
        b.w().g(false);
        b.d(true);
        b.w().c(false);
    }

    static void b(String str, e0 e0Var) {
        c().p().b(str, e0Var);
    }

    static void a(Context context) {
        a = context;
    }

    static void a(String str, e0 e0Var) {
        c().p().a(str, e0Var);
    }

    static e0 a(String str, e0 e0Var, boolean z) {
        c().p().a(str, e0Var);
        return e0Var;
    }

    static void a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = x.b();
        }
        x.a(jSONObject, "m_type", str);
        c().p().a(jSONObject);
    }
}
