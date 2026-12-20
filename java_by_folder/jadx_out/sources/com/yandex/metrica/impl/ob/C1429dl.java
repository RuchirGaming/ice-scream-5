package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1429dl extends AbstractC1536hl<To> {
    final /* synthetic */ InterfaceC1509gl.a a;

    C1429dl(InterfaceC1509gl.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Tj<To> a(Context context, Mi mi) {
        return new Uj("preload_info", mi, new Xk().d(), new Uo());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Mi c(Context context) {
        return C1616kl.a(context).h();
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Mi d(Context context) {
        return C1616kl.a(context).i();
    }
}
