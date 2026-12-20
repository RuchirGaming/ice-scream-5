package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aek {
    private final Context a;
    private final com.yandex.mobile.ads.instream.a b;
    private final com.yandex.mobile.ads.instream.h c;
    private final com.yandex.mobile.ads.instream.view.b d;
    private final acf e;
    private final com.yandex.mobile.ads.instream.f f;
    private final acv g;

    aek(Context context, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.h hVar, com.yandex.mobile.ads.instream.f fVar, com.yandex.mobile.ads.instream.view.b bVar, acw acwVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = aVar;
        this.c = hVar;
        this.d = bVar;
        this.f = fVar;
        this.e = new acf(applicationContext, bVar, aVar);
        this.g = new acv(acwVar);
    }

    public final aen a(com.yandex.mobile.ads.instream.model.b bVar) {
        return new aen(this.a, bVar, this.b, this.e, this.d, this.g.a());
    }

    public final aep a(com.yandex.mobile.ads.instream.model.a aVar) {
        return new aep(this.a, aVar, this.g.a(), this.b, this.e, this.d, this.c, this.f);
    }
}
