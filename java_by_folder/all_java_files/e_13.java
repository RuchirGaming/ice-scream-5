package com.yandex.mobile.ads.mediation.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.hg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e implements com.yandex.mobile.ads.nativeads.t {
    private final a a;

    interface a {
        void a(com.yandex.mobile.ads.nativeads.s sVar);
    }

    e(a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.t
    public final com.yandex.mobile.ads.nativeads.s a(Context context, hg hgVar) {
        com.yandex.mobile.ads.nativeads.s sVar = new com.yandex.mobile.ads.nativeads.s(context, hgVar);
        this.a.a(sVar);
        return sVar;
    }
}
