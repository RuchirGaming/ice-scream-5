package com.yandex.metrica.impl.ob;

import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Wt implements Y.a {
    final /* synthetic */ It a;
    final /* synthetic */ Xt b;

    Wt(Xt xt, It it) {
        this.b = xt;
        this.a = it;
    }

    @Override // com.yandex.metrica.impl.ob.Y.a
    public void a(int i, Bundle bundle) {
        this.b.a(i, bundle, this.a);
    }
}
