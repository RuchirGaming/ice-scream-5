package com.adcolony.sdk;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.sdk.controller.BannerJSAdapter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class q implements p.a {
    private BlockingQueue<Runnable> a = new LinkedBlockingQueue();
    private ThreadPoolExecutor b = new ThreadPoolExecutor(4, 16, 60, TimeUnit.SECONDS, this.a);
    private final ConcurrentLinkedQueue<p> c = new ConcurrentLinkedQueue<>();
    private String d;
    private p.a e;

    class a implements e0 {
        a() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q qVar = q.this;
            qVar.a(new p(c0Var, qVar));
        }
    }

    class b implements e0 {
        b() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q qVar = q.this;
            qVar.a(new p(c0Var, qVar));
        }
    }

    class c implements e0 {
        c() {
        }

        @Override // com.adcolony.sdk.e0
        public void a(c0 c0Var) {
            q qVar = q.this;
            qVar.a(new p(c0Var, qVar));
        }
    }

    q() {
    }

    void a(p pVar) {
        String str = this.d;
        if (str == null || str.equals("")) {
            this.c.add(pVar);
            return;
        }
        try {
            this.b.execute(pVar);
        } catch (RejectedExecutionException unused) {
            new z.a().a("RejectedExecutionException: ThreadPoolExecutor unable to ").a("execute download for url " + pVar.n).a(z.j);
            a(pVar, pVar.b(), null);
        }
    }

    void b() {
        com.adcolony.sdk.a.c().j().K();
        com.adcolony.sdk.a.a("WebServices.download", new a());
        com.adcolony.sdk.a.a("WebServices.get", new b());
        com.adcolony.sdk.a.a("WebServices.post", new c());
    }

    void a(String str) {
        this.d = str;
        while (true) {
            p pVarPoll = this.c.poll();
            if (pVarPoll == null) {
                return;
            } else {
                a(pVarPoll);
            }
        }
    }

    void a(int i) {
        this.b.setCorePoolSize(i);
    }

    int a() {
        return this.b.getCorePoolSize();
    }

    @Override // com.adcolony.sdk.p.a
    public void a(p pVar, c0 c0Var, Map<String, List<String>> map) {
        JSONObject jSONObjectB = x.b();
        x.a(jSONObjectB, "url", pVar.n);
        x.b(jSONObjectB, BannerJSAdapter.SUCCESS, pVar.p);
        x.b(jSONObjectB, "status", pVar.r);
        x.a(jSONObjectB, TtmlNode.TAG_BODY, pVar.o);
        x.b(jSONObjectB, "size", pVar.q);
        if (map != null) {
            JSONObject jSONObjectB2 = x.b();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String string = entry.getValue().toString();
                String strSubstring = string.substring(1, string.length() - 1);
                if (entry.getKey() != null) {
                    x.a(jSONObjectB2, entry.getKey(), strSubstring);
                }
            }
            x.a(jSONObjectB, "headers", jSONObjectB2);
        }
        c0Var.a(jSONObjectB).d();
    }
}
