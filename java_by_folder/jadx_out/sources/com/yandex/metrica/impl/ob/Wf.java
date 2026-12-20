package com.yandex.metrica.impl.ob;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wf<BaseHandler> extends Xf<BaseHandler> {
    private final List<BaseHandler> a;

    public Wf(List<BaseHandler> list) {
        this.a = Collections.unmodifiableList(list);
    }

    @Override // com.yandex.metrica.impl.ob.Xf
    public List<? extends BaseHandler> a() {
        return this.a;
    }
}
