package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ec {
    private final Context a;
    private final Gy b;
    private final C1872uf c;

    public Ec(Context context, C1872uf c1872uf) {
        this(context, c1872uf, Ba.g().p().f());
    }

    public void a(W w, Bundle bundle) {
        if (w.q()) {
            return;
        }
        this.b.execute(new Fc(this.a, w, bundle, this.c));
    }

    Ec(Context context, C1872uf c1872uf, Gy gy) {
        this.a = context;
        this.b = gy;
        this.c = c1872uf;
    }

    public void a(File file) {
        this.b.execute(new RunnableC1479fi(this.a, file, new Dc(this)));
    }

    public void a(C1846tf c1846tf, W w, Ge ge) {
        this.c.a(c1846tf, ge).a(w, ge);
        this.c.a(c1846tf.b(), c1846tf.c().intValue(), c1846tf.d());
    }
}
