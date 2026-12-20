package com.yandex.mobile.ads.impl;

import android.view.View;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ajh implements View.OnClickListener {
    private final akx a;
    private final com.yandex.mobile.ads.nativeads.a b;
    private final com.yandex.mobile.ads.nativeads.am c;
    private final alb d;
    private final be e;

    public ajh(akx akxVar, com.yandex.mobile.ads.nativeads.a aVar, com.yandex.mobile.ads.nativeads.am amVar, alb albVar, be beVar) {
        this.a = akxVar;
        this.b = aVar;
        this.c = amVar;
        this.d = albVar;
        this.e = beVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.d == null || !this.a.e()) {
            return;
        }
        be beVar = this.e;
        if (beVar != null) {
            beVar.c();
        }
        this.b.a(view, this.a, this.d, this.c);
    }
}
