package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ah {
    private Context a;
    private C2004zh b;
    private Kh c;

    public Ah(Context context) {
        this(context, new C2004zh(context), new Kh(context));
    }

    public void a() {
        this.a.getPackageName();
        this.c.a().a(this.b.a());
    }

    Ah(Context context, C2004zh c2004zh, Kh kh) {
        this.a = context;
        this.b = c2004zh;
        this.c = kh;
    }
}
