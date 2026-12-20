package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Jv {
    private final List<Bv> a;
    private final Vu b;
    private final List<String> c;
    private final int d;

    public Jv(Iv<Vu> iv, Iv<List<Bv>> iv2, Iv<List<String>> iv3, Iv<Integer> iv4) {
        this.b = iv.a();
        this.a = iv2.a();
        this.c = iv3.a();
        this.d = iv4.a().intValue();
    }

    public int a() {
        return this.d;
    }

    public Vu b() {
        return this.b;
    }

    public List<String> c() {
        return this.c;
    }

    public List<Bv> d() {
        return this.a;
    }
}
