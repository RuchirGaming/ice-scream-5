package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ox, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1735ox implements InterfaceC1767qd {
    private final Mw a;
    private final Gw b;
    private final Ij c;
    private final C1600jw d;
    private final C1993yw e;
    private Activity f;
    private Xw g;

    public C1735ox(Context context, Ij ij, InterfaceC1844td interfaceC1844td, Gy gy, Xw xw) {
        this(context, ij, interfaceC1844td, gy, xw, new C1600jw(xw));
    }

    public synchronized void b(Activity activity) {
        this.f = activity;
        this.a.a(activity);
    }

    private C1735ox(Context context, Ij ij, InterfaceC1844td interfaceC1844td, Gy gy, Xw xw, C1600jw c1600jw) {
        this(ij, interfaceC1844td, xw, c1600jw, new Uv(1, ij), new C1968xx(gy, new Vv(ij), c1600jw), new Rv(context));
    }

    public synchronized void a(Activity activity) {
        this.e.a(activity);
        this.f = null;
    }

    private C1735ox(Ij ij, InterfaceC1844td interfaceC1844td, Xw xw, C1600jw c1600jw, Uv uv, C1968xx c1968xx, Rv rv) {
        this(ij, xw, interfaceC1844td, c1968xx, c1600jw, new Mw(xw, uv, ij, c1968xx, rv), new Gw(xw, uv, ij, c1968xx, rv), new Wv());
    }

    C1735ox(Ij ij, Xw xw, InterfaceC1844td interfaceC1844td, C1968xx c1968xx, C1600jw c1600jw, Mw mw, Gw gw, Wv wv) {
        this.c = ij;
        this.g = xw;
        this.d = c1600jw;
        this.a = mw;
        this.b = gw;
        C1993yw c1993yw = new C1993yw(new C1709nx(this), interfaceC1844td);
        this.e = c1993yw;
        c1968xx.a(wv, c1993yw);
    }

    public synchronized void a(InterfaceC1414cx interfaceC1414cx, boolean z) {
        this.b.a(this.f, interfaceC1414cx, z);
        this.c.c(true);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1767qd
    public synchronized void a(Xw xw) {
        if (!xw.equals(this.g)) {
            this.d.a(xw);
            this.b.a(xw);
            this.a.a(xw);
            this.g = xw;
            Activity activity = this.f;
            if (activity != null) {
                this.a.b(activity);
            }
        }
    }
}
