package com.adcolony.sdk;

import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class n0 implements Runnable {
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private boolean o;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    private final int a = 17;
    private final int b = 15000;
    private final int c = 1000;
    private long d = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;
    private boolean n = true;
    private boolean p = true;
    private boolean q = false;
    private boolean r = false;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            n0.this.u = true;
        }
    }

    n0() {
    }

    private void f() {
        a(false);
    }

    private void g() {
        b(false);
    }

    void b(boolean z) {
        i iVarC = com.adcolony.sdk.a.c();
        ArrayList<f0> arrayListB = iVarC.p().b();
        synchronized (arrayListB) {
            for (f0 f0Var : arrayListB) {
                JSONObject jSONObjectB = x.b();
                x.b(jSONObjectB, "from_window_focus", z);
                if (this.r && this.q) {
                    x.b(jSONObjectB, "app_in_foreground", true);
                    this.r = false;
                }
                new c0("SessionInfo.on_resume", f0Var.d(), jSONObjectB).d();
            }
        }
        iVarC.o().c();
        this.p = false;
    }

    public void c() {
        com.adcolony.sdk.a.a("SessionInfo.stopped", new a());
    }

    void d(boolean z) {
        this.n = z;
    }

    void e(boolean z) {
        this.o = z;
    }

    void h() {
        m0 m0VarA = com.adcolony.sdk.a.c().o().a();
        this.s = false;
        this.n = false;
        if (m0VarA != null) {
            m0VarA.b();
        }
        JSONObject jSONObjectB = x.b();
        double d = this.f;
        Double.isNaN(d);
        x.a(jSONObjectB, "session_length", d / 1000.0d);
        new c0("SessionInfo.on_stop", 1, jSONObjectB).d();
        com.adcolony.sdk.a.g();
        AdColony.a.shutdown();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            this.i = System.currentTimeMillis();
            com.adcolony.sdk.a.g();
            if (this.g > this.d) {
                break;
            }
            if (this.n) {
                if (this.o && this.p) {
                    this.o = false;
                    g();
                }
                this.g = 0L;
                this.m = 0L;
            } else {
                if (this.o && !this.p) {
                    this.o = false;
                    f();
                }
                this.g += this.m == 0 ? 0L : System.currentTimeMillis() - this.m;
                this.m = System.currentTimeMillis();
            }
            this.h = 17L;
            a(17L);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            this.j = jCurrentTimeMillis;
            if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 6000) {
                this.f += jCurrentTimeMillis;
            }
            i iVarC = com.adcolony.sdk.a.c();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - this.l > 15000) {
                this.l = jCurrentTimeMillis2;
            }
            if (com.adcolony.sdk.a.d() && jCurrentTimeMillis2 - this.k > 1000) {
                this.k = jCurrentTimeMillis2;
                String strA = iVarC.q().a();
                if (!strA.equals(iVarC.r())) {
                    iVarC.b(strA);
                    JSONObject jSONObjectB = x.b();
                    x.a(jSONObjectB, "network_type", iVarC.r());
                    new c0("Network.on_status_change", 1, jSONObjectB).d();
                }
            }
        }
        new z.a().a("AdColony session ending, releasing Context.").a(z.e);
        com.adcolony.sdk.a.c().c(true);
        com.adcolony.sdk.a.a(null);
        this.t = true;
        this.v = true;
        h();
        s0.b bVar = new s0.b(10.0d);
        while (!this.u && !bVar.a() && this.v) {
            com.adcolony.sdk.a.g();
            a(100L);
        }
    }

    void a(boolean z) {
        ArrayList<f0> arrayListB = com.adcolony.sdk.a.c().p().b();
        synchronized (arrayListB) {
            for (f0 f0Var : arrayListB) {
                JSONObject jSONObjectB = x.b();
                x.b(jSONObjectB, "from_window_focus", z);
                if (this.r && !this.q) {
                    x.b(jSONObjectB, "app_in_foreground", false);
                    this.r = false;
                }
                new c0("SessionInfo.on_pause", f0Var.d(), jSONObjectB).d();
            }
        }
        this.p = true;
        com.adcolony.sdk.a.g();
    }

    void c(boolean z) {
        i iVarC = com.adcolony.sdk.a.c();
        if (this.s) {
            return;
        }
        if (this.t) {
            iVarC.c(false);
            this.t = false;
        }
        this.e = 0;
        this.f = 0L;
        this.g = 0L;
        this.s = true;
        this.n = true;
        this.u = false;
        new Thread(this).start();
        if (z) {
            JSONObject jSONObjectB = x.b();
            x.a(jSONObjectB, "id", s0.a());
            new c0("SessionInfo.on_start", 1, jSONObjectB).d();
            u0 u0Var = (u0) com.adcolony.sdk.a.c().p().c().get(1);
            if (u0Var != null) {
                u0Var.D();
            }
        }
        if (AdColony.a.isShutdown()) {
            AdColony.a = Executors.newSingleThreadExecutor();
        }
        iVarC.o().c();
        s.b().c();
    }

    boolean d() {
        return this.n;
    }

    boolean e() {
        return this.s;
    }

    void f(boolean z) {
        if (this.q != z) {
            this.q = z;
            this.r = true;
            if (!z) {
                f();
            } else {
                if (this.p) {
                    return;
                }
                this.p = true;
                this.o = true;
            }
        }
    }

    void g(boolean z) {
        this.v = z;
    }

    private void a(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    void a(int i) {
        this.d = i <= 0 ? this.d : i * 1000;
    }

    int a() {
        return this.e;
    }

    void b() {
        this.e++;
    }
}
