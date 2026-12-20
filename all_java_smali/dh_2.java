package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class dh {
    private final dg a;
    private final ka b;

    public dh(Context context, de deVar, com.yandex.mobile.ads.b bVar, String str) {
        this.a = new dg(deVar, bVar, str);
        this.b = ka.a(context);
    }

    public final void a(kc.a aVar) {
        this.a.a(aVar);
    }

    public final void a(String str) {
        fl flVar = new fl(new HashMap());
        flVar.a("asset_name", str);
        flVar.a(this.a.a());
        this.b.a(new kc(kc.b.BINDING_FAILURE, flVar.a()));
    }
}
