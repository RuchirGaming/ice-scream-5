package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.impl.ac.NativeCrashesHelper;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Rc implements La {
    private final Context a;
    private C1579jb b;
    private final NativeCrashesHelper c;
    private C1419db d;
    private final O e;
    private Yt f;
    private final C1953xi g;
    private final C1901vi h;
    private final C1823si i;
    private final C1797ri j;
    private final C1533hi k;
    private final Uc l;

    Rc(Ee ee, Context context, Gy gy) {
        this(ee, context, new NativeCrashesHelper(context), new C1579jb(context, gy), new C1953xi(), new C1901vi(), new C1823si(), new C1797ri(), new C1533hi());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public W b(W w, Ic ic) {
        if (C1789ra.f(w.l())) {
            w.b(ic.d());
        }
        return w;
    }

    private void e() {
        C1419db c1419db = this.d;
        if (c1419db == null || c1419db.d()) {
            this.b.g();
        }
    }

    public void c() {
        this.b.a();
    }

    public void d() {
        this.b.c();
    }

    Rc(Ee ee, Context context, NativeCrashesHelper nativeCrashesHelper, C1579jb c1579jb, C1953xi c1953xi, C1901vi c1901vi, C1823si c1823si, C1797ri c1797ri, C1533hi c1533hi) {
        this.b = c1579jb;
        this.a = context;
        this.c = nativeCrashesHelper;
        this.e = new O(ee);
        this.g = c1953xi;
        this.h = c1901vi;
        this.i = c1823si;
        this.j = c1797ri;
        this.k = c1533hi;
        this.l = new Uc(this);
    }

    void a(C1419db c1419db) {
        this.d = c1419db;
    }

    public void c(String str) {
        this.e.a().b(str);
    }

    private Bundle c(Ee ee) {
        Bundle bundle = new Bundle();
        ee.b(bundle);
        return bundle;
    }

    void a(Yt yt) {
        this.f = yt;
        this.e.a(yt);
    }

    public Future<Void> b(Ee ee) {
        return this.l.b(ee);
    }

    public void b(String str) {
        this.e.a().a(str);
    }

    private Wx c(Ic ic) {
        return Mx.b(ic.b().a());
    }

    void a(boolean z, Ic ic) {
        this.c.a(z);
    }

    void b(AbstractC1918w abstractC1918w) {
        this.b.f();
    }

    void a(Boolean bool, Boolean bool2, Boolean bool3) {
        if (C1818sd.a(bool)) {
            this.e.b().d(bool.booleanValue());
        }
        if (C1818sd.a(bool2)) {
            this.e.b().g(bool2.booleanValue());
        }
        if (C1818sd.a(bool3)) {
            this.e.b().c(bool3.booleanValue());
        }
        a(W.a(), this.e);
    }

    @Override // com.yandex.metrica.impl.ob.La
    public void b(IMetricaService iMetricaService, Ee ee) throws RemoteException {
        iMetricaService.c(c(ee));
    }

    public void b(Ic ic) {
        a(new Uc.d(E.r(), ic));
    }

    void b(String str, Ic ic) {
        a(new Uc.d(E.a(str, c(ic)), ic).a(new Oc(this, str)));
    }

    void a(String str, Ic ic) {
        try {
            a(C1789ra.j(Ia.a(AbstractC1443e.a(this.h.a(str == null ? new byte[0] : str.getBytes(com.google.android.exoplayer2.C.UTF8_NAME)))), c(ic)), ic);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    private static void b(IMetricaService iMetricaService, W w, Ic ic) throws RemoteException {
        iMetricaService.d(w.c(ic.c()));
    }

    @Override // com.yandex.metrica.impl.ob.La
    public Context b() {
        return this.a;
    }

    void a(W w, Ic ic) {
        a(b(w, ic), ic, (Map<String, Object>) null);
    }

    public Future<Void> a(W w, Ic ic, Map<String, Object> map) {
        this.b.f();
        Uc.d dVar = new Uc.d(w, ic);
        if (!C1818sd.c(map)) {
            dVar.a(new Mc(this, map, ic));
        }
        return a(dVar);
    }

    public Future<Void> a(Ee ee) {
        return this.l.a(ee);
    }

    public void a(List<String> list, ResultReceiver resultReceiver, Map<String, String> map) {
        a(C1789ra.a(C1789ra.a.EVENT_TYPE_STARTUP, Mx.b()).a(new Pa(list, map, resultReceiver)), this.e);
    }

    @Deprecated
    public void a(String str) {
        a(C1789ra.h(str, Mx.b()), this.e);
    }

    public void a(Xr xr) {
        a(C1789ra.a(xr, Mx.b()), this.e);
    }

    public void a(Ic ic) {
        a(C1789ra.a(ic.e(), c(ic)), ic);
    }

    public void a(List<String> list) {
        this.e.a().a(list);
    }

    public void a(Map<String, String> map) {
        this.e.a().a(map);
    }

    void a(C1586ji c1586ji, Ic ic) {
        a(C1789ra.a(AbstractC1443e.a(this.j.a(c1586ji)), c(ic)), ic);
    }

    void a(String str, C1746pi c1746pi, Ic ic) {
        a(C1789ra.b(str, AbstractC1443e.a(this.g.a(new C1667mi(str, c1746pi))), c(ic)), ic);
    }

    void a(String str, C1640li c1640li, Ic ic) {
        a(C1789ra.a(str, AbstractC1443e.a(this.i.a(c1640li)), c(ic)), ic);
    }

    void a(C1746pi c1746pi, Ic ic) {
        this.b.f();
        try {
            a(this.k.a(c1746pi, ic)).get();
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    void a(AbstractC1918w abstractC1918w) {
        this.b.g();
    }

    @Override // com.yandex.metrica.impl.ob.La
    public void a(IMetricaService iMetricaService, W w, Ic ic) throws RemoteException {
        b(iMetricaService, w, ic);
        e();
    }

    @Override // com.yandex.metrica.impl.ob.La
    public void a(IMetricaService iMetricaService, Ee ee) throws RemoteException {
        iMetricaService.b(c(ee));
    }

    public void a(String str, String str2, Ic ic) {
        a(new Uc.d(E.b(str, str2), ic));
    }

    void a(C1487fq c1487fq, Ic ic) {
        a(new Uc.d(E.s(), ic).a(new Nc(this, c1487fq)));
    }

    void a(Wc wc, Ic ic) {
        a(new Uc.d(E.b(c(ic)), ic).a(new Pc(this, wc)));
    }

    void a(Sl sl, Ic ic) {
        Iterator<Gl<Xp, Sy>> it = sl.a().iterator();
        while (it.hasNext()) {
            a(new Uc.d(E.a(c(ic)), ic).a(new Qc(this, it.next())));
        }
    }

    private Future<Void> a(Uc.d dVar) {
        dVar.a().b(this.f);
        return this.l.a(dVar);
    }

    @Override // com.yandex.metrica.impl.ob.La
    public C1579jb a() {
        return this.b;
    }
}
