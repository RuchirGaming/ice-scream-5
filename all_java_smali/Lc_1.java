package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Qe;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Lc<C extends Qe> extends C1715od<C> {
    private Runnable e;
    private final Gy f;

    public Lc(C c, InterfaceC1598ju interfaceC1598ju, Gy gy) {
        super(c, interfaceC1598ju);
        this.e = new Kc(this);
        this.f = gy;
    }

    @Override // com.yandex.metrica.impl.ob.C1715od
    void a() {
        this.f.a(this.e);
    }

    @Override // com.yandex.metrica.impl.ob.C1715od
    void e() {
        super.e();
        C1650ls c1650lsP = c().p();
        if (c1650lsP.L() && C1818sd.b(c1650lsP.F())) {
            try {
                a(Hc.I().a(c()));
            } catch (Throwable unused) {
            }
        }
    }

    public void f() {
        synchronized (this.b) {
            if (!this.c) {
                a();
                g();
            }
        }
    }

    void g() {
        if (c().p().M() > 0) {
            this.f.a(this.e, TimeUnit.SECONDS.toMillis(c().p().M()));
        }
    }
}
