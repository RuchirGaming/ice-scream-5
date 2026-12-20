package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ahf implements ahh {
    private final aa<alf> a;
    private final bu b;

    ahf(aa<alf> aaVar, bu buVar) {
        this.a = aaVar;
        this.b = buVar;
    }

    @Override // com.yandex.mobile.ads.impl.ahh
    public final com.yandex.mobile.ads.mediation.nativeads.t a(com.yandex.mobile.ads.nativeads.w wVar) {
        return new com.yandex.mobile.ads.mediation.nativeads.l(wVar, this.a, this.b);
    }
}
