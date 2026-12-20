package com.yandex.metrica.impl.ob;

import com.yandex.metrica.IIdentifierCallback;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Vq extends Yx {
    final /* synthetic */ IIdentifierCallback a;
    final /* synthetic */ List b;
    final /* synthetic */ C1434dr c;

    Vq(C1434dr c1434dr, IIdentifierCallback iIdentifierCallback, List list) {
        this.c = c1434dr;
        this.a = iIdentifierCallback;
        this.b = list;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() throws Exception {
        if (this.c.a.d() != null) {
            this.c.a.d().a(this.a, this.b);
        }
    }
}
