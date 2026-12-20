package com.inmobi.media;

/* JADX INFO: compiled from: BannerPollingVisibilityTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dh extends dn {
    public dh(Cdo.a aVar, ez.k kVar) {
        super(aVar, kVar);
    }

    @Override // com.inmobi.media.dn, com.inmobi.media.Cdo
    protected final int a() {
        if (this.a == null) {
            return 1000;
        }
        return this.a.web.impressionPollIntervalMillis;
    }
}
