package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.yandex.metrica.IParamsCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class _t {
    private final Set<String> a;
    private final Map<String, Ra> b;
    private List<String> c;
    private Map<String, String> d;
    private long e;
    private boolean f;
    private Xw g;
    private final List<InterfaceC1767qd> h;
    private final Ij i;
    private final C2016zt j;
    private final Ft k;

    public _t(Context context, Ij ij) {
        this(ij, new C2016zt(), new Ft(), new Lu(context, new Ou(ij), new Nu(context)));
    }

    private void b(String str, Ra ra) {
        if (b(ra)) {
            return;
        }
        this.b.put(str, ra);
    }

    private boolean c(Ra ra) {
        return ra == null || TextUtils.isEmpty(ra.a);
    }

    private void e(G g) {
        b(g.i());
    }

    private synchronized boolean g() {
        Xw xw;
        xw = this.g;
        return xw != null && xw.a();
    }

    private boolean h() {
        long jB = C1495fy.b() - this.i.d(0L);
        return jB > 86400 || jB < 0;
    }

    private void i() {
        this.i.h(this.b.get("yandex_mobile_metrica_uuid")).d(this.b.get("yandex_mobile_metrica_device_id")).c(this.b.get("appmetrica_device_id_hash")).a(this.b.get("yandex_mobile_metrica_get_ad_url")).b(this.b.get("yandex_mobile_metrica_report_ad_url")).g(this.e).g(this.b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS)).o(C1388by.a(this.d)).a(this.g).e(this.b.get("yandex_mobile_metrica_google_adv_id")).f(this.b.get("yandex_mobile_metrica_huawei_oaid")).d(this.f).a();
    }

    public void a(Map<String, String> map) {
        if (C1818sd.c(map) || C1818sd.a(map, this.d)) {
            return;
        }
        this.d = new HashMap(map);
        this.f = true;
        i();
    }

    synchronized boolean d(List<String> list) {
        boolean z;
        z = true;
        boolean z2 = !a(list);
        boolean zB = b(list);
        boolean zH = h();
        boolean z3 = !g();
        if (!z2 && !zB && !zH && !this.f && !z3) {
            z = false;
        }
        return z;
    }

    synchronized boolean f() {
        return d(Arrays.asList(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, "appmetrica_device_id_hash", "yandex_mobile_metrica_device_id", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", "yandex_mobile_metrica_uuid"));
    }

    _t(Ij ij, C2016zt c2016zt, Ft ft, Lu lu) {
        this.a = new HashSet();
        this.b = new HashMap();
        this.h = new ArrayList();
        this.a.add("yandex_mobile_metrica_google_adv_id");
        this.a.add("yandex_mobile_metrica_huawei_oaid");
        this.i = ij;
        this.j = c2016zt;
        this.k = ft;
        a("yandex_mobile_metrica_uuid", lu.a());
        a("yandex_mobile_metrica_device_id", this.i.h());
        a("appmetrica_device_id_hash", this.i.g());
        a("yandex_mobile_metrica_get_ad_url", this.i.c());
        a("yandex_mobile_metrica_report_ad_url", this.i.d());
        b(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, this.i.m());
        a("yandex_mobile_metrica_google_adv_id", this.i.i());
        a("yandex_mobile_metrica_huawei_oaid", this.i.j());
        this.c = this.i.f();
        String strH = this.i.h((String) null);
        this.d = strH != null ? C1388by.a(strH) : null;
        this.f = this.i.b(true);
        this.e = this.i.c(0L);
        this.g = this.i.n();
        i();
    }

    private synchronized void e(Ra ra) {
        this.b.put("yandex_mobile_metrica_report_ad_url", ra);
    }

    private synchronized void f(G g) {
        Ra raE = g.e();
        if (!b(raE)) {
            d(raE);
        }
        Ra raG = g.g();
        if (!b(raG)) {
            e(raG);
        }
    }

    void c(List<String> list) {
        this.c = list;
        this.i.b(list);
    }

    private boolean b(Ra ra) {
        return ra == null || ra.a == null;
    }

    String e() {
        return a("yandex_mobile_metrica_uuid");
    }

    private boolean b(String str) {
        return c(this.b.get(str));
    }

    private synchronized void c(G g) {
        a(g.k());
        a("yandex_mobile_metrica_device_id", g.b());
        a("appmetrica_device_id_hash", g.c());
        this.b.put("yandex_mobile_metrica_google_adv_id", g.d());
        this.b.put("yandex_mobile_metrica_huawei_oaid", g.f());
    }

    public boolean a() {
        Ra ra = this.b.get(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        if (!b(ra) && ra.a.isEmpty()) {
            return C1818sd.c(this.d);
        }
        return true;
    }

    synchronized boolean b(List<String> list) {
        boolean z;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (this.a.contains(it.next())) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    private void d(G g) {
        Xw xwJ = g.j();
        if (xwJ == null || !xwJ.a()) {
            return;
        }
        this.g = xwJ;
        Iterator<InterfaceC1767qd> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(this.g);
        }
    }

    private void b(G g) {
        if (this.k.a(this.d, Lx.a(g.a().a))) {
            this.b.put(IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS, g.h());
            this.f = false;
        }
    }

    private void a(String str, Ra ra) {
        if (c(ra)) {
            return;
        }
        this.b.put(str, ra);
    }

    String c() {
        return a("yandex_mobile_metrica_device_id");
    }

    private void a(Ra ra) {
        if (!b("yandex_mobile_metrica_uuid") || c(ra)) {
            return;
        }
        a("yandex_mobile_metrica_uuid", ra);
    }

    private synchronized void d(Ra ra) {
        this.b.put("yandex_mobile_metrica_get_ad_url", ra);
    }

    List<String> b() {
        return this.c;
    }

    public Xw d() {
        return this.g;
    }

    private synchronized void b(long j) {
        this.e = j;
    }

    synchronized void a(List<String> list, Map<String, Ra> map) {
        for (String str : list) {
            Ra ra = this.b.get(str);
            if (ra != null) {
                map.put(str, ra);
            }
        }
    }

    synchronized boolean a(List<String> list) {
        for (String str : list) {
            Ra ra = this.b.get(str);
            if (IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS.equals(str)) {
                if (this.f || b(ra) || (ra.a.isEmpty() && !C1818sd.c(this.d))) {
                    return false;
                }
            } else if (c(ra)) {
                return false;
            }
        }
        return true;
    }

    synchronized void a(Bundle bundle) {
        a(new G(bundle));
    }

    void a(G g) {
        c(g);
        f(g);
        e(g);
        b(g);
        d(g);
        i();
    }

    public void a(InterfaceC1767qd interfaceC1767qd) {
        this.h.add(interfaceC1767qd);
    }

    void a(long j) {
        this.i.h(j).a();
    }

    private String a(String str) {
        Ra ra = this.b.get(str);
        if (ra == null) {
            return null;
        }
        return ra.a;
    }
}
