package com.yandex.metrica.impl.ob;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Ng<BaseHandler> {
    private final Ug a;

    public Ng(Ug ug) {
        this.a = ug;
    }

    public Ug a() {
        return this.a;
    }

    public abstract void a(List<BaseHandler> list);
}
