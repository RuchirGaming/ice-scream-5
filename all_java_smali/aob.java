package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aob implements db {
    @Override // com.yandex.mobile.ads.impl.db
    public final kc.b a() {
        return kc.b.AD_UNIT_FORCED_IMPRESSION_TRACKING_FAILURE;
    }

    @Override // com.yandex.mobile.ads.impl.db
    public final kc.b a(as.a aVar) {
        return as.a.SUCCESS == aVar ? kc.b.AD_UNIT_IMPRESSION_TRACKING_SUCCESS : kc.b.AD_UNIT_IMPRESSION_TRACKING_FAILURE;
    }

    @Override // com.yandex.mobile.ads.impl.db
    public final kc.b b() {
        return kc.b.AD_UNIT_IMPRESSION_TRACKING_START;
    }
}
