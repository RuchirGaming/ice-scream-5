package com.yandex.mobile.ads.impl;

import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class bb {
    private final dr a;
    private boolean b;
    private boolean c;

    bb(dr drVar) {
        this.a = drVar;
    }

    final void a() {
        this.b = false;
        this.c = false;
    }

    final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.a.a(kc.b.IMPRESSION_TRACKING_START);
    }

    final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        HashMap map = new HashMap();
        map.put("failure_tracked", Boolean.FALSE);
        this.a.a(kc.b.IMPRESSION_TRACKING_SUCCESS, map);
    }
}
