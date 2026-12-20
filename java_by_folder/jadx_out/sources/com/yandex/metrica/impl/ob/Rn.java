package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rn implements Ga {
    private final Mj a;
    private final C1741pd b;
    private Em c;
    private final Cd d;
    private final InterfaceC1468ey e;
    private final a f;
    private final Qn g;

    static class a {
        a() {
        }

        CountDownLatch a() {
            return new CountDownLatch(1);
        }
    }

    public Rn(Context context, Em em) {
        this(em, Cd.a(context));
    }

    public void a(Em em) {
        if (C1818sd.a(this.c, em)) {
            return;
        }
        this.c = em;
        a();
    }

    public void b() {
        Em em = this.c;
        if (em == null || em.b == null || !this.b.b(this.a.g(0L), this.c.b.b, "last wifi scan attempt time")) {
            return;
        }
        CountDownLatch countDownLatchA = this.f.a();
        if (this.d.a(countDownLatchA, this.g)) {
            this.a.o(this.e.b());
            try {
                countDownLatchA.await(5L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
    }

    private Rn(Em em, Cd cd) {
        this(cd, Ba.g().r(), new C1741pd(), new C1441dy(), new a(), em, new Qn(null, cd.c()));
    }

    @Override // com.yandex.metrica.impl.ob.Ga
    public void a() {
        Em em = this.c;
        if (em == null || !em.a.a) {
            return;
        }
        this.g.a(this.d.e());
    }

    Rn(Cd cd, Mj mj, C1741pd c1741pd, InterfaceC1468ey interfaceC1468ey, a aVar, Em em, Qn qn) {
        this.d = cd;
        this.a = mj;
        this.b = c1741pd;
        this.f = aVar;
        this.c = em;
        this.e = interfaceC1468ey;
        this.g = qn;
    }
}
