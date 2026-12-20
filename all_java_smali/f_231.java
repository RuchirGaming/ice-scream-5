package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.aja;
import com.yandex.mobile.ads.impl.ajb;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.alb;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class f {
    private final a a;
    private final com.yandex.mobile.ads.impl.be b;

    f(a aVar, com.yandex.mobile.ads.impl.be beVar) {
        this.a = aVar;
        this.b = beVar;
    }

    public final void a(akx akxVar, alb albVar, am amVar, aja ajaVar) {
        if (!akxVar.e() || albVar == null) {
            return;
        }
        ajaVar.a(albVar, new ajb(akxVar, this.a, amVar, this.b));
    }
}
