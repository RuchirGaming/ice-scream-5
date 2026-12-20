package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iu {
    private final Object a = new Object();
    private final WeakHashMap<iw, Object> b = new WeakHashMap<>();

    iu() {
    }

    public final void a(iw iwVar) {
        synchronized (this.a) {
            this.b.put(iwVar, null);
        }
    }

    public final void b(iw iwVar) {
        synchronized (this.a) {
            this.b.remove(iwVar);
        }
    }

    final void a(io ioVar) {
        synchronized (this.a) {
            b(ioVar);
        }
    }

    final void a() {
        synchronized (this.a) {
            b((io) null);
        }
    }

    private void b(io ioVar) {
        Iterator<iw> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            it.next().a(ioVar);
        }
        this.b.clear();
    }
}
