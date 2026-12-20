package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class _k extends AbstractC1536hl<C1831sq.a> {
    final /* synthetic */ InterfaceC1509gl.a a;

    _k(InterfaceC1509gl.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Tj<C1831sq.a> a(Context context, Mi mi) {
        return new Uj("provided_request_state", mi, new Xk().e(), new Ck());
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
