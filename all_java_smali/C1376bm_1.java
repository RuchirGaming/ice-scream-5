package com.yandex.metrica.impl.ob;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1376bm {
    private final List<_l> a;
    private final InterfaceC1403cm b;
    private final AtomicBoolean c = new AtomicBoolean(true);

    public C1376bm(List<_l> list, InterfaceC1403cm interfaceC1403cm) {
        this.a = list;
        this.b = interfaceC1403cm;
    }

    private void d() {
        this.b.b();
    }

    private void e() {
        if (this.a.isEmpty()) {
            d();
            return;
        }
        boolean zA = false;
        Iterator<_l> it = this.a.iterator();
        while (it.hasNext()) {
            zA |= it.next().a();
        }
        if (zA) {
            d();
        }
    }

    public void a() {
        this.c.set(false);
    }

    public void b() {
        this.c.set(true);
    }

    public void c() {
        if (this.c.get()) {
            e();
        }
    }
}
