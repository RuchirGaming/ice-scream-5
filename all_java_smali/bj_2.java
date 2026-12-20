package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.mediation.base.a;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bj<T extends com.yandex.mobile.ads.mediation.base.a> {
    private final T a;
    private final bv b;
    private final bi c;

    bj(T t, bv bvVar, bi biVar) {
        this.a = t;
        this.b = bvVar;
        this.c = biVar;
    }

    public final T a() {
        return this.a;
    }

    public final bv b() {
        return this.b;
    }

    final Map<String, Object> a(Context context) {
        return this.c.a(context);
    }

    final Map<String, String> c() {
        return this.c.a(this.b);
    }
}
