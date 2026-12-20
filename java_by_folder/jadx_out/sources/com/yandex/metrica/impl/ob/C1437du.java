package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.yandex.metrica.IParamsCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.du, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1437du implements We, Jt {
    private final Context a;
    private final Le b;
    private final InterfaceC1357au c;
    private volatile Tj<C1411cu> d;
    private volatile C1581jd e;
    private St f;
    private final InterfaceC1468ey g;
    private final D h;
    private final Ft i;

    public C1437du(Context context, String str, C1704ns.a aVar, InterfaceC1357au interfaceC1357au) {
        this(context, new He(str), aVar, interfaceC1357au, InterfaceC1509gl.a.a(C1411cu.class).a(context), new Ix(), new C1441dy(), Ba.g().d(), new Ft());
    }

    private void a(Ix ix, Lu lu, C1411cu c1411cu) {
        String strA;
        C1411cu.a aVarA = c1411cu.a();
        C1563im c1563imA = a(this.f.a().a());
        if (c1563imA != null) {
            strA = ix.a(c1563imA.b);
            if (!TextUtils.equals(c1411cu.c, strA)) {
                aVarA = aVarA.c(strA);
            }
        } else {
            aVarA = aVarA.c("");
            strA = "";
        }
        if (!e(c1411cu.a)) {
            aVarA = aVarA.m(lu.a().a);
        }
        if (!b(c1411cu.b)) {
            aVarA = aVarA.b(strA).d("");
        }
        f(aVarA.a());
    }

    @Deprecated
    private void d(C1411cu c1411cu) {
        if (TextUtils.isEmpty(c1411cu.b)) {
            return;
        }
        try {
            Intent intent = new Intent("com.yandex.metrica.intent.action.SYNC");
            intent.putExtra("CAUSE", "CAUSE_DEVICE_ID");
            intent.putExtra("SYNC_TO_PKG", this.b.b());
            intent.putExtra("SYNC_DATA", c1411cu.b);
            intent.putExtra("SYNC_DATA_2", c1411cu.a);
            this.a.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    private synchronized void f() {
        this.e = null;
    }

    public synchronized C1581jd b() {
        if (!e()) {
            return null;
        }
        if (this.e == null) {
            this.e = new C1581jd(this, c());
        }
        return this.e;
    }

    public C1704ns c() {
        return this.f.a();
    }

    public synchronized boolean e() {
        boolean z;
        z = d().K;
        if (!z && !((z = !a(((Long) C1549hy.a((long) Long.valueOf(d().w), 0L)).longValue()))) && !this.i.a(this.f.a().G(), d(), this.h)) {
            z = true;
        }
        return z;
    }

    private void c(C1411cu c1411cu) {
        this.c.a(this.b.b(), c1411cu);
    }

    private void f(C1411cu c1411cu) {
        e(c1411cu);
        c(c1411cu);
    }

    private boolean c(String str) {
        return !TextUtils.isEmpty(str);
    }

    private C1437du(Context context, Le le, C1704ns.a aVar, InterfaceC1357au interfaceC1357au, Tj<C1411cu> tj, Ix ix, InterfaceC1468ey interfaceC1468ey, D d, Ft ft) {
        this(context, le, aVar, interfaceC1357au, tj, tj.read(), ix, interfaceC1468ey, d, ft);
    }

    void b(C1411cu c1411cu) {
        this.d.a(c1411cu);
    }

    private boolean b(String str) {
        return !TextUtils.isEmpty(str);
    }

    private C1437du(Context context, Le le, C1704ns.a aVar, InterfaceC1357au interfaceC1357au, Tj<C1411cu> tj, C1411cu c1411cu, Ix ix, InterfaceC1468ey interfaceC1468ey, D d, Ft ft) {
        this(context, le, interfaceC1357au, tj, c1411cu, ix, new St(new C1704ns.b(context, le.b()), c1411cu, aVar), interfaceC1468ey, d, ft, new Lu(context, new Pu(tj), new Iu()));
    }

    private synchronized void e(C1411cu c1411cu) {
        this.f.a(c1411cu);
        b(c1411cu);
        Ba.g().a(c1411cu);
        a(c1411cu);
        d(c1411cu);
    }

    public C1411cu d() {
        return this.f.c();
    }

    private boolean d(String str) {
        return !TextUtils.isEmpty(str);
    }

    C1437du(Context context, Le le, InterfaceC1357au interfaceC1357au, Tj<C1411cu> tj, C1411cu c1411cu, Ix ix, St st, InterfaceC1468ey interfaceC1468ey, D d, Ft ft, Lu lu) {
        this.a = context;
        this.b = le;
        this.c = interfaceC1357au;
        this.d = tj;
        this.f = st;
        a(ix, lu, c1411cu);
        this.g = interfaceC1468ey;
        this.h = d;
        this.i = ft;
    }

    private boolean e(String str) {
        return !TextUtils.isEmpty(str);
    }

    C1563im a(C1724om c1724om) {
        if (c1724om.a().a()) {
            return c1724om.a().a;
        }
        if (c1724om.b().a()) {
            return c1724om.b().a;
        }
        return null;
    }

    @Override // com.yandex.metrica.impl.ob.We
    public Le a() {
        return this.b;
    }

    public synchronized boolean a(List<String> list, Map<String, String> map) {
        boolean zE;
        boolean z = false;
        if (list == null) {
            return false;
        }
        C1411cu c1411cuC = this.f.c();
        for (String str : list) {
            if (str.equals("yandex_mobile_metrica_uuid")) {
                zE = e(c1411cuC.a);
            } else if (str.equals("yandex_mobile_metrica_device_id")) {
                zE = b(c1411cuC.b);
            } else if (str.equals("appmetrica_device_id_hash")) {
                zE = a(c1411cuC.d);
            } else if (str.equals("yandex_mobile_metrica_get_ad_url")) {
                zE = c(c1411cuC.f);
            } else if (str.equals("yandex_mobile_metrica_report_ad_url")) {
                zE = d(c1411cuC.g);
            } else if (str.equals(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS)) {
                zE = this.i.a(map, c1411cuC, this.h);
            } else {
                z = true;
            }
            z |= !zE;
        }
        return z;
    }

    synchronized boolean a(long j) {
        if (!this.f.a().C()) {
            return false;
        }
        long jB = C1495fy.b() - j;
        return jB <= 86400 && jB >= 0;
    }

    public void a(Du du, C1704ns c1704ns, Map<String, List<String>> map) {
        C1411cu c1411cuA;
        synchronized (this) {
            Long l = (Long) C1549hy.a((long) Cu.a(map), 0L);
            a(du.G(), l);
            c1411cuA = a(du, c1704ns, l);
            new C1749pl().a(this.a, new C1697nl(c1411cuA.b, c1411cuA.d), new C1726oo(C1646lo.b().a(c1411cuA).a()));
            f();
            e(c1411cuA);
        }
        c(c1411cuA);
    }

    protected C1411cu a(Du du, C1704ns c1704ns, Long l) {
        String strA = C1388by.a(c1704ns.G());
        Map<String, String> map = c1704ns.F().a;
        String strA2 = a(du.i(), d().n);
        String strF = d().b;
        if (TextUtils.isEmpty(strF)) {
            strF = du.f();
        }
        C1411cu c1411cuD = d();
        return new C1411cu.a(du.c()).c(this.g.b()).b(strF).c(c1411cuD.c).d(du.e()).m(c1411cuD.a).g(du.j()).c(du.z()).b(c1704ns.O()).i(du.s()).e(du.m()).k(du.r()).l(du.x()).a(du.g()).g(du.o()).f(strA2).i(strA).c(this.i.a(map, strA2)).h(C1388by.a(map)).a(du.y()).d(du.l()).a(du.H()).j(du.t()).a(du.d()).a(du.q()).h(du.p()).a(du.w()).a(du.A()).a(true).b(((Long) C1549hy.a(l, Long.valueOf(C1495fy.b() * 1000))).longValue()).a(this.f.a().a(l.longValue())).b(false).a(du.k()).a(du.a()).a(du.v()).a(du.E()).b(du.D()).c(du.F()).a(du.C()).a(du.B()).a(du.b()).a(du.h()).f(du.n()).a();
    }

    void a(C1411cu c1411cu) {
        C1742pe.a().b(new Ae(this.b.b(), c1411cu));
        if (!TextUtils.isEmpty(c1411cu.a)) {
            C1742pe.a().b(new Be(c1411cu.a, this.b.b()));
        }
        if (!TextUtils.isEmpty(c1411cu.b)) {
            C1742pe.a().b(new C1949xe(c1411cu.b));
        }
        if (c1411cu.t == null) {
            C1742pe.a().a(C2001ze.class);
        } else {
            C1742pe.a().b(new C2001ze(c1411cu.t));
        }
    }

    private void a(Long l, Long l2) {
        C1361ay.b().a(l2.longValue(), l);
    }

    private static String a(String str, String str2) {
        if (C1388by.b(str)) {
            return str;
        }
        if (C1388by.b(str2)) {
            return str2;
        }
        return null;
    }

    public void a(Tt tt) {
        f();
        this.c.a(a().b(), tt, d());
    }

    public synchronized void a(C1704ns.a aVar) {
        this.f.a(aVar);
        a(this.f.a());
    }

    private void a(C1704ns c1704ns) {
        if (c1704ns.P()) {
            boolean z = false;
            List<String> listL = c1704ns.L();
            boolean z2 = true;
            C1411cu.a aVarB = null;
            if (C1818sd.b(listL) && !C1818sd.b(c1704ns.O())) {
                aVarB = d().a().b((List<String>) null);
                z = true;
            }
            if (C1818sd.b(listL) || C1818sd.a(listL, c1704ns.O())) {
                z2 = z;
            } else {
                aVarB = d().a().b(listL);
            }
            if (z2) {
                f(aVarB.a());
            }
        }
    }

    private boolean a(String str) {
        return !TextUtils.isEmpty(str);
    }
}
