package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class agl implements agi {
    agl() {
    }

    @Override // com.yandex.mobile.ads.impl.agi
    public final agh a(zu zuVar) {
        return new com.yandex.mobile.ads.mediation.interstitial.e(zuVar);
    }

    @Override // com.yandex.mobile.ads.impl.agi
    public final agh a(com.yandex.mobile.ads.rewarded.b bVar) {
        return new com.yandex.mobile.ads.mediation.rewarded.e(bVar);
    }
}
