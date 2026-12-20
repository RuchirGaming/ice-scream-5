package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class di {
    private final dg a;
    private final ka b;

    public di(Context context, de deVar, com.yandex.mobile.ads.b bVar, String str) {
        this.a = new dg(deVar, bVar, str);
        this.b = ka.a(context);
    }

    public final void a(kc.a aVar) {
        this.a.a(aVar);
    }

    public final void a(List<String> list) {
        fl flVar = new fl(new HashMap());
        flVar.a("assets", list);
        flVar.a(this.a.a());
        this.b.a(new kc(kc.b.EXPECTED_VIEW_MISSING, flVar.a()));
    }
}
