package com.yandex.mobile.ads.mediation.banner;

import android.content.Context;
import com.yandex.mobile.ads.impl.aa;
import com.yandex.mobile.ads.impl.bs;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class h implements b {
    private final WeakReference<com.yandex.mobile.ads.impl.a> a;
    private final bs b;

    @Override // com.yandex.mobile.ads.mediation.banner.b
    public final void a(Context context) {
    }

    public h(com.yandex.mobile.ads.impl.a aVar) {
        this.a = new WeakReference<>(aVar);
        this.b = new bs(aVar.s());
    }

    @Override // com.yandex.mobile.ads.mediation.banner.b
    public final void a(Context context, aa<String> aaVar) {
        com.yandex.mobile.ads.impl.a aVar = this.a.get();
        if (aVar != null) {
            this.b.a(context, aaVar);
            this.b.b(context, aaVar);
            aVar.b(aaVar);
        }
    }
}
