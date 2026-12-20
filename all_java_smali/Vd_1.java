package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vd {
    private final Ht a;
    private final InterfaceC1368be b;
    private final Rd c;
    private Boolean d;

    public Vd(Context context, InterfaceC1368be interfaceC1368be) {
        this(interfaceC1368be, new Rd(context), new Ht());
    }

    public void a(Context context) {
        C1411cu c1411cuA = this.a.a(context);
        At at = c1411cuA.L;
        if (at == null || !this.c.a(c1411cuA, at)) {
            return;
        }
        if (!this.c.b(c1411cuA, at)) {
            this.b.stop();
            this.d = false;
        } else if (Cx.b(this.d)) {
            this.b.a(c1411cuA.L);
            this.d = true;
        }
    }

    public Vd(InterfaceC1368be interfaceC1368be, Rd rd, Ht ht) {
        this.b = interfaceC1368be;
        this.c = rd;
        this.a = ht;
    }
}
