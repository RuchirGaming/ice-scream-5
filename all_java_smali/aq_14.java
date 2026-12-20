package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aq implements asp.a<ht> {
    private final Context a;
    private final ap b;
    private final ao.a c;

    @Override // com.yandex.mobile.ads.impl.aro.b
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        this.b.a(this.a, (ht) obj);
        this.c.a();
    }

    aq(Context context, ap apVar, ao.a aVar) {
        this.a = context.getApplicationContext();
        this.b = apVar;
        this.c = aVar;
    }

    @Override // com.yandex.mobile.ads.impl.aro.a
    public final void a(arz arzVar) {
        this.c.a(arzVar);
    }
}
