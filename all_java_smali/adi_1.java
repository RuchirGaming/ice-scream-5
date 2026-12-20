package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adi {
    private static final Object a = new Object();
    private static volatile adi b;
    private final Map<InstreamAdView, adf> c = new WeakHashMap();

    private adi() {
    }

    public static adi a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new adi();
                }
            }
        }
        return b;
    }

    public final adf a(InstreamAdView instreamAdView) {
        adf adfVar;
        synchronized (a) {
            adfVar = this.c.get(instreamAdView);
        }
        return adfVar;
    }

    public final void a(InstreamAdView instreamAdView, adf adfVar) {
        synchronized (a) {
            this.c.put(instreamAdView, adfVar);
        }
    }

    public final boolean a(adf adfVar) {
        boolean z;
        synchronized (a) {
            Iterator<Map.Entry<InstreamAdView, adf>> it = this.c.entrySet().iterator();
            z = false;
            while (it.hasNext()) {
                if (adfVar == it.next().getValue()) {
                    it.remove();
                    z = true;
                }
            }
        }
        return z;
    }
}
