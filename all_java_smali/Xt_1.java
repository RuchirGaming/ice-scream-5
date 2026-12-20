package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.yandex.metrica.IIdentifierCallback;
import com.yandex.metrica.IParamsCallback;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Xt implements Yt {
    static final Map<Tt, IParamsCallback.Reason> a = Collections.unmodifiableMap(new Ut());
    private final List<String> b;
    private final Rc c;
    private final _t d;
    private final Handler e;
    private Wx f;
    private final Y.a g;
    private final Object h;
    private final Map<It, List<String>> i;
    private Map<String, String> j;

    public Xt(Context context, Rc rc, Ij ij, Handler handler) {
        this(rc, new _t(context, ij), handler);
    }

    private void e() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry<It, List<String>> entry : this.i.entrySet()) {
            List<String> value = entry.getValue();
            if (this.d.a(value)) {
                weakHashMap.put(entry.getKey(), value);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            It it2 = (It) ((Map.Entry) it.next()).getKey();
            if (it2 != null) {
                a(it2);
            }
        }
        weakHashMap.clear();
    }

    @Override // com.yandex.metrica.impl.ob.Yt
    public String a() {
        return this.d.e();
    }

    public String b() {
        return this.d.c();
    }

    public Xw c() {
        return this.d.d();
    }

    public void d() {
        synchronized (this.h) {
            if (this.d.f()) {
                b(this.j);
            }
        }
    }

    Xt(Rc rc, _t _tVar, Handler handler) {
        this.b = Arrays.asList("yandex_mobile_metrica_uuid", "yandex_mobile_metrica_device_id", "appmetrica_device_id_hash", "yandex_mobile_metrica_get_ad_url", "yandex_mobile_metrica_report_ad_url", IParamsCallback.YANDEX_MOBILE_METRICA_CLIDS);
        this.h = new Object();
        this.i = new WeakHashMap();
        this.c = rc;
        this.d = _tVar;
        this.e = handler;
        this.g = new Vt(this);
    }

    private void b(Map<String, String> map) {
        a(this.b, map);
    }

    public void a(IIdentifierCallback iIdentifierCallback, List<String> list, Map<String, String> map) {
        a(new Et(iIdentifierCallback), list, map);
    }

    private void a(It it, List<String> list, Map<String, String> map) {
        synchronized (this.h) {
            this.d.a(map);
            b(it, list);
            if (this.d.d(list)) {
                a(list, new Wt(this, it), map);
            } else {
                a(it);
            }
        }
    }

    public void b(String str) {
        synchronized (this.h) {
            this.c.c(str);
        }
    }

    private Map<String, Ra> b(List<String> list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        this.d.a(list, map);
        return map;
    }

    private void b(It it, List<String> list) {
        if (this.i.isEmpty()) {
            this.c.d();
        }
        this.i.put(it, list);
    }

    private void b(It it) {
        this.i.remove(it);
        if (this.i.isEmpty()) {
            this.c.c();
        }
    }

    public void a(int i, Bundle bundle) {
        a(i, bundle, (It) null);
    }

    public void a(int i, Bundle bundle, It it) {
        synchronized (this.h) {
            a(bundle, i);
            e();
            if (it != null) {
                a(it, bundle);
            }
        }
    }

    public void a(Wx wx) {
        this.f = wx;
    }

    private void a(List<String> list, Map<String, String> map) {
        a(list, this.g, map);
    }

    private void a(List<String> list, Y.a aVar, Map<String, String> map) {
        this.c.a(list, new Y(this.e, aVar), map);
    }

    private void a(Bundle bundle, int i) {
        this.d.a(bundle);
        if (i == 1) {
            this.d.a(C1495fy.b());
        }
        e();
    }

    public void a(List<String> list) {
        synchronized (this.h) {
            List<String> listB = this.d.b();
            if (C1818sd.b(list)) {
                if (!C1818sd.b(listB)) {
                    this.d.c((List<String>) null);
                    this.c.a((List<String>) null);
                }
            } else if (!C1818sd.a(list, listB)) {
                this.d.c(list);
                this.c.a(list);
            } else {
                this.c.a(listB);
            }
        }
    }

    public void a(Map<String, String> map) {
        if (C1818sd.c(map)) {
            return;
        }
        synchronized (this.h) {
            Map<String, String> mapC = C1388by.c(map);
            this.j = mapC;
            this.c.a(mapC);
            this.d.a(mapC);
        }
    }

    public void a(String str) {
        synchronized (this.h) {
            this.c.b(str);
        }
    }

    public void a(InterfaceC1767qd interfaceC1767qd) {
        this.d.a(interfaceC1767qd);
    }

    private void a(It it) {
        a(it, new Bundle());
    }

    private void a(It it, Bundle bundle) {
        if (this.i.containsKey(it)) {
            List<String> list = this.i.get(it);
            if (this.d.a(list)) {
                a(it, list);
            } else {
                Tt ttA = Tt.a(bundle);
                IParamsCallback.Reason reason = null;
                if (ttA == null) {
                    if (!this.d.a()) {
                        Wx wx = this.f;
                        if (wx != null) {
                            wx.e("Clids error. Passed clids: %s, and clids from server are empty.", this.j);
                        }
                        reason = IParamsCallback.Reason.INCONSISTENT_CLIDS;
                    } else {
                        ttA = Tt.UNKNOWN;
                    }
                }
                if (reason == null) {
                    reason = (IParamsCallback.Reason) C1818sd.a(a, ttA, IParamsCallback.Reason.UNKNOWN);
                }
                a(it, list, reason);
            }
            b(it);
        }
    }

    private void a(It it, List<String> list) {
        it.onReceive(b(list));
    }

    private void a(It it, List<String> list, IParamsCallback.Reason reason) {
        it.a(reason, b(list));
    }
}
