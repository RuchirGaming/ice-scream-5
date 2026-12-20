package com.inmobi.media;

/* JADX INFO: compiled from: PollingVisibilityTracker.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class dn extends Cdo {
    ez.k a;

    dn(Cdo.a aVar, ez.k kVar) {
        super(aVar);
        this.a = kVar;
    }

    @Override // com.inmobi.media.Cdo
    protected int a() {
        ez.k kVar = this.a;
        if (kVar == null) {
            return 100;
        }
        return kVar.visibilityThrottleMillis;
    }

    @Override // com.inmobi.media.Cdo
    protected final void b() {
        h();
    }
}
