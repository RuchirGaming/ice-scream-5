package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class agf implements age {
    private final aa<String> a;
    private final bu b;

    agf(aa<String> aaVar, bu buVar) {
        this.a = aaVar;
        this.b = buVar;
    }

    @Override // com.yandex.mobile.ads.impl.age
    public final com.yandex.mobile.ads.mediation.banner.b a(a aVar) {
        return new com.yandex.mobile.ads.mediation.banner.e(aVar, this.a, this.b);
    }
}
