package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lg {
    private final C1531hg a;
    private final C1557ig b;
    private final C1504gg c;
    private final C1584jg d;

    public Lg(Ie ie) {
        this.a = new C1531hg(ie);
        this.b = new C1557ig(ie);
        this.c = new C1504gg(ie);
        this.d = new C1584jg(ie, Ba.g().s(), new Nn(C1618kn.a(ie.c()), Ba.g().t(), Cd.a(ie.c()), Ba.g().r()));
    }

    public C1504gg a() {
        return this.c;
    }

    @Deprecated
    public C1531hg b() {
        return this.a;
    }

    public C1557ig c() {
        return this.b;
    }

    public AbstractC1424dg d() {
        return this.d;
    }
}
