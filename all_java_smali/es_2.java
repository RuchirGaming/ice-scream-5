package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class es {
    private final Context a;
    private final hg b;
    private er c;

    public es(Context context, hg hgVar) {
        this.a = context.getApplicationContext();
        this.b = hgVar;
    }

    public final void a(ev evVar) {
        this.c = new er(this.a, this.b, evVar);
    }

    public final void a() {
        er erVar = this.c;
        if (erVar != null) {
            erVar.a();
        }
    }

    public final void b() {
        er erVar = this.c;
        if (erVar != null) {
            erVar.b();
        }
    }

    public final void c() {
        er erVar = this.c;
        if (erVar != null) {
            erVar.c();
        }
    }

    public final void d() {
        er erVar = this.c;
        if (erVar != null) {
            erVar.e();
        }
    }

    public final void e() {
        er erVar = this.c;
        if (erVar != null) {
            erVar.f();
        }
    }

    public final void a(kc.a aVar) {
        er erVar = this.c;
        if (erVar != null) {
            erVar.a(aVar);
        }
    }
}
