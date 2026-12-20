package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.ResultReceiver;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ie implements Ye, Zt, _e {
    private final Context a;
    private final Le b;
    private final Rt c;
    private final C1437du d;
    private final C1691nf e;
    private final C1698nm f;
    private final C1477fg<AbstractC1424dg, Ie> g;
    private final C1715od<Ie> h;
    private List<Pa> i;
    private final Me<C2002zf> j;
    private final Wr k;
    private C1831sq l;
    private final H m;
    private final Object n;

    public Ie(Context context, Rt rt, Le le, Ge ge, Wr wr) {
        this(context, rt, le, ge, new C1691nf(ge.b), wr, new Me(), new Ke(), new I(), new C1698nm(new C1698nm.f(), new C1698nm.c(), Ba.g().p().b(), "ServicePublic"));
    }

    public void a(Ge.a aVar) {
        this.e.a(aVar);
    }

    public synchronized void b(C2002zf c2002zf) {
        this.j.b(c2002zf);
    }

    public Context c() {
        return this.a;
    }

    public Wr d() {
        return this.k;
    }

    @Override // com.yandex.metrica.impl.ob.Te
    public void destroy() {
        C1818sd.a((Closeable) this.h);
    }

    public synchronized void a(C2002zf c2002zf) {
        this.j.a(c2002zf);
        a(c2002zf, C1388by.a(this.d.d().o));
    }

    public Ge.a b() {
        return this.e.a();
    }

    private void b(C1411cu c1411cu) {
        synchronized (this.n) {
            Iterator it = this.j.a().iterator();
            while (it.hasNext()) {
                a((F) it.next(), C1388by.a(c1411cu.o));
            }
            ArrayList arrayList = new ArrayList();
            for (Pa pa : this.i) {
                if (pa.a(c1411cu, new Ft())) {
                    a(pa.c(), pa.a());
                } else {
                    arrayList.add(pa);
                }
            }
            this.i = new ArrayList(arrayList);
            if (!arrayList.isEmpty()) {
                this.h.b();
            }
        }
    }

    Ie(Context context, Rt rt, Le le, Ge ge, C1691nf c1691nf, Wr wr, Me<C2002zf> me, Ke ke, I i, C1698nm c1698nm) {
        this.i = new ArrayList();
        this.n = new Object();
        this.a = context.getApplicationContext();
        this.b = le;
        this.c = rt;
        this.e = c1691nf;
        this.j = me;
        this.g = ke.a(this);
        C1437du c1437duB = this.c.b(this.a, this.b, ge.a);
        this.d = c1437duB;
        this.f = c1698nm;
        c1698nm.a(this.a, c1437duB.d());
        this.m = i.a(this.d, this.f, this.a);
        this.h = ke.a(this, this.d);
        this.k = wr;
        this.c.a(this.b, this);
    }

    public void a(W w, C2002zf c2002zf) {
        this.g.a(w, c2002zf);
    }

    @Override // com.yandex.metrica.impl.ob.We
    public Le a() {
        return this.b;
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public void a(C1411cu c1411cu) {
        this.f.a(c1411cu);
        b(c1411cu);
        if (this.l == null) {
            this.l = Ba.g().k();
        }
        this.l.a(c1411cu);
    }

    @Override // com.yandex.metrica.impl.ob.Zt
    public void a(Tt tt, C1411cu c1411cu) {
        synchronized (this.n) {
            for (Pa pa : this.i) {
                Y.a(pa.c(), tt, this.m.a(pa.a()));
            }
            this.i.clear();
        }
    }

    private void a(F f, Map<String, String> map) {
        f.a(this.m.a(map));
    }

    public void a(Pa pa) {
        ResultReceiver resultReceiverC;
        Map<String, String> map = new HashMap<>();
        List<String> listB = null;
        if (pa != null) {
            listB = pa.b();
            resultReceiverC = pa.c();
            map = pa.a();
        } else {
            resultReceiverC = null;
        }
        boolean zA = this.d.a(listB, map);
        if (!zA) {
            a(resultReceiverC, map);
        }
        if (!this.d.e()) {
            if (zA) {
                a(resultReceiverC, map);
            }
        } else {
            synchronized (this.n) {
                if (zA && pa != null) {
                    this.i.add(pa);
                }
            }
            this.h.b();
        }
    }

    @Override // com.yandex.metrica.impl.ob._e
    public void a(Ge ge) {
        this.d.a(ge.a);
        a(ge.b);
    }

    private void a(ResultReceiver resultReceiver, Map<String, String> map) {
        Y.a(resultReceiver, this.m.a(map));
    }
}
