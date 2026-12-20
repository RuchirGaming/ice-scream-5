package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Qv implements InterfaceC1761px {
    private final Uv a;
    private final Ij b;
    private final InterfaceC1967xw c;
    private final a d;
    private final boolean e;

    static class a {
        a() {
        }

        C1521gx a(Zw zw, List<C1628kx> list) {
            return zw.h ? new C1811rw() : new C1681mw(list);
        }
    }

    static class b {
        b() {
        }

        Qv a(Uv uv, Ij ij, boolean z, InterfaceC1967xw interfaceC1967xw) {
            return new Qv(uv, ij, z, interfaceC1967xw);
        }
    }

    Qv(Uv uv, Ij ij, boolean z, InterfaceC1967xw interfaceC1967xw) {
        this(uv, ij, z, interfaceC1967xw, new a());
    }

    private boolean b(Xw xw) {
        if (!xw.c || xw.g == null) {
            return false;
        }
        return this.e || this.b.a(false);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public void a(long j, Activity activity, Uw uw, List<C1628kx> list, Xw xw, C1654lw c1654lw) {
        if (b(xw)) {
            this.a.a(this.d.a(xw.g, list).a(activity, uw, xw.g, c1654lw.a(), j));
            this.c.onResult(this.a.a());
        }
    }

    Qv(Uv uv, Ij ij, boolean z, InterfaceC1967xw interfaceC1967xw, a aVar) {
        this.a = uv;
        this.b = ij;
        this.e = z;
        this.c = interfaceC1967xw;
        this.d = aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public void a(Throwable th, C1812rx c1812rx) {
        this.c.onError("exception: " + th.getMessage());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1761px
    public boolean a(Xw xw) {
        return b(xw) && !xw.g.h;
    }
}
