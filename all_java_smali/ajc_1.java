package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajc implements aja {
    private final gk a;

    public ajc(gk gkVar) {
        this.a = gkVar;
    }

    @Override // com.yandex.mobile.ads.impl.aja
    public final void a(alb albVar, ajb ajbVar) {
        this.a.setClickListener(new ajg(albVar, ajbVar));
    }
}
