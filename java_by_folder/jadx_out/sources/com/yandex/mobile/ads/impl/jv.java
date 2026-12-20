package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jv {
    private final jt a;
    private final jo b;
    private ju c;

    jv(Context context, String str) {
        this.a = new jt(context, str);
        this.b = new jo(context);
    }

    final ju a() {
        ju juVar = this.c;
        return juVar != null ? juVar : c();
    }

    final void b() {
        this.c = c();
        this.c = c();
    }

    private ju c() {
        jq jqVarA = this.a.a();
        if (jqVarA != null) {
            boolean zA = this.b.a();
            boolean zB = this.b.b();
            if (zA || zB) {
                return jqVarA.a();
            }
        }
        return null;
    }
}
