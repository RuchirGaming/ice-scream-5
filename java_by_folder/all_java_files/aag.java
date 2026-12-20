package com.yandex.mobile.ads.impl;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aag implements aak, aal {
    private final aao a;
    private Map<String, String> b;
    private boolean c;

    aag(aao aaoVar) {
        this.a = aaoVar;
    }

    @Override // com.yandex.mobile.ads.impl.aal
    public final void a(boolean z) {
        this.c = z;
        this.a.a(z);
    }

    @Override // com.yandex.mobile.ads.impl.aak
    public final void a(Map<String, String> map) {
        this.b = map;
    }

    public final aaf a() {
        return new aaf(this.c, this.b);
    }
}
