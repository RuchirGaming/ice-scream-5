package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class s {
    private final k a;
    private final r b;
    private final Map<String, com.applovin.impl.mediation.a.a> c = new HashMap(4);
    private final Object d = new Object();

    s(k kVar) {
        this.a = kVar;
        this.b = kVar.z();
    }

    public String a(String str) {
        String strK;
        synchronized (this.d) {
            com.applovin.impl.mediation.a.a aVar = this.c.get(str);
            strK = aVar != null ? aVar.K() : null;
        }
        return strK;
    }

    public void a(com.applovin.impl.mediation.a.a aVar) {
        synchronized (this.d) {
            this.b.b("MediationWaterfallWinnerTracker", "Tracking winning ad: " + aVar);
            this.c.put(aVar.getAdUnitId(), aVar);
        }
    }

    public void b(com.applovin.impl.mediation.a.a aVar) {
        synchronized (this.d) {
            String adUnitId = aVar.getAdUnitId();
            com.applovin.impl.mediation.a.a aVar2 = this.c.get(adUnitId);
            if (aVar == aVar2) {
                this.b.b("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + aVar2);
                this.c.remove(adUnitId);
            } else {
                this.b.b("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + aVar + " , since it could have already been updated with a new ad: " + aVar2);
            }
        }
    }
}
