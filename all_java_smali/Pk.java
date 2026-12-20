package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Pk implements InterfaceC1774qk<At.a, C1702nq.a.C0192a> {
    private final Ok a;
    private final Sk b;
    private final Tk c;

    public Pk() {
        this(new Ok(), new Sk(), new Tk());
    }

    Pk(Ok ok, Sk sk, Tk tk) {
        this.a = ok;
        this.b = sk;
        this.c = tk;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    public C1702nq.a.C0192a a(At.a aVar) {
        C1702nq.a.C0192a c0192a = new C1702nq.a.C0192a();
        if (!TextUtils.isEmpty(aVar.a)) {
            c0192a.c = aVar.a;
        }
        if (!TextUtils.isEmpty(aVar.b)) {
            c0192a.d = aVar.b;
        }
        At.a.C0184a c0184a = aVar.c;
        if (c0184a != null) {
            c0192a.e = this.a.a(c0184a);
        }
        At.a.b bVar = aVar.d;
        if (bVar != null) {
            c0192a.f = this.b.a(bVar);
        }
        At.a.c cVar = aVar.e;
        if (cVar != null) {
            c0192a.g = this.c.a(cVar);
        }
        return c0192a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1481fk
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public At.a b(C1702nq.a.C0192a c0192a) {
        String str = TextUtils.isEmpty(c0192a.c) ? null : c0192a.c;
        String str2 = TextUtils.isEmpty(c0192a.d) ? null : c0192a.d;
        C1702nq.a.C0192a.C0193a c0193a = c0192a.e;
        At.a.C0184a c0184aB = c0193a == null ? null : this.a.b(c0193a);
        C1702nq.a.C0192a.b bVar = c0192a.f;
        At.a.b bVarB = bVar == null ? null : this.b.b(bVar);
        C1702nq.a.C0192a.c cVar = c0192a.g;
        return new At.a(str, str2, c0184aB, bVarB, cVar == null ? null : this.c.b(cVar));
    }
}
