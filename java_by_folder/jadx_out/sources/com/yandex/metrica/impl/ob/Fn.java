package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.Location;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Fn {
    private c a;
    private a b;
    private b c;
    private Context d;
    private _m e;
    private Hn f;
    private Jn g;
    private C1983ym h;
    private final C1672mn i;
    private Fm j;
    private Map<String, C1699nn> k;

    public static class a {
        public Fm a(T<Location> t, C1672mn c1672mn) {
            return new Fm(t, c1672mn);
        }
    }

    public static class b {
        public C1699nn a(_m _mVar, T<Location> t, Jn jn, C1983ym c1983ym) {
            return new C1699nn(_mVar, t, jn, c1983ym);
        }
    }

    public static class c {
        public Hn a(Context context, T<Location> t) {
            return new Hn(context, t);
        }
    }

    public Fn(Context context, _m _mVar, Jn jn, C1983ym c1983ym, Bt bt) {
        this(context, _mVar, new c(), new C1672mn(bt), new a(), new b(), jn, c1983ym);
    }

    private C1699nn c() {
        if (this.f == null) {
            this.f = this.a.a(this.d, null);
        }
        if (this.j == null) {
            this.j = this.b.a(this.f, this.i);
        }
        return this.c.a(this.e, this.j, this.g, this.h);
    }

    public void a(Location location) {
        String provider = location.getProvider();
        C1699nn c1699nnC = this.k.get(provider);
        if (c1699nnC == null) {
            c1699nnC = c();
            this.k.put(provider, c1699nnC);
        } else {
            c1699nnC.a(this.e);
        }
        c1699nnC.a(location);
    }

    public C1672mn b() {
        return this.i;
    }

    Fn(Context context, _m _mVar, c cVar, C1672mn c1672mn, a aVar, b bVar, Jn jn, C1983ym c1983ym) {
        this.k = new HashMap();
        this.d = context;
        this.e = _mVar;
        this.a = cVar;
        this.i = c1672mn;
        this.b = aVar;
        this.c = bVar;
        this.g = jn;
        this.h = c1983ym;
    }

    public Location a() {
        return this.i.b();
    }

    public void a(_m _mVar) {
        this.e = _mVar;
    }

    public void a(C1411cu c1411cu) {
        Bt bt = c1411cu.Q;
        if (bt != null) {
            this.i.b(bt);
        }
    }
}
