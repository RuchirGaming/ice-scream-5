package com.iab.omid.library.adcolony.adsession;

import com.iab.omid.library.adcolony.adsession.media.VastProperties;
import com.iab.omid.library.adcolony.d.e;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class AdEvents {
    private final a a;

    private AdEvents(a aVar) {
        this.a = aVar;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        a aVar = (a) adSession;
        e.a(adSession, "AdSession is null");
        e.d(aVar);
        e.b(aVar);
        AdEvents adEvents = new AdEvents(aVar);
        aVar.getAdSessionStatePublisher().a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        e.b(this.a);
        e.f(this.a);
        if (!this.a.e()) {
            try {
                this.a.start();
            } catch (Exception unused) {
            }
        }
        if (this.a.e()) {
            this.a.b();
        }
    }

    public void loaded() {
        e.c(this.a);
        e.f(this.a);
        this.a.c();
    }

    public void loaded(VastProperties vastProperties) {
        e.a(vastProperties, "VastProperties is null");
        e.c(this.a);
        e.f(this.a);
        this.a.a(vastProperties.a());
    }
}
