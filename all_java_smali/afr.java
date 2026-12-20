package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afr implements awd {
    private final com.yandex.mobile.ads.instream.a a;

    afr(com.yandex.mobile.ads.instream.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.awd
    public final void a(boolean z) {
        if (z) {
            if (this.a.e()) {
                return;
            }
            this.a.c();
        } else if (this.a.e()) {
            this.a.b();
        }
    }
}
