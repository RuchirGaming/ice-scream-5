package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C1435ds;
import com.yandex.metrica.impl.ob.C1435ds.d;
import com.yandex.metrica.impl.ob.InterfaceC1409cs;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1543hs<T extends C1435ds, IA, A extends InterfaceC1409cs<IA, A>, L extends C1435ds.d<T, C1435ds.c<A>>> {
    private T a;
    private L b;
    private C1435ds.c<A> c;

    public AbstractC1543hs(L l, C1411cu c1411cu, A a) {
        this.b = l;
        C1742pe.a().a(this, C1975ye.class, C1871ue.a(new C1516gs(this)).a());
        a((C1435ds.c) new C1435ds.c<>(c1411cu, a));
    }

    protected synchronized void a(C1435ds.c<A> cVar) {
        this.c = cVar;
    }

    public synchronized A b() {
        return this.c.b;
    }

    public synchronized C1411cu c() {
        return this.c.a;
    }

    public synchronized void d() {
        this.a = null;
    }

    public synchronized void a(IA ia) {
        if (!this.c.b.b(ia)) {
            a((C1435ds.c) new C1435ds.c<>(c(), this.c.b.a(ia)));
            d();
        }
    }

    public synchronized void a(C1411cu c1411cu) {
        a((C1435ds.c) new C1435ds.c<>(c1411cu, b()));
        d();
    }

    public synchronized T a() {
        if (this.a == null) {
            this.a = (T) this.b.a(this.c);
        }
        return this.a;
    }
}
