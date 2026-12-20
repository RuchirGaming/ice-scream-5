package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class je {
    private final hr a = new hr();
    private ig b;
    private jb c;
    private String d;
    private String e;
    private String f;

    public je(Context context) {
        this.c = ja.a(context);
        this.b = Cif.a(context);
    }

    final void a(com.yandex.mobile.ads.d dVar) {
        this.a.e(dVar.d());
        String strA = dVar.a();
        this.a.a((TextUtils.isEmpty(strA) || !"https://adlib-mock.yandex.net".equals(strA)) ? 1 : 0);
        String strB = dVar.b();
        String strC = dVar.c();
        String strA2 = dVar.a();
        if ((kl.a(this.d, dVar.b()) && kl.a(this.e, dVar.c()) && kl.a(this.f, dVar.a())) ? false : true) {
            this.b = new il(strB, strA2, this.b);
            this.e = strC;
            this.d = strB;
            this.f = strA2;
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            this.c = new jd(strC);
        }
    }

    public final hr a() {
        return this.a;
    }

    public final jb b() {
        return this.c;
    }

    public final ig c() {
        return this.b;
    }
}
