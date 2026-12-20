package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wo {
    private volatile Mo a;
    private final Tj<Mo> b;
    private final Mj c;
    private final Po d;
    private final Sx<Qo, Integer> e;

    public Wo(Context context, Mj mj) {
        this(InterfaceC1509gl.a.a(Mo.class).a(context), mj, new Po(context));
    }

    private void b() {
        if (this.c.i()) {
            return;
        }
        To toA = this.d.a();
        if (toA != null) {
            a(toA);
        }
        this.c.h();
    }

    public boolean a(To to) {
        Mo mo = this.a;
        if (to.e == Qo.UNDEFINED) {
            return false;
        }
        To to2 = mo.a;
        boolean zA = a(to, to2);
        if (zA) {
            to2 = to;
        }
        Mo mo2 = new Mo(to2, C1818sd.a((List) mo.b, (Object[]) new Mo.a[]{new Mo.a(to.a, to.b, to.e)}));
        this.a = mo2;
        this.b.a(mo2);
        return zA;
    }

    Wo(Tj<Mo> tj, Mj mj, Po po) {
        Sx<Qo, Integer> sx = new Sx<>(0);
        this.e = sx;
        sx.a(Qo.UNDEFINED, 0);
        this.e.a(Qo.APP, 1);
        this.e.a(Qo.SATELLITE, 2);
        this.e.a(Qo.RETAIL, 3);
        this.b = tj;
        this.c = mj;
        this.d = po;
        this.a = tj.read();
    }

    public synchronized To a() {
        b();
        return this.a.a;
    }

    private boolean a(To to, To to2) {
        if (to.c) {
            return !to2.c || this.e.a(to.e).intValue() > this.e.a(to2.e).intValue();
        }
        return false;
    }
}
