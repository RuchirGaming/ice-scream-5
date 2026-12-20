package com.yandex.mobile.ads.nativeads;

import android.view.View;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ap {
    private static final Object a = new Object();
    private static volatile ap b;
    private final Map<View, bg> c = new WeakHashMap();

    ap() {
    }

    static ap a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new ap();
                }
            }
        }
        return b;
    }

    final bg a(View view) {
        bg bgVar;
        synchronized (a) {
            bgVar = this.c.get(view);
        }
        return bgVar;
    }

    final void a(View view, bg bgVar) {
        synchronized (a) {
            this.c.put(view, bgVar);
        }
    }

    final boolean a(bg bgVar) {
        Iterator<Map.Entry<View, bg>> it = this.c.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getValue() == bgVar) {
                it.remove();
                z = true;
            }
        }
        return z;
    }
}
