package com.yandex.metrica.impl.ob;

import android.content.Context;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class X extends AbstractC1918w {
    private final C1426di l;
    private final C1533hi m;

    X(Context context, Ee ee, com.yandex.metrica.u uVar, Rc rc) {
        this(context, rc, new Ic(ee, new CounterConfiguration(uVar, CounterConfiguration.a.CRASH)), new C1815sa(context), new C1426di(context), new C1533hi(), L.d().f());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1918w, com.yandex.metrica.impl.ob.Ma
    public void a(C1746pi c1746pi) {
        this.l.a(this.m.a(c1746pi, this.e));
        b(c1746pi);
    }

    public void a(com.yandex.metrica.u uVar) {
        b(uVar.errorEnvironment);
    }

    X(Context context, Rc rc, Ic ic, C1815sa c1815sa, C1426di c1426di, C1533hi c1533hi, Vx vx) {
        super(context, rc, ic, c1815sa, vx);
        this.l = c1426di;
        this.m = c1533hi;
    }
}
