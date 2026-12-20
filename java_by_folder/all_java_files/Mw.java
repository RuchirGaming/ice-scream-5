package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Mw {
    private final InterfaceC1967xw a;
    private final Uv b;
    private final Ij c;
    private volatile Xw d;
    private final C1968xx e;
    private final Qv.b f;
    private final Rv g;

    Mw(Xw xw, Uv uv, Ij ij, C1968xx c1968xx, Rv rv) {
        this(xw, uv, ij, c1968xx, rv, new Qv.b());
    }

    void a(Xw xw) {
        this.d = xw;
    }

    void b(Activity activity) {
        Xw xw = this.d;
        if (this.g.a(activity, xw) == Kw.OK) {
            a(activity, 0L, xw, xw.e);
        }
    }

    Mw(Xw xw, Uv uv, Ij ij, C1968xx c1968xx, Rv rv, Qv.b bVar) {
        this.a = new Lw(this);
        this.d = xw;
        this.b = uv;
        this.c = ij;
        this.e = c1968xx;
        this.f = bVar;
        this.g = rv;
    }

    void a(Activity activity) {
        Xw xw = this.d;
        if (this.g.a(activity, xw) == Kw.OK) {
            C1812rx c1812rx = xw.e;
            a(activity, c1812rx.d, xw, c1812rx);
        }
    }

    private void a(Activity activity, long j, Xw xw, C1812rx c1812rx) {
        this.e.a(activity, j, xw, c1812rx, Collections.singletonList(this.f.a(this.b, this.c, false, this.a)));
    }
}
