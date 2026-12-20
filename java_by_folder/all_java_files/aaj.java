package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aaj implements abl, abm {
    private final Context a;
    private final aa<String> b;
    private final ab c;
    private final bs d;

    public aaj(Context context, hg hgVar, aa<String> aaVar, ab abVar) {
        this.a = context;
        this.b = aaVar;
        this.c = abVar;
        this.d = new bs(hgVar);
    }

    @Override // com.yandex.mobile.ads.impl.abl
    public final void b() {
        this.c.send(14, null);
    }

    @Override // com.yandex.mobile.ads.impl.abl
    public final void c() {
        this.c.send(15, null);
    }

    @Override // com.yandex.mobile.ads.impl.abm
    public final void a() {
        this.d.c(this.a, this.b);
        this.c.send(13, null);
    }
}
