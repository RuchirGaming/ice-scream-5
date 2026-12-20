package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.ajz;
import com.yandex.mobile.ads.impl.cz;
import com.yandex.mobile.ads.impl.kc;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bw implements bs {
    private final com.yandex.mobile.ads.impl.be a;
    private final com.yandex.mobile.ads.impl.am b;
    private final ajz c;
    private final cz d;

    bw(com.yandex.mobile.ads.impl.be beVar, cz czVar, ajz ajzVar, com.yandex.mobile.ads.impl.am amVar) {
        this.a = beVar;
        this.d = czVar;
        this.c = ajzVar;
        this.b = amVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(Context context, com.yandex.mobile.ads.impl.am.b bVar, am amVar) {
        this.d.b();
        this.a.a();
        this.b.a(bVar, context);
        if (amVar != null) {
            this.c.a(context, amVar);
        }
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(Context context, com.yandex.mobile.ads.impl.am.b bVar) {
        this.d.c();
        this.a.b();
        this.b.b(bVar, context);
        this.c.a();
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(com.yandex.mobile.ads.impl.aa aaVar, List<com.yandex.mobile.ads.impl.bw> list) {
        this.a.a(aaVar, list);
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(am amVar) {
        this.c.a(amVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(com.yandex.mobile.ads.impl.ba baVar) {
        this.a.a(baVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.bs
    public final void a(kc.a aVar) {
        this.d.a(aVar);
    }
}
