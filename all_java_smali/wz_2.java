package com.yandex.metrica.impl.ob;

import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class wz<D> implements uz<D> {
    private final Comparator<D> a;
    private final int b;
    private final InterfaceC1468ey c;
    final long d;
    private D e;
    private int f;
    private long g;

    public wz(Comparator<D> comparator, InterfaceC1468ey interfaceC1468ey, int i, long j) {
        this.a = comparator;
        this.b = i;
        this.c = interfaceC1468ey;
        this.d = TimeUnit.SECONDS.toMillis(j);
    }

    private void a() {
        this.f = 0;
        this.g = this.c.c();
    }

    private boolean b() {
        return this.c.c() - this.g >= this.d;
    }

    @Override // com.yandex.metrica.impl.ob.uz
    public xz<D> get(D d) {
        if (a(d)) {
            a();
            return new xz<>(xz.a.NEW, this.e);
        }
        int i = this.f + 1;
        this.f = i;
        this.f = i % this.b;
        if (b()) {
            a();
            return new xz<>(xz.a.REFRESH, this.e);
        }
        if (this.f != 0) {
            return new xz<>(xz.a.NOT_CHANGED, this.e);
        }
        a();
        return new xz<>(xz.a.REFRESH, this.e);
    }

    private boolean a(D d) {
        D d2 = this.e;
        if (d2 == d) {
            return false;
        }
        if (this.a.compare(d2, d) == 0) {
            this.e = d;
            return false;
        }
        this.e = d;
        return true;
    }
}
