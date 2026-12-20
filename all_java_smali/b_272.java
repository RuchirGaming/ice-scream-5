package com.applovin.impl.mediation;

import com.applovin.impl.sdk.k;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class b implements a.InterfaceC0021a, c.a {
    private final a a;
    private final c b;
    private final MaxAdListener c;

    public b(k kVar, MaxAdListener maxAdListener) {
        this.c = maxAdListener;
        this.a = new a(kVar);
        this.b = new c(kVar, this);
    }

    @Override // com.applovin.impl.mediation.a.InterfaceC0021a
    public void a(final com.applovin.impl.mediation.a.c cVar) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.c.onAdHidden(cVar);
            }
        }, cVar.t());
    }

    public void a(MaxAd maxAd) {
        this.b.a();
        this.a.a();
    }

    public void b(com.applovin.impl.mediation.a.c cVar) {
        long jR = cVar.r();
        if (jR >= 0) {
            this.b.a(cVar, jR);
        }
        if (cVar.s()) {
            this.a.a(cVar, this);
        }
    }

    @Override // com.applovin.impl.mediation.c.a
    public void c(com.applovin.impl.mediation.a.c cVar) {
        this.c.onAdHidden(cVar);
    }
}
