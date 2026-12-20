package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avu implements avt.b {
    private final List<awc> a;
    private final awb b;
    private final avt c;
    private boolean d;

    avu(avj avjVar, List<awc> list, awb awbVar) {
        this.a = list;
        this.b = awbVar;
        this.c = new avt(avjVar);
    }

    public final void a() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.c.a(this);
        this.c.a();
    }

    public final void b() {
        if (this.d) {
            this.c.a((avt.b) null);
            this.c.b();
            this.d = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.avt.b
    public final void a(long j, long j2) {
        Iterator<awc> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(j, j2);
        }
        this.b.a();
    }
}
