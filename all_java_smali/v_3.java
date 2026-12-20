package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class v implements ag {
    private static final SparseArray<u> c;
    private final an a = an.a();
    private final WeakReference<ae> b;

    @Override // com.yandex.mobile.ads.impl.ag
    public final boolean a_() {
        return false;
    }

    public v(ae aeVar) {
        this.b = new WeakReference<>(aeVar);
    }

    final void a(cf cfVar) {
        ae aeVar = this.b.get();
        if (aeVar != null) {
            this.a.a(aeVar.p(), (arm) cfVar);
        }
    }

    public final void a() {
        ae aeVar = this.b.get();
        if (aeVar != null) {
            this.a.a(aeVar.p(), fc.a(aeVar));
        }
    }

    public final void b() {
        a();
        this.b.clear();
    }

    public static u a(int i) {
        return c.get(i, y.t);
    }

    static {
        SparseArray<u> sparseArray = new SparseArray<>();
        c = sparseArray;
        sparseArray.put(6, y.j);
        c.put(2, y.g);
        c.put(5, y.e);
        c.put(8, y.f);
        c.put(10, y.m);
        c.put(4, y.m);
        c.put(9, y.h);
        c.put(7, y.l);
        c.put(11, y.o);
    }
}
