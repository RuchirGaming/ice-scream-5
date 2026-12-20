package com.yandex.metrica.impl.ob;

import android.app.Activity;
import java.util.Collections;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Gw {
    private final C1601jx.a a;
    private final Uv b;
    private final Ij c;
    private volatile Xw d;
    private final C1968xx e;
    private final Qv.b f;
    private final Rv g;

    Gw(Xw xw, Uv uv, Ij ij, C1968xx c1968xx, Rv rv) {
        this(xw, uv, ij, new C1601jx.a(), c1968xx, rv, new Qv.b());
    }

    void a(Xw xw) {
        this.d = xw;
    }

    Gw(Xw xw, Uv uv, Ij ij, C1601jx.a aVar, C1968xx c1968xx, Rv rv, Qv.b bVar) {
        this.d = xw;
        this.b = uv;
        this.c = ij;
        this.a = aVar;
        this.e = c1968xx;
        this.g = rv;
        this.f = bVar;
    }

    void a(Activity activity, InterfaceC1414cx interfaceC1414cx, boolean z) {
        C1601jx c1601jxA = this.a.a(interfaceC1414cx, z);
        Xw xw = this.d;
        if ((!z && !this.b.b().isEmpty()) || activity == null) {
            c1601jxA.onResult(this.b.a());
            return;
        }
        c1601jxA.a(true);
        Kw kwA = this.g.a(activity, xw);
        if (kwA != Kw.OK) {
            interfaceC1414cx.onError(a(kwA));
            return;
        }
        if (!xw.c) {
            interfaceC1414cx.onError(String.format("feature %s disabled", "ui_collecting_for_bridge"));
        } else if (xw.g == null) {
            interfaceC1414cx.onError(String.format("no %s_config", "ui_collecting_for_bridge"));
        } else {
            this.e.a(activity, 0L, xw, xw.e, Collections.singletonList(this.f.a(this.b, this.c, z, c1601jxA)));
        }
    }

    private String a(Kw kw) {
        int i = Fw.a[kw.ordinal()];
        if (i == 1) {
            return String.format("no %s_config", "ui_access");
        }
        if (i == 2) {
            return String.format("feature %s disabled", "ui_parsing");
        }
        if (i == 3) {
            return String.format("no %s_config", "ui_parsing");
        }
        if (i != 4) {
            return i != 5 ? "parsing ui context is forbidden for some reason" : "parsing ui context is forbidden by app for activity";
        }
        return "parsing ui context is forbidden by app for application";
    }
}
