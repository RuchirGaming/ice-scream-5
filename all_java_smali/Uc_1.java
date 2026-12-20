package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.IMetricaService;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Uc implements C1579jb.a {
    private final La a;
    private final C1579jb b;
    private final Object c;
    private final Gy d;
    private final C1426di e;

    class a extends b {
        private final Qx d;

        a(Uc uc, d dVar) {
            this(dVar, L.d().e());
        }

        @Override // com.yandex.metrica.impl.ob.Uc.e
        boolean a() {
            a(this.b);
            return false;
        }

        void b(d dVar) {
            Uc.this.e.a(dVar);
        }

        a(d dVar, Qx qx) {
            super(dVar);
            this.d = qx;
        }

        void a(d dVar) {
            if (dVar.b().c() != 0) {
                b(dVar);
                return;
            }
            Context contextB = Uc.this.a.b();
            Intent intentB = C1501gd.b(contextB);
            dVar.b().c(C1789ra.a.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.b());
            intentB.putExtras(dVar.b().c(dVar.a().c()));
            try {
                contextB.startService(intentB);
            } catch (Throwable unused) {
                b(dVar);
            }
        }

        @Override // com.yandex.metrica.impl.ob.Uc.e, java.util.concurrent.Callable
        public Void call() {
            if (this.d.a("Metrica")) {
                b(this.b);
                return null;
            }
            Uc.this.b.g();
            return super.call();
        }
    }

    public interface c {
        W a(W w);
    }

    public static class d {
        private W a;
        private Ic b;
        private boolean c = false;
        private c d;
        private HashMap<E.a, Integer> e;

        public d(W w, Ic ic) {
            this.a = w;
            this.b = new Ic(new Ee(ic.a()), new CounterConfiguration(ic.b()));
        }

        public W b() {
            return this.a;
        }

        public HashMap<E.a, Integer> c() {
            return this.e;
        }

        public boolean d() {
            return this.c;
        }

        W e() {
            c cVar = this.d;
            return cVar != null ? cVar.a(this.a) : this.a;
        }

        public String toString() {
            return "ReportToSend{mReport=" + this.a + ", mEnvironment=" + this.b + ", mCrash=" + this.c + ", mAction=" + this.d + ", mTrimmedFields=" + this.e + '}';
        }

        public d a(c cVar) {
            this.d = cVar;
            return this;
        }

        public d a(HashMap<E.a, Integer> map) {
            this.e = map;
            return this;
        }

        public d a(boolean z) {
            this.c = z;
            return this;
        }

        public Ic a() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    abstract class e implements Callable<Void> {
        private e() {
        }

        private void b() {
            synchronized (Uc.this.c) {
                if (!Uc.this.b.e()) {
                    try {
                        Uc.this.c.wait(500L, 0);
                    } catch (InterruptedException unused) {
                        Uc.this.c.notifyAll();
                    }
                }
            }
        }

        abstract void a(IMetricaService iMetricaService) throws RemoteException;

        void a(Throwable th) {
        }

        boolean a() {
            Uc.this.b.b();
            b();
            return true;
        }

        /* synthetic */ e(Uc uc, Sc sc) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Void call() {
            int i = 0;
            do {
                try {
                    IMetricaService iMetricaServiceD = Uc.this.b.d();
                    if (iMetricaServiceD != null) {
                        try {
                            a(iMetricaServiceD);
                            return null;
                        } catch (RemoteException unused) {
                        }
                    }
                    i++;
                    if (!a() || Nb.a()) {
                        break;
                    }
                } catch (Throwable th) {
                    a(th);
                    return null;
                }
            } while (i < 20);
            return null;
        }
    }

    public Uc(La la) {
        this(la, L.d().b().d(), new C1426di(la.b()));
    }

    @Override // com.yandex.metrica.impl.ob.C1579jb.a
    public void a() {
    }

    class b extends e {
        final d b;

        b(d dVar) {
            super(Uc.this, null);
            this.b = dVar;
        }

        @Override // com.yandex.metrica.impl.ob.Uc.e
        void a(IMetricaService iMetricaService) throws RemoteException {
            a(iMetricaService, this.b);
        }

        @Override // com.yandex.metrica.impl.ob.Uc.e
        void a(Throwable th) {
        }

        private void a(IMetricaService iMetricaService, d dVar) throws RemoteException {
            Uc.this.a.a(iMetricaService, dVar.e(), dVar.b);
        }
    }

    public Future<Void> a(d dVar) {
        return this.d.submit(dVar.d() ? new a(this, dVar) : new b(dVar));
    }

    public Future<Void> b(Ee ee) {
        return this.d.submit(new Sc(this, ee));
    }

    public Future<Void> a(Ee ee) {
        return this.d.submit(new Tc(this, ee));
    }

    @Override // com.yandex.metrica.impl.ob.C1579jb.a
    public void b() {
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    public Uc(La la, Gy gy, C1426di c1426di) {
        this.c = new Object();
        this.a = la;
        this.d = gy;
        this.e = c1426di;
        C1579jb c1579jbA = la.a();
        this.b = c1579jbA;
        c1579jbA.a(this);
    }
}
