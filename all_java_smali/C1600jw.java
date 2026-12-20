package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1600jw {
    private final Hw a;
    private final _w b;
    private final _w c;
    private final _w d;

    C1600jw(Xw xw) {
        this(new Hw(xw == null ? null : xw.e), new _w(xw == null ? null : xw.f), new _w(xw == null ? null : xw.h), new _w(xw != null ? xw.g : null));
    }

    void a(Xw xw) {
        this.a.c(xw.e);
        this.b.c(xw.f);
        this.c.c(xw.h);
        this.d.c(xw.g);
    }

    AbstractC1573iw<?> b() {
        return this.b;
    }

    AbstractC1573iw<?> c() {
        return this.a;
    }

    AbstractC1573iw<?> d() {
        return this.c;
    }

    C1600jw(Hw hw, _w _wVar, _w _wVar2, _w _wVar3) {
        this.a = hw;
        this.b = _wVar;
        this.c = _wVar2;
        this.d = _wVar3;
    }

    synchronized AbstractC1573iw<?> a() {
        return this.d;
    }
}
