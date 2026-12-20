package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1375bl extends AbstractC1536hl<C1619ko> {
    final /* synthetic */ InterfaceC1509gl.a a;

    C1375bl(InterfaceC1509gl.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Tj<C1619ko> a(Context context, Mi mi) {
        return new Uj("app_permissions_state", mi, new Xk().a(), new C1347ak());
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
