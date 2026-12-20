package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ap {
    private static final Object a = new Object();
    private static volatile ap b;
    private final Map<a, Object> c = new WeakHashMap();

    public interface a {
        void a(Context context, ht htVar);
    }

    private ap() {
    }

    public static ap a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new ap();
                }
            }
        }
        return b;
    }

    public final void a(a aVar) {
        synchronized (a) {
            if (!this.c.containsKey(aVar)) {
                this.c.put(aVar, null);
            }
        }
    }

    public final void a(Context context, ht htVar) {
        synchronized (a) {
            hs.a().a(context, htVar);
            Iterator<a> it = this.c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(context, htVar);
            }
        }
    }
}
