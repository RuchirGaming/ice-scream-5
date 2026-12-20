package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1402cl extends AbstractC1536hl<Cs> {
    final /* synthetic */ InterfaceC1509gl.a a;

    C1402cl(InterfaceC1509gl.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Tj<Cs> a(Context context, Mi mi) {
        return new Uj("sdk_fingerprinting", mi, new Xk().g(), new Ik());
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
