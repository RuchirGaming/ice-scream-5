package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1888uv extends Ru implements B {
    private final TelephonyManager a;
    private PhoneStateListener b;
    private boolean c;
    private C1411cu d;
    private _m e;
    private final B.a<Jv> f;
    private final B.a<Collection<Vu>> g;
    private final Gy h;
    private final Context i;
    private final C1546hv j;
    private final Gv k;
    private final C2018zv l;
    private final Tu m;
    private final C1881uo n;
    private C1726oo o;
    private Uu p;
    private final InterfaceC1752po q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.uv$a */
    class a extends PhoneStateListener {
        private a() {
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            C1888uv.this.c(signalStrength);
        }

        /* synthetic */ a(C1888uv c1888uv, RunnableC1785qv runnableC1785qv) {
            this();
        }
    }

    protected C1888uv(Context context, Gy gy) {
        this(context, new C1881uo(), gy);
    }

    private List<CellInfo> k() {
        return (List) C1818sd.a(new C1862tv(this), this.a, "getting all cell info", "telephony manager");
    }

    private synchronized boolean l() {
        return this.d != null;
    }

    private synchronized Collection<Vu> m() {
        Collection<Vu> collectionH;
        if (this.g.c() || this.g.b()) {
            collectionH = h();
            this.g.a(collectionH);
        } else {
            collectionH = this.g.a();
        }
        return collectionH;
    }

    synchronized boolean d() {
        _m _mVar;
        _mVar = this.e;
        return _mVar != null && _mVar.l;
    }

    synchronized boolean e() {
        return l() && this.d.q.y;
    }

    synchronized boolean f() {
        return l() && this.d.q.x;
    }

    public Context g() {
        return this.i;
    }

    List<Vu> h() {
        ArrayList arrayList = new ArrayList();
        if (C1818sd.a(17) && this.q.a(this.i) && c()) {
            List<CellInfo> listK = k();
            if (!C1818sd.b(listK)) {
                for (int i = 0; i < listK.size(); i++) {
                    arrayList.add(a(listK.get(i)));
                }
            }
        }
        if (arrayList.size() >= 1) {
            return Collections.unmodifiableList(arrayList);
        }
        Vu vuB = j().b();
        return vuB == null ? Collections.emptyList() : Collections.unmodifiableList(Collections.singletonList(vuB));
    }

    public TelephonyManager i() {
        return this.a;
    }

    synchronized Jv j() {
        Jv jv;
        Vu vuB;
        if (this.f.c() || this.f.b()) {
            jv = new Jv(this.j, this.k, this.l, this.m);
            Vu vuB2 = jv.b();
            if (vuB2 != null && vuB2.p() == null && !this.f.c() && (vuB = this.f.a().b()) != null) {
                jv.b().a(vuB.p());
            }
            this.f.a(jv);
        } else {
            jv = this.f.a();
        }
        return jv;
    }

    protected C1888uv(Context context, C1881uo c1881uo, Gy gy) {
        this(context, c1881uo, new C1726oo(c1881uo.a()), gy, new Uu(), new C1661mc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c(SignalStrength signalStrength) {
        Vu vuB;
        if (!this.f.c() && !this.f.b() && (vuB = this.f.a().b()) != null) {
            vuB.a(Integer.valueOf(a(signalStrength)));
        }
    }

    @Override // com.yandex.metrica.impl.ob.Av
    public synchronized void b() {
        this.h.execute(new RunnableC1836sv(this));
    }

    static int b(SignalStrength signalStrength) {
        int gsmSignalStrength = signalStrength.getGsmSignalStrength();
        if (99 == gsmSignalStrength) {
            return -1;
        }
        return (gsmSignalStrength * 2) - 113;
    }

    protected C1888uv(Context context, C1881uo c1881uo, C1726oo c1726oo, Gy gy, Uu uu, C1661mc c1661mc) {
        TelephonyManager telephonyManager;
        this.c = false;
        this.f = new B.a<>(B.a.a.b);
        this.g = new B.a<>(B.a.a.b);
        this.i = context;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable unused) {
            telephonyManager = null;
        }
        this.a = telephonyManager;
        this.q = a(c1726oo, c1661mc);
        this.h = gy;
        gy.execute(new RunnableC1785qv(this));
        this.j = new C1546hv(this, c1726oo);
        this.k = new Gv(this, c1726oo);
        this.l = new C2018zv(this, c1726oo);
        this.m = new Tu(this);
        this.n = c1881uo;
        this.o = c1726oo;
        this.p = uu;
    }

    synchronized boolean c() {
        _m _mVar;
        _mVar = this.e;
        return _mVar != null && _mVar.k;
    }

    @Override // com.yandex.metrica.impl.ob.Av
    public synchronized void a() {
        this.h.execute(new RunnableC1810rv(this));
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public synchronized void a(Kv kv) {
        if (kv != null) {
            kv.a(j());
        }
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public synchronized void a(Wu wu) {
        if (wu != null) {
            wu.a(m());
        }
    }

    private Vu a(CellInfo cellInfo) {
        return this.p.a(cellInfo);
    }

    static int a(SignalStrength signalStrength) {
        if (signalStrength.isGsm()) {
            return b(signalStrength);
        }
        int cdmaDbm = signalStrength.getCdmaDbm();
        int evdoDbm = signalStrength.getEvdoDbm();
        if (-120 == evdoDbm) {
            return cdmaDbm;
        }
        return -120 == cdmaDbm ? evdoDbm : Math.min(cdmaDbm, evdoDbm);
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public void a(C1411cu c1411cu) {
        this.d = c1411cu;
        this.n.a(c1411cu);
        this.o.a(this.n.a());
        this.p.a(c1411cu.q);
        Bt bt = c1411cu.Q;
        if (bt != null) {
            this.f.a(bt.a);
            this.g.a(c1411cu.Q.a);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1404cn
    public synchronized void a(_m _mVar) {
        this.e = _mVar;
    }

    @Override // com.yandex.metrica.impl.ob.Ru
    public void a(boolean z) {
        this.n.a(z);
        this.o.a(this.n.a());
    }

    private static InterfaceC1752po a(C1726oo c1726oo, C1661mc c1661mc) {
        if (C1818sd.a(29)) {
            return c1661mc.c(c1726oo);
        }
        return c1661mc.b(c1726oo);
    }
}
