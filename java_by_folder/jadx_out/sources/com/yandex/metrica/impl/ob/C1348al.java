package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1348al extends AbstractC1536hl<List<C1803ro>> {
    final /* synthetic */ InterfaceC1509gl.a a;

    C1348al(InterfaceC1509gl.a aVar) {
        this.a = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1536hl
    protected Tj<List<C1803ro>> a(Context context, Mi mi) {
        return new Uj("permission_list", mi, new Xk().b(), new C1981yk());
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
