package com.applovin.impl.sdk.e;

import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdType;
import java.util.HashSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class s extends a {
    private com.applovin.impl.a.c a;
    private final AppLovinAdLoadListener c;

    s(com.applovin.impl.a.c cVar, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderVastAd", kVar);
        this.c = appLovinAdLoadListener;
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a("Rendering VAST ad...");
        int size = this.a.b().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String strA = "";
        com.applovin.impl.a.f fVarA = null;
        com.applovin.impl.a.j jVarA = null;
        com.applovin.impl.a.b bVarA = null;
        String strA2 = "";
        for (com.applovin.impl.sdk.utils.p pVar : this.a.b()) {
            com.applovin.impl.sdk.utils.p pVarC = pVar.c(com.applovin.impl.a.i.a(pVar) ? "Wrapper" : "InLine");
            if (pVarC != null) {
                com.applovin.impl.sdk.utils.p pVarC2 = pVarC.c("AdSystem");
                if (pVarC2 != null) {
                    fVarA = com.applovin.impl.a.f.a(pVarC2, fVarA, this.b);
                }
                strA = com.applovin.impl.a.i.a(pVarC, "AdTitle", strA);
                strA2 = com.applovin.impl.a.i.a(pVarC, "Description", strA2);
                com.applovin.impl.a.i.a(pVarC.a("Impression"), hashSet, this.a, this.b);
                com.applovin.impl.sdk.utils.p pVarB = pVarC.b("ViewableImpression");
                if (pVarB != null) {
                    com.applovin.impl.a.i.a(pVarB.a("Viewable"), hashSet, this.a, this.b);
                }
                com.applovin.impl.a.i.a(pVarC.a("Error"), hashSet2, this.a, this.b);
                com.applovin.impl.sdk.utils.p pVarB2 = pVarC.b("Creatives");
                if (pVarB2 != null) {
                    for (com.applovin.impl.sdk.utils.p pVar2 : pVarB2.d()) {
                        com.applovin.impl.sdk.utils.p pVarB3 = pVar2.b("Linear");
                        if (pVarB3 != null) {
                            jVarA = com.applovin.impl.a.j.a(pVarB3, jVarA, this.a, this.b);
                        } else {
                            com.applovin.impl.sdk.utils.p pVarC3 = pVar2.c("CompanionAds");
                            if (pVarC3 != null) {
                                com.applovin.impl.sdk.utils.p pVarC4 = pVarC3.c("Companion");
                                if (pVarC4 != null) {
                                    bVarA = com.applovin.impl.a.b.a(pVarC4, bVarA, this.a, this.b);
                                }
                            } else {
                                d("Received and will skip rendering for an unidentified creative: " + pVar2);
                            }
                        }
                    }
                }
            } else {
                d("Did not find wrapper or inline response for node: " + pVar);
            }
        }
        com.applovin.impl.a.a aVarA = com.applovin.impl.a.a.aS().a(this.b).a(this.a.c()).b(this.a.d()).a(this.a.e()).a(this.a.f()).a(strA).b(strA2).a(fVarA).a(jVarA).a(bVarA).a(hashSet).b(hashSet2).a();
        com.applovin.impl.a.d dVarA = com.applovin.impl.a.i.a(aVarA);
        if (dVarA != null) {
            com.applovin.impl.a.i.a(this.a, this.c, dVarA, -6, this.b);
            return;
        }
        e eVar = new e(aVarA, this.b, this.c);
        o.a aVar = o.a.CACHING_OTHER;
        if (((Boolean) this.b.a(com.applovin.impl.sdk.c.b.bd)).booleanValue()) {
            if (aVarA.getType() == AppLovinAdType.REGULAR) {
                aVar = o.a.CACHING_INTERSTITIAL;
            } else if (aVarA.getType() == AppLovinAdType.INCENTIVIZED) {
                aVar = o.a.CACHING_INCENTIVIZED;
            }
        }
        this.b.Q().a(eVar, aVar);
    }
}
