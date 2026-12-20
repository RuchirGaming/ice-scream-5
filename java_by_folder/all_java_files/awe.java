package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awe implements awd {
    private final avj a;

    public awe(avj avjVar) {
        this.a = avjVar;
    }

    @Override // com.yandex.mobile.ads.impl.awd
    public final void a(boolean z) {
        if (z) {
            if (this.a.f()) {
                return;
            }
            this.a.c();
        } else if (this.a.f()) {
            this.a.b();
        }
    }
}
