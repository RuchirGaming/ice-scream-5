package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1431dn implements C1996z.b, C1737p.b, Te {
    private List<C1377bn> a;
    private final C1996z b;
    private final C1618kn c;
    private final C1737p d;
    private volatile _m e;
    private final Set<WeakReference<InterfaceC1404cn<_m>>> f;
    private final Object g;

    public C1431dn(Context context) {
        this(Ba.g().c(), C1618kn.a(context), InterfaceC1509gl.a.a(C1411cu.class).a(context), Ba.g().b());
    }

    private _m c() {
        C1737p.a aVarB = this.d.b();
        C1996z.a.EnumC0200a enumC0200aB = this.b.b();
        for (C1377bn c1377bn : this.a) {
            if (c1377bn.b.a.contains(enumC0200aB) && c1377bn.b.b.contains(aVarB)) {
                return c1377bn.a;
            }
        }
        return null;
    }

    private void d() {
        _m _mVarC = c();
        if (C1818sd.a(this.e, _mVarC)) {
            return;
        }
        this.c.a(_mVarC);
        this.e = _mVarC;
        a(this.e);
    }

    public void a() {
        synchronized (this.g) {
            this.b.a(this);
            this.d.a(this);
        }
    }

    public synchronized void b() {
        d();
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        synchronized (this.g) {
            this.d.b(this);
            this.b.b(this);
        }
    }

    public synchronized void a(InterfaceC1404cn<_m> interfaceC1404cn) {
        this.f.add(new WeakReference<>(interfaceC1404cn));
    }

    C1431dn(C1996z c1996z, C1618kn c1618kn, Tj<C1411cu> tj, C1737p c1737p) {
        this.f = new HashSet();
        this.g = new Object();
        this.b = c1996z;
        this.c = c1618kn;
        this.d = c1737p;
        this.a = tj.read().r;
    }

    public synchronized void a(C1411cu c1411cu) {
        this.a = c1411cu.r;
        this.e = c();
        this.c.a(c1411cu, this.e);
        a(this.e);
    }

    @Override // com.yandex.metrica.impl.ob.C1737p.b
    public synchronized void a(C1737p.a aVar) {
        d();
    }

    @Override // com.yandex.metrica.impl.ob.C1996z.b
    public synchronized void a(C1996z.a.EnumC0200a enumC0200a) {
        d();
    }

    private void a(_m _mVar) {
        Iterator<WeakReference<InterfaceC1404cn<_m>>> it = this.f.iterator();
        while (it.hasNext()) {
            InterfaceC1404cn<_m> interfaceC1404cn = it.next().get();
            if (interfaceC1404cn != null) {
                interfaceC1404cn.a(_mVar);
            }
        }
    }
}
