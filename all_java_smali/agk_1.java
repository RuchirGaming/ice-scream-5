package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class agk implements agi {
    private final aa<String> a;
    private final bu b;

    agk(aa<String> aaVar, bu buVar) {
        this.a = aaVar;
        this.b = buVar;
    }

    @Override // com.yandex.mobile.ads.impl.agi
    public final agh a(zu zuVar) {
        return new com.yandex.mobile.ads.mediation.interstitial.d(zuVar, this.a, this.b);
    }

    @Override // com.yandex.mobile.ads.impl.agi
    public final agh a(com.yandex.mobile.ads.rewarded.b bVar) {
        return new com.yandex.mobile.ads.mediation.rewarded.a(bVar, this.a, this.b);
    }
}
