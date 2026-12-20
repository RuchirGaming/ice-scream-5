package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d extends aav {
    final int a;
    int b;
    private final ar g;
    private ar h;
    private boolean i;

    d(Context context, aa aaVar, ar arVar) {
        super(context, aaVar);
        this.i = true;
        this.g = arVar;
        if (k()) {
            this.a = arVar.b(context);
            this.b = arVar.a(context);
        } else {
            this.a = aaVar.t() == 0 ? arVar.b(context) : aaVar.t();
            this.b = aaVar.u();
        }
        a(this.a, this.b);
    }

    @Override // com.yandex.mobile.ads.impl.gn
    protected final void a() {
        if (this.i) {
            a(this.a, this.b);
            boolean zA = abx.a(getContext(), this.h, this.g);
            if (this.e != null && zA) {
                this.e.a(this, j());
            }
            if (this.e != null) {
                if (zA) {
                    this.e.f();
                } else {
                    this.e.a(y.c);
                }
            }
            this.i = false;
        }
    }

    private void a(int i, int i2) {
        this.h = new ar(i, i2, this.g.c());
    }

    @Override // com.yandex.mobile.ads.impl.aav, com.yandex.mobile.ads.impl.gn, com.yandex.mobile.ads.impl.af
    protected final String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f.z() ? go.a(this.a) : "");
        Context context = getContext();
        sb.append(k() ? go.a(this.g.b(context), this.g.a(context)) : "");
        sb.append(super.b());
        return sb.toString();
    }

    public final ar c() {
        return this.h;
    }

    @Override // com.yandex.mobile.ads.impl.aav
    protected final void a(Context context) {
        addJavascriptInterface(new aav.a(context), "AdPerformActionsJSI");
    }

    private boolean k() {
        Context context = getContext();
        return i() && this.f.t() == 0 && this.f.u() == 0 && this.g.b(context) > 0 && this.g.a(context) > 0;
    }

    @Override // com.yandex.mobile.ads.impl.aav
    protected final void a(int i, String str) {
        if (this.f.u() != 0) {
            i = this.f.u();
        }
        this.b = i;
        super.a(i, str);
    }
}
