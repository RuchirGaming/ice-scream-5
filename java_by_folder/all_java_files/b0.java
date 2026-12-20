package com.adcolony.sdk;

import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.tapjoy.TJAdUnitConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class b0 {
    static boolean e = false;
    private static final int f = 4000;
    private static final int g = 4;
    static final int h = 3;
    static final int i = 2;
    static final int j = 1;
    static final int k = 0;
    static final int l = -1;
    static int m = 3;
    static int n = 1;
    private JSONObject a = x.b();
    private ExecutorService b = null;
    private final Queue<Runnable> c = new ConcurrentLinkedQueue();
    m0 d;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 0, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), true);
        }
    }

    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;

        b(int i, String str, int i2, boolean z) {
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            b0.this.a(this.a, this.b, this.c);
            int i = 0;
            while (i <= this.b.length() / b0.f) {
                int i2 = i * b0.f;
                i++;
                int iMin = Math.min(i * b0.f, this.b.length());
                if (this.c == 3) {
                    b0 b0Var = b0.this;
                    if (b0Var.a(x.g(b0Var.a, Integer.toString(this.a)), 3, this.d)) {
                        Log.d("AdColony [TRACE]", this.b.substring(i2, iMin));
                    }
                }
                if (this.c == 2) {
                    b0 b0Var2 = b0.this;
                    if (b0Var2.a(x.g(b0Var2.a, Integer.toString(this.a)), 2, this.d)) {
                        Log.i("AdColony [INFO]", this.b.substring(i2, iMin));
                    }
                }
                if (this.c == 1) {
                    b0 b0Var3 = b0.this;
                    if (b0Var3.a(x.g(b0Var3.a, Integer.toString(this.a)), 1, this.d)) {
                        Log.w("AdColony [WARNING]", this.b.substring(i2, iMin));
                    }
                }
                if (this.c == 0) {
                    b0 b0Var4 = b0.this;
                    if (b0Var4.a(x.g(b0Var4.a, Integer.toString(this.a)), 0, this.d)) {
                        Log.e("AdColony [ERROR]", this.b.substring(i2, iMin));
                    }
                }
                if (this.c == -1 && b0.m >= -1) {
                    Log.e("AdColony [FATAL]", this.b.substring(i2, iMin));
                }
            }
        }
    }

    class c implements e0 {
        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.m = x.e(c0Var.b(), AppLovinEventTypes.USER_COMPLETED_LEVEL);
        }
    }

    class d implements e0 {
        d() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 3, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), false);
        }
    }

    class e implements e0 {
        e() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 3, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), true);
        }
    }

    class f implements e0 {
        f() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 2, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), false);
        }
    }

    class g implements e0 {
        g() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 2, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), true);
        }
    }

    class h implements e0 {
        h() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 1, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), false);
        }
    }

    class i implements e0 {
        i() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 1, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), true);
        }
    }

    class j implements e0 {
        j() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            b0.this.b(x.e(c0Var.b(), "module"), 0, x.i(c0Var.b(), TJAdUnitConstants.String.MESSAGE), false);
        }
    }

    b0() {
    }

    void b(int i2, int i3, String str, boolean z) {
        if (a(a(i2, i3, str, z))) {
            return;
        }
        synchronized (this.c) {
            this.c.add(a(i2, i3, str, z));
        }
    }

    void c() {
        ExecutorService executorService = this.b;
        if (executorService == null || executorService.isShutdown() || this.b.isTerminated()) {
            this.b = Executors.newSingleThreadExecutor();
        }
        synchronized (this.c) {
            while (!this.c.isEmpty()) {
                a(this.c.poll());
            }
        }
    }

    void a(int i2, String str, boolean z) {
        b(0, i2, str, z);
    }

    private Runnable a(int i2, int i3, String str, boolean z) {
        return new b(i2, str, i3, z);
    }

    boolean a(JSONObject jSONObject, int i2, boolean z) {
        int iE = x.e(jSONObject, "print_level");
        boolean zC = x.c(jSONObject, "log_private");
        if (jSONObject.length() == 0) {
            iE = m;
            zC = e;
        }
        return (!z || zC) && iE != 4 && iE >= i2;
    }

    void b() {
        com.adcolony.sdk.a.a("Log.set_log_level", new c());
        com.adcolony.sdk.a.a("Log.public.trace", new d());
        com.adcolony.sdk.a.a("Log.private.trace", new e());
        com.adcolony.sdk.a.a("Log.public.info", new f());
        com.adcolony.sdk.a.a("Log.private.info", new g());
        com.adcolony.sdk.a.a("Log.public.warning", new h());
        com.adcolony.sdk.a.a("Log.private.warning", new i());
        com.adcolony.sdk.a.a("Log.public.error", new j());
        com.adcolony.sdk.a.a("Log.private.error", new a());
    }

    boolean a(JSONObject jSONObject, int i2) {
        int iE = x.e(jSONObject, "send_level");
        if (jSONObject.length() == 0) {
            iE = n;
        }
        return iE >= i2 && iE != 4;
    }

    void a(HashMap<String, Object> map) {
        try {
            m0 m0Var = new m0(new y(new URL("https://wd.adcolony.com/logs")), Executors.newSingleThreadScheduledExecutor(), map);
            this.d = m0Var;
            m0Var.a(5L, TimeUnit.SECONDS);
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str, int i3) {
        if (this.d == null) {
            return;
        }
        if (i3 == 3 && a(x.g(this.a, Integer.toString(i2)), 3)) {
            this.d.a(str);
            return;
        }
        if (i3 == 2 && a(x.g(this.a, Integer.toString(i2)), 2)) {
            this.d.c(str);
            return;
        }
        if (i3 == 1 && a(x.g(this.a, Integer.toString(i2)), 1)) {
            this.d.d(str);
        } else if (i3 == 0 && a(x.g(this.a, Integer.toString(i2)), 0)) {
            this.d.b(str);
        }
    }

    JSONObject a(JSONArray jSONArray) {
        JSONObject jSONObjectB = x.b();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectB2 = x.b(jSONArray, i2);
            x.a(jSONObjectB, Integer.toString(x.e(jSONObjectB2, "id")), jSONObjectB2);
        }
        return jSONObjectB;
    }

    private boolean a(Runnable runnable) {
        try {
            ExecutorService executorService = this.b;
            if (executorService == null || executorService.isShutdown() || this.b.isTerminated()) {
                return false;
            }
            this.b.submit(runnable);
            return true;
        } catch (RejectedExecutionException unused) {
            Log.e("ADCLogError", "Internal error when submitting log to executor service.");
            return false;
        }
    }

    m0 a() {
        return this.d;
    }

    void b(JSONArray jSONArray) {
        this.a = a(jSONArray);
    }
}
