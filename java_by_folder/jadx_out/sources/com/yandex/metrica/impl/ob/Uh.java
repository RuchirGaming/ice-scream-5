package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uh {
    private final Context a;
    private final Qh b;
    private final Sh c;
    private final a d;
    private final Mh e;

    public static class a {
        public C1411cu a(Context context) {
            return (C1411cu) InterfaceC1509gl.a.a(C1411cu.class).a(context).read();
        }
    }

    public Uh(Context context, Gy gy, Lh lh) {
        this(context, gy, lh, new Sh(context));
    }

    private void b() {
        this.b.a();
    }

    private Uh(Context context, Gy gy, Lh lh, Sh sh) {
        this(context, new Qh(gy, lh), sh, new a(), new Mh(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Vh vh) {
        if (vh != null) {
            vh.a();
        }
    }

    Uh(Context context, Qh qh, Sh sh, a aVar, Mh mh) {
        this.a = context;
        this.b = qh;
        this.c = sh;
        this.d = aVar;
        this.e = mh;
    }

    public void a() {
        a(this.d.a(this.a));
    }

    private void a(C1411cu c1411cu) {
        Pn pn = c1411cu.s;
        if (pn != null) {
            boolean z = pn.b;
            Long lA = this.e.a(pn.c);
            if (c1411cu.q.j && lA != null && lA.longValue() > 0) {
                this.b.a(lA.longValue(), z);
            } else {
                b();
            }
        }
    }

    public void a(Vh vh) {
        C1411cu c1411cuA = this.d.a(this.a);
        Pn pn = c1411cuA.s;
        if (pn != null) {
            long j = pn.a;
            if (j > 0) {
                this.c.a(this.a.getPackageName());
                this.b.a(j, new Th(this, vh));
            } else {
                b(vh);
            }
        } else {
            b(vh);
        }
        a(c1411cuA);
    }
}
