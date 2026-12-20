package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Fc implements Runnable {
    private final Context a;
    private final W b;
    private final Bundle c;
    private final C1872uf d;

    Fc(Context context, W w, Bundle bundle, C1872uf c1872uf) {
        this.a = context;
        this.b = w;
        this.c = bundle;
        this.d = c1872uf;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1846tf c1846tfA;
        Ce ce = new Ce(this.c);
        if (Ce.a(ce, this.a) || (c1846tfA = C1846tf.a(ce)) == null) {
            return;
        }
        Ge ge = new Ge(ce);
        this.d.a(c1846tfA, ge).a(this.b, ge);
    }
}
