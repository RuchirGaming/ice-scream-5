package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aeo {
    private final Context a;
    private final afk b;
    private final com.yandex.mobile.ads.instream.a c;
    private final acf d;
    private final com.yandex.mobile.ads.instream.view.b e;
    private final Map<com.yandex.mobile.ads.instream.model.b, aef> f = new HashMap();

    aeo(Context context, afk afkVar, com.yandex.mobile.ads.instream.a aVar, acf acfVar, com.yandex.mobile.ads.instream.view.b bVar) {
        this.a = context.getApplicationContext();
        this.b = afkVar;
        this.c = aVar;
        this.d = acfVar;
        this.e = bVar;
    }

    final aef a(com.yandex.mobile.ads.instream.model.b bVar) {
        aef aefVar = this.f.get(bVar);
        if (aefVar != null) {
            return aefVar;
        }
        aef aefVar2 = new aef(this.a, bVar, this.c, this.d, this.e, this.b);
        this.f.put(bVar, aefVar2);
        return aefVar2;
    }
}
