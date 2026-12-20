package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ei {
    private final Object a = new Object();
    private final Map<eh, Long> b = new HashMap();
    private final List<eg> c = new ArrayList();

    public final void a(eh ehVar) {
        synchronized (this.a) {
            this.b.put(ehVar, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    public final void b(eh ehVar) {
        a(ehVar, new em());
    }

    public final void a(eh ehVar, ek ekVar) {
        synchronized (this.a) {
            Long l = this.b.get(ehVar);
            if (l != null) {
                this.b.remove(ehVar);
                this.c.add(new eg(ehVar, ekVar.a(SystemClock.elapsedRealtime() - l.longValue())));
            }
        }
    }

    public final void a() {
        synchronized (this.a) {
            this.b.clear();
            this.c.clear();
        }
    }

    public final List<eg> b() {
        return new ArrayList(this.c);
    }
}
