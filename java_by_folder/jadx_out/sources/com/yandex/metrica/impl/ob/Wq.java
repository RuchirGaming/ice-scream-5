package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.IIdentifierCallback;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wq extends Yx {
    final /* synthetic */ Context a;
    final /* synthetic */ IIdentifierCallback b;
    final /* synthetic */ List c;
    final /* synthetic */ C1434dr d;

    Wq(C1434dr c1434dr, Context context, IIdentifierCallback iIdentifierCallback, List list) {
        this.d = c1434dr;
        this.a = context;
        this.b = iIdentifierCallback;
        this.c = list;
    }

    @Override // com.yandex.metrica.impl.ob.Yx
    public void a() throws Exception {
        this.d.a.a(this.a).a(this.b, this.c);
    }
}
