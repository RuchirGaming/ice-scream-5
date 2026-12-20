package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aje implements aja {
    private final View a;

    public aje(View view) {
        this.a = view;
    }

    @Override // com.yandex.mobile.ads.impl.aja
    public final void a(alb albVar, ajb ajbVar) {
        this.a.setOnClickListener(ajbVar.a(albVar));
        this.a.setOnTouchListener(aji.a(this.a.getContext()));
    }
}
