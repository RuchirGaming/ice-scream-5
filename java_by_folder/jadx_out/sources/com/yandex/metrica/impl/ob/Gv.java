package com.yandex.metrica.impl.ob;

import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gv implements Iv<List<Bv>> {
    private final C1888uv a;
    private C1726oo b;

    Gv(C1888uv c1888uv, C1726oo c1726oo) {
        this.a = c1888uv;
        this.b = c1726oo;
    }

    private List<Bv> c() {
        ArrayList arrayList = new ArrayList();
        if (this.b.h(this.a.g())) {
            try {
                List<SubscriptionInfo> activeSubscriptionInfoList = SubscriptionManager.from(this.a.g()).getActiveSubscriptionInfoList();
                if (activeSubscriptionInfoList != null) {
                    Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Bv(it.next()));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    private Integer d() {
        return (Integer) C1818sd.a(new Cv(this), this.a.i(), "getting SimMcc", "TelephonyManager");
    }

    private Integer e() {
        return (Integer) C1818sd.a(new Dv(this), this.a.i(), "getting SimMnc", "TelephonyManager");
    }

    private String f() {
        return (String) C1818sd.a(new Ev(this), this.a.i(), "getting SimOperatorName", "TelephonyManager");
    }

    private boolean g() {
        return ((Boolean) C1818sd.a(new Fv(this), this.a.i(), "getting NetworkRoaming", "TelephonyManager", false)).booleanValue();
    }

    private Bv b() {
        return new Bv(d(), e(), g(), f());
    }

    @Override // com.yandex.metrica.impl.ob.Iv
    public List<Bv> a() {
        ArrayList arrayList = new ArrayList();
        if (this.a.f()) {
            if (C1818sd.a(23)) {
                arrayList.addAll(c());
                if (arrayList.size() == 0) {
                    arrayList.add(b());
                }
            } else {
                arrayList.add(b());
            }
        }
        return arrayList;
    }
}
