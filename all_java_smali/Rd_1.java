package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rd {
    private final Context a;
    private final C1881uo b;
    private final C1726oo c;
    private final Mj d;
    private final C1893va.b e;

    public Rd(Context context) {
        this(context, new C1881uo());
    }

    public boolean a(C1411cu c1411cu, At at) {
        if (!this.e.a(c1411cu.J, c1411cu.I, at.d)) {
            return false;
        }
        a(c1411cu);
        return this.c.b(this.a) && this.c.a(this.a);
    }

    public boolean b(C1411cu c1411cu, At at) {
        a(c1411cu);
        return c1411cu.q.g && !C1818sd.b(at.b);
    }

    private Rd(Context context, C1881uo c1881uo) {
        this(context, c1881uo, new C1726oo(c1881uo.a()), Ba.g().r(), new C1893va.b());
    }

    private void a(C1411cu c1411cu) {
        this.b.a(this.d.g());
        this.b.a(c1411cu);
        this.c.a(this.b.a());
    }

    public Rd(Context context, C1881uo c1881uo, C1726oo c1726oo, Mj mj, C1893va.b bVar) {
        this.a = context;
        this.b = c1881uo;
        this.c = c1726oo;
        this.d = mj;
        this.e = bVar;
    }
}
