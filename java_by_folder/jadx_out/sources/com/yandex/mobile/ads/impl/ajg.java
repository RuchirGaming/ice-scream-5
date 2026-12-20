package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajg implements ajf {
    private final alb a;
    private final ajb b;

    public ajg(alb albVar, ajb ajbVar) {
        this.a = albVar;
        this.b = ajbVar;
    }

    @Override // com.yandex.mobile.ads.impl.ajf
    public final void a(View view, String str) {
        this.b.a(new alb(this.a.a(), this.a.b(), this.a.c(), str)).onClick(view);
    }
}
