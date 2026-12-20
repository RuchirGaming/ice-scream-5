package com.yandex.metrica.impl.ob;

import android.location.Location;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1777qn implements Ga {
    private Fn a;
    private C1802rn b;
    private final List<C1880un<?>> c;
    private final InterfaceC1404cn<Em> d;
    private final InterfaceC1404cn<Em> e;
    private final InterfaceC1404cn<Em> f;
    private final InterfaceC1404cn<Jm> g;
    private final Fa h;
    private boolean i;

    public C1777qn(C1802rn c1802rn, Fn fn) {
        this(c1802rn, fn, Ba.g().r());
    }

    @Override // com.yandex.metrica.impl.ob.Ga
    public void a() {
        if (this.i) {
            Iterator<C1880un<?>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    public Location b() {
        if (this.i) {
            return this.a.a();
        }
        return null;
    }

    public void c() {
        if (this.i) {
            this.h.c();
            Iterator<C1880un<?>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void d() {
        this.h.d();
        Iterator<C1880un<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    private C1777qn(C1802rn c1802rn, Fn fn, Mj mj) {
        this(c1802rn, fn, new Om(c1802rn, mj), new Ym(c1802rn, mj), new Bn(c1802rn), new Mm(c1802rn, mj, fn), new Fa.a());
    }

    C1777qn(C1802rn c1802rn, Fn fn, AbstractC1931wm abstractC1931wm, AbstractC1931wm abstractC1931wm2, Bn bn, Mm mm, Fa.a aVar) {
        Em em;
        Em em2;
        Em em3;
        this.b = c1802rn;
        _m _mVar = c1802rn.d;
        Jm jm = null;
        if (_mVar != null) {
            this.i = _mVar.g;
            Em em4 = _mVar.n;
            em2 = _mVar.o;
            em3 = _mVar.p;
            jm = _mVar.q;
            em = em4;
        } else {
            em = null;
            em2 = null;
            em3 = null;
        }
        this.a = fn;
        C1880un<Em> c1880unA = abstractC1931wm.a(fn, em2);
        C1880un<Em> c1880unA2 = abstractC1931wm2.a(fn, em);
        C1880un<Em> c1880unA3 = bn.a(fn, em3);
        C1880un<Jm> c1880unA4 = mm.a(jm);
        this.c = Arrays.asList(c1880unA, c1880unA2, c1880unA3, c1880unA4);
        this.d = c1880unA2;
        this.e = c1880unA;
        this.f = c1880unA3;
        this.g = c1880unA4;
        this.h = aVar.a(this.b.a.b, this, this.a.b());
        this.a.b().a(this.h);
    }

    public void a(C1411cu c1411cu) {
        this.a.a(c1411cu);
    }

    public void a(_m _mVar) {
        this.i = _mVar != null && _mVar.g;
        this.a.a(_mVar);
        this.d.a(_mVar == null ? null : _mVar.n);
        this.e.a(_mVar == null ? null : _mVar.o);
        this.f.a(_mVar == null ? null : _mVar.p);
        this.g.a(_mVar != null ? _mVar.q : null);
        a();
    }
}
