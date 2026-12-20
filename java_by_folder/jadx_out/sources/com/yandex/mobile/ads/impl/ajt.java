package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ajt {
    private final ei a;
    private final ajl b = new ajl();
    private final ajq c;
    private final com.yandex.mobile.ads.nativeads.i d;

    ajt(ei eiVar, ajq ajqVar, com.yandex.mobile.ads.nativeads.i iVar) {
        this.a = eiVar;
        this.c = ajqVar;
        this.d = iVar;
    }

    final void a(final Context context, final com.yandex.mobile.ads.nativeads.q qVar, final com.yandex.mobile.ads.nativeads.j jVar, final com.yandex.mobile.ads.nativeads.u uVar, final ajo ajoVar) {
        Set<ala> setA = this.d.a(qVar.c().c());
        this.a.a(eh.IMAGE_LOADING);
        this.d.a(setA, new com.yandex.mobile.ads.nativeads.k() { // from class: com.yandex.mobile.ads.impl.ajt.1
            @Override // com.yandex.mobile.ads.nativeads.k
            public final void a(Map<String, Bitmap> map) {
                ajt.this.a.b(eh.IMAGE_LOADING);
                ajl.a(qVar, map);
                jVar.a(map);
                ajt.this.c.a(context, qVar, jVar, uVar, ajoVar);
            }
        });
    }
}
