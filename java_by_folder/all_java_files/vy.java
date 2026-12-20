package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class vy {
    private a a;
    private wd b;

    public interface a {
    }

    public abstract vz a(lq[] lqVarArr, tv tvVar) throws kz;

    public abstract void a(Object obj);

    public final void a(a aVar, wd wdVar) {
        this.a = aVar;
        this.b = wdVar;
    }

    protected final wd a() {
        return (wd) xu.b(this.b);
    }
}
