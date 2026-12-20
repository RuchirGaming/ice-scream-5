package com.yandex.metrica.impl.ob;

import android.util.SparseArray;
import com.yandex.metrica.impl.ob.K.c;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class J extends SparseArray<Ob.a> {
    final /* synthetic */ K a;

    J(K k) {
        this.a = k;
        put(47, new K.b(this.a.a));
        K k2 = this.a;
        put(66, k2.new c(k2.a));
        put(89, new K.a(this.a.a));
    }
}
