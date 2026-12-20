package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hf implements hc {
    private final boolean a;

    public hf(boolean z) {
        this.a = z;
    }

    @Override // com.yandex.mobile.ads.impl.hc
    public final String a() {
        return String.format("viewable: %s", Boolean.valueOf(this.a));
    }
}
