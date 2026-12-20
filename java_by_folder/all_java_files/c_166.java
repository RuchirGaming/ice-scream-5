package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c {
    private final k a;
    private final r b;
    private final Map<com.applovin.impl.sdk.a.d, t> d = new HashMap();
    private final Map<com.applovin.impl.sdk.a.d, t> e = new HashMap();
    private final Object c = new Object();

    c(k kVar) {
        this.a = kVar;
        this.b = kVar.z();
        for (com.applovin.impl.sdk.a.d dVar : com.applovin.impl.sdk.a.d.f()) {
            this.d.put(dVar, new t());
            this.e.put(dVar, new t());
        }
    }

    private t e(com.applovin.impl.sdk.a.d dVar) {
        t tVar;
        synchronized (this.c) {
            tVar = this.d.get(dVar);
            if (tVar == null) {
                tVar = new t();
                this.d.put(dVar, tVar);
            }
        }
        return tVar;
    }

    private t f(com.applovin.impl.sdk.a.d dVar) {
        t tVar;
        synchronized (this.c) {
            tVar = this.e.get(dVar);
            if (tVar == null) {
                tVar = new t();
                this.e.put(dVar, tVar);
            }
        }
        return tVar;
    }

    private t g(com.applovin.impl.sdk.a.d dVar) {
        synchronized (this.c) {
            t tVarF = f(dVar);
            if (tVarF.a() > 0) {
                return tVarF;
            }
            return e(dVar);
        }
    }

    void a(AppLovinAdBase appLovinAdBase) {
        synchronized (this.c) {
            e(appLovinAdBase.getAdZone()).a(appLovinAdBase);
            this.b.b("AdPreloadManager", "Ad enqueued: " + appLovinAdBase);
        }
    }

    public boolean a(com.applovin.impl.sdk.a.d dVar) {
        synchronized (this.c) {
            boolean z = true;
            if (f(dVar).a() > 0) {
                return true;
            }
            if (e(dVar).a() <= 0) {
                z = false;
            }
            return z;
        }
    }

    public AppLovinAdBase b(com.applovin.impl.sdk.a.d dVar) {
        com.applovin.impl.sdk.a.h hVar;
        StringBuilder sb;
        String str;
        synchronized (this.c) {
            t tVarE = e(dVar);
            if (tVarE.a() > 0) {
                f(dVar).a(tVarE.c());
                hVar = new com.applovin.impl.sdk.a.h(dVar, this.a);
            } else {
                hVar = null;
            }
        }
        r rVar = this.b;
        if (hVar != null) {
            sb = new StringBuilder();
            str = "Retrieved ad of zone ";
        } else {
            sb = new StringBuilder();
            str = "Unable to retrieve ad of zone ";
        }
        sb.append(str);
        sb.append(dVar);
        sb.append("...");
        rVar.b("AdPreloadManager", sb.toString());
        return hVar;
    }

    public AppLovinAdBase c(com.applovin.impl.sdk.a.d dVar) {
        AppLovinAdBase appLovinAdBaseC;
        synchronized (this.c) {
            appLovinAdBaseC = g(dVar).c();
        }
        return appLovinAdBaseC;
    }

    public AppLovinAdBase d(com.applovin.impl.sdk.a.d dVar) {
        AppLovinAdBase appLovinAdBaseD;
        synchronized (this.c) {
            appLovinAdBaseD = g(dVar).d();
        }
        return appLovinAdBaseD;
    }
}
