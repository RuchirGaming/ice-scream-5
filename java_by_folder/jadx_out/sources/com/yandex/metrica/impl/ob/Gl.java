package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Sy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gl<R, M extends Sy> implements Sy {
    public final R a;
    public final M b;

    public Gl(R r, M m) {
        this.a = r;
        this.b = m;
    }

    @Override // com.yandex.metrica.impl.ob.Sy
    public int a() {
        return this.b.a();
    }

    public String toString() {
        return "Result{result=" + this.a + ", metaInfo=" + this.b + '}';
    }
}
