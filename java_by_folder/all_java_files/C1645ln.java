package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1645ln {
    private final Hy a = Ba.g().p().c();
    private final Pi b;
    private final Oi c;
    private final C1881uo d;
    private final C1726oo e;

    public C1645ln(Context context) {
        this.b = C1616kl.a(context).d();
        this.c = C1616kl.a(context).c();
        C1881uo c1881uo = new C1881uo();
        this.d = c1881uo;
        this.e = new C1726oo(c1881uo.a());
    }

    public Hy a() {
        return this.a;
    }

    public Oi b() {
        return this.c;
    }

    public Pi c() {
        return this.b;
    }

    public C1726oo d() {
        return this.e;
    }

    public C1881uo e() {
        return this.d;
    }
}
