package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ast implements asu {
    private final com.yandex.mobile.ads.rewarded.c a;
    private final com.yandex.mobile.ads.rewarded.a b;

    public ast(bx bxVar, com.yandex.mobile.ads.rewarded.a aVar) {
        this.b = aVar;
        this.a = new com.yandex.mobile.ads.rewarded.c(bxVar.a(), bxVar.b());
    }

    @Override // com.yandex.mobile.ads.impl.asu
    public final void a() {
        this.b.a(this.a);
    }
}
