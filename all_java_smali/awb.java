package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awb {
    private final avl a;
    private final List<awd> b;

    public awb(avl avlVar, List<awd> list) {
        this.a = avlVar;
        this.b = list;
    }

    public final void a() {
        boolean zA = this.a.a();
        Iterator<awd> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(zA);
        }
    }
}
