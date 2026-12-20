package com.yandex.mobile.ads.impl;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class ain<V extends View, T> {
    private final WeakReference<V> a;

    public abstract boolean a(V v, T t);

    public abstract void b(V v, T t);

    public ain(V v) {
        this.a = new WeakReference<>(v);
    }

    public void a(V v) {
        v.setVisibility(8);
        v.setOnClickListener(null);
        v.setOnTouchListener(null);
        v.setSelected(false);
    }

    public final V a() {
        return this.a.get();
    }

    public void a(akx akxVar, aiu aiuVar, T t) {
        View viewA = a();
        if (viewA != null) {
            aiuVar.a(akxVar, viewA);
            aiuVar.a(akxVar, new aje(viewA));
        }
    }

    public final boolean b() {
        return a() != null;
    }

    public final boolean c() {
        View viewA = a();
        return (viewA == null || fo.d(viewA) || fo.a(viewA, 1)) ? false : true;
    }

    public final boolean d() {
        return fo.b(a(), 100);
    }
}
