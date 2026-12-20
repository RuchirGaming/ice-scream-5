package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.impl.ob.InterfaceC1342af;
import com.yandex.metrica.impl.ob.Ye;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.if, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cif<COMPONENT extends InterfaceC1342af & Ye> implements Xe, Zt, Te, _e {
    private final Context a;
    private final Le b;
    private final Af<COMPONENT> c;
    private final C1437du d;
    private final C1691nf e;
    private COMPONENT f;
    private Ze g;
    private List<Zt> h;
    private final Me<InterfaceC1898vf> i;

    public Cif(Context context, Le le, Ge ge, Af<COMPONENT> af) {
        this(context, le, ge, new C1691nf(ge.b), af, new Me(), Rt.a());
    }

    private COMPONENT c() {
        if (this.f == null) {
            synchronized (this) {
                COMPONENT component = (COMPONENT) this.c.b(this.a, this.b, this.e.a(), this.d);
                this.f = component;
                this.h.add((Zt) component);
            }
        }
        return this.f;
    }

    public void a(W w, Ge ge) {
        a();
        InterfaceC1342af interfaceC1342afB = C1789ra.a(w.l()) ? b() : c();
        if (!C1789ra.b(w.l())) {
            a(ge.b);
        }
        interfaceC1342afB.a(w);
    }

    public synchronized void b(InterfaceC1898vf interfaceC1898vf) {
        this.i.b(interfaceC1898vf);
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        COMPONENT component = this.f;
        if (component != null) {
            ((Te) component).destroy();
        }
        Ze ze = this.g;
        if (ze != null) {
            ze.destroy();
        }
    }

    private Ze b() {
        if (this.g == null) {
            synchronized (this) {
                Ze zeA = this.c.a(this.a, this.b, this.e.a(), this.d);
                this.g = zeA;
                this.h.add(zeA);
            }
        }
        return this.g;
    }

    public Cif(Context context, Le le, Ge ge, C1691nf c1691nf, Af<COMPONENT> af, Me<InterfaceC1898vf> me, Rt rt) {
        this.h = new ArrayList();
        this.a = context;
        this.b = le;
        this.e = c1691nf;
        this.c = af;
        this.i = me;
        this.d = rt.b(context, le, ge.a);
        rt.a(this.b, this);
    }

    private void a() {
        b().b();
    }

    public synchronized void a(Ge.a aVar) {
        this.e.a(aVar);
        Ze ze = this.g;
        if (ze != null) {
            ze.a(aVar);
        }
        COMPONENT component = this.f;
        if (component != null) {
            component.a(aVar);
        }
    }

    public synchronized void a(InterfaceC1898vf interfaceC1898vf) {
        this.i.a(interfaceC1898vf);
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public synchronized void a(C1411cu c1411cu) {
        Iterator<Zt> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(c1411cu);
        }
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public synchronized void a(Tt tt, C1411cu c1411cu) {
        Iterator<Zt> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(tt, c1411cu);
        }
    }

    @Override // com.yandex.metrica.impl.ob._e
    public void a(Ge ge) {
        this.d.a(ge.a);
        a(ge.b);
    }
}
