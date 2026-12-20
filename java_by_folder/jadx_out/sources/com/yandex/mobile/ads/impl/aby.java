package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.instream.InstreamAdBinder;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aby {
    private static final Object a = new Object();
    private static volatile aby b;
    private final Map<View, InstreamAdBinder> c = new WeakHashMap();

    private aby() {
    }

    public static aby a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new aby();
                }
            }
        }
        return b;
    }

    public final InstreamAdBinder a(View view) {
        InstreamAdBinder instreamAdBinder;
        synchronized (a) {
            instreamAdBinder = this.c.get(view);
        }
        return instreamAdBinder;
    }

    public final void a(View view, InstreamAdBinder instreamAdBinder) {
        synchronized (a) {
            this.c.put(view, instreamAdBinder);
        }
    }

    public final boolean a(InstreamAdBinder instreamAdBinder) {
        boolean z;
        synchronized (a) {
            Iterator<Map.Entry<View, InstreamAdBinder>> it = this.c.entrySet().iterator();
            z = false;
            while (it.hasNext()) {
                if (instreamAdBinder == it.next().getValue()) {
                    it.remove();
                    z = true;
                }
            }
        }
        return z;
    }
}
