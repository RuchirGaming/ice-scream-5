package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;
import java.io.Closeable;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lf implements Ye, Rf, Ze {
    private final Context a;
    private final Le b;
    private final C1659ma c;
    private Mf d;
    private C1769qf e;
    private final CounterConfiguration.a f;

    static class a {
        a() {
        }

        public Mf a(Context context, Le le, C1411cu c1411cu, Qf.a aVar) {
            return new Mf(new Qf.b(context, le.b()), c1411cu, aVar);
        }
    }

    static class b {
        b() {
        }

        public C1659ma<Lf> a(Lf lf, AbstractC1518gu abstractC1518gu, Sf sf, Jj jj) {
            return new C1659ma<>(lf, abstractC1518gu.a(), sf, jj);
        }
    }

    public Lf(Context context, Le le, Ge.a aVar, C1411cu c1411cu, AbstractC1518gu abstractC1518gu, CounterConfiguration.a aVar2) {
        this(context, le, aVar, c1411cu, abstractC1518gu, aVar2, new Sf(), new b(), new a(), new C1769qf(context, le), new Jj(C1616kl.a(context).b(le)));
    }

    @Override // com.yandex.metrica.impl.ob.We
    public Le a() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public void a(Tt tt, C1411cu c1411cu) {
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1369bf
    public void b() {
        if (this.e.a(this.d.a().H())) {
            a(C1789ra.a());
            this.e.a();
        }
    }

    @Override // com.yandex.metrica.impl.ob.Rf
    public Qf c() {
        return this.d.a();
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        C1818sd.a((Closeable) this.c);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1342af
    public void a(Ge.a aVar) {
        this.d.a(aVar);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1342af
    public void a(W w) {
        this.c.a(w);
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public synchronized void a(C1411cu c1411cu) {
        this.d.a(c1411cu);
        this.e.a(c1411cu.B);
    }

    public Lf(Context context, Le le, Ge.a aVar, C1411cu c1411cu, AbstractC1518gu abstractC1518gu, CounterConfiguration.a aVar2, Sf sf, b bVar, a aVar3, C1769qf c1769qf, Jj jj) {
        this.a = context;
        this.b = le;
        this.e = c1769qf;
        this.f = aVar2;
        this.c = bVar.a(this, abstractC1518gu, sf, jj);
        synchronized (this) {
            this.e.a(c1411cu.B);
            this.d = aVar3.a(context, le, c1411cu, new Qf.a(aVar));
        }
    }
}
