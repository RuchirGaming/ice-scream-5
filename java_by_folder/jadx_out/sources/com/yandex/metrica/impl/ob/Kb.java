package com.yandex.metrica.impl.ob;

import android.content.Intent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Kb implements Lb.a {
    final /* synthetic */ Lb a;

    Kb(Lb lb) {
        this.a = lb;
    }

    @Override // com.yandex.metrica.impl.ob.Lb.a
    public boolean a(Intent intent, Lb lb) {
        return this.a.a(intent.getAction());
    }
}
