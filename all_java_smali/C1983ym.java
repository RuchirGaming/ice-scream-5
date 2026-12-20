package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1983ym {
    private _m a;
    private final Pi b;
    private final Oi c;

    public C1983ym(_m _mVar, Pi pi, Oi oi) {
        this.a = _mVar;
        this.b = pi;
        this.c = oi;
    }

    private void b(_m _mVar) {
        if (this.c.c() > ((long) _mVar.f)) {
            this.c.c((int) (_mVar.f * 0.1f));
        }
    }

    private void c(_m _mVar) {
        if (this.b.c() > ((long) _mVar.f)) {
            this.b.c((int) (_mVar.f * 0.1f));
        }
    }

    public void a() {
        _m _mVar = this.a;
        if (_mVar != null) {
            c(_mVar);
            b(this.a);
        }
    }

    public void a(_m _mVar) {
        this.a = _mVar;
    }
}
